package com.coderxi.plugin.fakeplayer.manager

import com.coderxi.plugin.fakeplayer.api.entity.FakePlayer
import com.coderxi.plugin.fakeplayer.api.event.FakePlayerConnectedEvent
import com.coderxi.plugin.fakeplayer.api.event.FakePlayerPreparingEvent
import com.coderxi.plugin.fakeplayer.api.event.FakePlayerQuitedEvent
import com.coderxi.plugin.fakeplayer.api.event.FakePlayerSpawnedEvent
import com.coderxi.plugin.fakeplayer.api.manager.FakePlayerManager
import com.coderxi.plugin.fakeplayer.api.model.ActionState
import com.coderxi.plugin.fakeplayer.api.model.PlayerDetail
import com.coderxi.plugin.fakeplayer.command.exception.FakePlayerCommandException.*
import com.coderxi.plugin.fakeplayer.command.permission.Permission.ADMIN
import com.coderxi.plugin.fakeplayer.command.permission.hasPermission
import com.coderxi.plugin.fakeplayer.config.FakePlayerPlusPluginConfig.MiscConfig.*
import com.coderxi.plugin.fakeplayer.entity.StandardFakePlayer
import com.coderxi.plugin.fakeplayer.repository.FakePlayerRepository
import com.coderxi.plugin.fakeplayer.repository.po.FakePlayerSettingsPO
import com.coderxi.plugin.fakeplayer.utils.bukkit.uniqueIdOrZero
import com.coderxi.plugin.fakeplayer.utils.common.IPGenerator
import com.coderxi.plugin.fakeplayer.utils.coroutine.dispatcher
import com.coderxi.plugin.fakeplayer.utils.plugin.PluginComponent
import com.google.common.cache.CacheBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.future.await
import kotlinx.coroutines.withContext
import org.bukkit.Bukkit
import org.bukkit.Location
import org.bukkit.command.CommandSender
import org.bukkit.entity.Player
import org.bukkit.event.EventHandler
import org.bukkit.event.EventPriority
import org.bukkit.event.Listener
import org.bukkit.event.player.AsyncPlayerPreLoginEvent
import org.bukkit.event.player.PlayerKickEvent
import org.bukkit.event.player.PlayerLoginEvent
import org.bukkit.event.player.PlayerTeleportEvent
import java.io.File
import java.util.*
import java.util.concurrent.TimeUnit
import kotlin.math.pow

class FakePlayerManagerImpl : FakePlayerManager, PluginComponent, Listener {

    companion object {
        const val MAX_NAME_LENGTH: Int = 16
        const val MIN_NAME_LENGTH: Int = 3
    }

    private val registry = FakePlayerRegistry()
    private val repository = FakePlayerRepository()
    override fun fakeplayers() = registry.sortedFakeplayers
    override fun fakeplayersCount() = registry.fakeplayers.count()
    override fun fakeplayersByOwners(): Map<UUID, Collection<UUID>> = registry.fakeplayersByOwnerUuids

    override fun fakeplayersByOwnerUuid(ownerUuid: UUID) = registry.fakeplayersByOwnerUuid(ownerUuid)
    override fun get(uuid: UUID): FakePlayer? = registry.fakeplayers[uuid]
    override fun get(name: String): FakePlayer? = registry.fakeplayersByName[name.lowercase()]

    override suspend fun getFromRepository(uuid: UUID): FakePlayer? = withContext(Dispatchers.IO) { repository.findByUuid(uuid) }
    override suspend fun getFromRepository(name: String): FakePlayer? = withContext(Dispatchers.IO) { repository.findByName(name) }
    override suspend fun findNamesBySettingFromRepository(key: String, value: String): Collection<String> = withContext(Dispatchers.IO) { repository.findNamesBySetting(key,value) }
    override suspend fun getActiveActionStatesFromRepository(uuid: UUID): Collection<ActionState> = withContext(Dispatchers.IO) { repository.findActiveActionStatesByUuid(uuid) }
    override suspend fun findNamesByCreatorUuidAndSetting(creatorUuid: UUID, settingKey: String, settingValue: String): Collection<String> = withContext(Dispatchers.IO) { repository.findNamesByCreatorUuidAndSetting(creatorUuid, settingKey, settingValue) }

    override suspend fun isManuallyRemoved(name: String): Boolean = withContext(Dispatchers.IO) { repository.isManuallyRemoved(name) }

    private fun uuid(name: String) = UUID.nameUUIDFromBytes("${plugin.name}:$name".toByteArray())

    private val pendingSpawn = CacheBuilder.newBuilder().expireAfterWrite(15, TimeUnit.SECONDS).build<UUID, Location>()

    override suspend fun spawn(name: String, spawner: CommandSender, location: Location?) : FakePlayer {
        val spawnerUuid = spawner.uniqueIdOrZero
        val spawnLocation = location ?: if (spawner is Player) spawner.location else plugin.server.worlds.first().spawnLocation
        val fakePlayer = withContext(Dispatchers.IO) {
            repository.findByName(name)
        } ?: StandardFakePlayer(name, uuid(name), spawnerUuid, mutableSetOf(spawnerUuid),null, FakePlayerSettingsPO().toEntity()).also {
            withContext(Dispatchers.IO) { repository.save(it, true) }
        }
        if (pendingSpawn.getIfPresent(fakePlayer.uuid) != null) {
            throw SpawnDuplicateSpawningException(fakePlayer.name)
        }
        pendingSpawn.put(fakePlayer.uuid, spawnLocation)
        val address = IPGenerator.next()
        AsyncPlayerPreLoginEvent(name,address, fakePlayer.uuid, false).let { event ->
            event.callEvent()
            if (event.loginResult != AsyncPlayerPreLoginEvent.Result.ALLOWED) {
                pendingSpawn.invalidate(fakePlayer.uuid)
                throw SpawnDisallowedException(event.kickMessage())
            }
        }
        withContext(spawnLocation.dispatcher) {
            fakePlayer.spawner = PlayerDetail.of(spawnerUuid)
            fakePlayer.spawnTime = System.currentTimeMillis()
            FakePlayerPreparingEvent(fakePlayer).callEvent()
            fakePlayer.nms = plugin.nmsServer.newPlayer(fakePlayer.uuid, fakePlayer.name, spawnLocation).apply {
                disableAdvancements()
                setupClientOptions()
            }
            fakePlayer.loadTextures()
            fakePlayer.nmsConnection = plugin.nmsServer.placeNewPlayer(fakePlayer.player, address)
            fakePlayer.player.apply {
                isPersistent = true
                isSleepingIgnored = true
                health = 20.0
                foodLevel = 20
            }
            registry.register(fakePlayer)
            FakePlayerConnectedEvent(fakePlayer).callEvent()
        }
        val spawned = fakePlayer.player.teleportAsync(spawnLocation).await()
        withContext(fakePlayer.dispatcher) {
            if (spawned) {
                //LuckPerms通过PlayerLoginEvent注入自定义Permissible
                @Suppress("UnstableApiUsage")
                PlayerLoginEvent(fakePlayer.player, address.hostAddress, address).callEvent()
                fakePlayer.ticking = true
                fakePlayer.settings.sync(fakePlayer.settings)
                fakePlayer.nms.resendPossiblyDesyncedEntityData(plugin.server.onlinePlayers)
                FakePlayerSpawnedEvent(fakePlayer).callEvent()
                delay(1000)
                pendingSpawn.invalidate(fakePlayer.uuid)
            }
            else {
                pendingSpawn.invalidate(fakePlayer.uuid)
                fakePlayer.quit("Spawn failed")
            }
        }
        return fakePlayer
    }

    override suspend fun rename(oldName: String, newName: String, operator: CommandSender, force: Boolean): FakePlayer {
        val isAdmin = operator.hasPermission(ADMIN)
        val operatorUuid = operator.uniqueIdOrZero
        val fakePlayer = get(oldName) ?: throw NotExitsException(oldName)
        if (fakePlayer.hasOwner && !fakePlayer.isOwnedBy(operatorUuid) && !isAdmin) {
            throw NotOwnerException(oldName)
        }
        if (oldName.equals(newName, ignoreCase = true)) return fakePlayer
        if (!plugin.config.name.pattern.matches(newName)) throw SpawnNameInvalidException(newName)
        //存在目标name的在线假人时
        if (get(newName) != null) {
            if (!isAdmin) throw RenameAlreadyExistsException(newName)
            else if (!force) throw RenameAlreadyExistsException(newName, true)
        }
        //存在目标name的离线玩家时
        if (isNameUsed(newName)) {
            val fakePlayerInRepo = getFromRepository(newName) ?: throw SpawnNameAlreadyUsedException(newName)
            if (fakePlayerInRepo.hasOwner && !fakePlayerInRepo.isOwnedBy(operatorUuid)) {
                if (!isAdmin) throw RenameAlreadyExistsException(newName)
                else if (!force) throw RenameAlreadyExistsException(newName, true)
            }
        }

        val oldUuid = fakePlayer.uuid
        val newUuid = uuid(newName)
        val creatorUuid = fakePlayer.creator?.uuid
        val ownerUuids = fakePlayer.owners.map { it.uuid }.toMutableSet()
        val textures = fakePlayer.textures
        FakePlayerSettingsPO.fromEntity(fakePlayer.settings).toEntity()
        val settings = FakePlayerSettingsPO.fromEntity(fakePlayer.settings).toEntity()
        val location = fakePlayer.player.location.clone()

        withContext(fakePlayer.dispatcher) {
            fakePlayer.nms.saveData()
            fakePlayer.quit("Renamed to $newName")
        }
        val newFakePlayer = StandardFakePlayer(newName, newUuid, creatorUuid, ownerUuids, textures, settings)
        withContext(Dispatchers.IO) {
            if (force) {
                Bukkit.getPlayer(newUuid)?.kick()
                repository.delete(newUuid)
            }
            repository.rename(oldUuid, newFakePlayer)
            plugin.nmsServer.migratePlayerData(oldUuid,newUuid)
        }

        delay(200)
        return spawn(newName, operator, location)
    }

    override suspend fun sequenceName(spawner: Player, reservedSequenceLength: Int): String {
        val spawnerNameWithSequenceNamePrefix = plugin.config.name.sequenceNamePrefix + spawner.name
        val maxBaseLength = MAX_NAME_LENGTH - 1 - reservedSequenceLength
        val safeBaseLength = maxBaseLength.coerceAtLeast(MIN_NAME_LENGTH)
        val baseName = if (spawnerNameWithSequenceNamePrefix.length > safeBaseLength)  spawnerNameWithSequenceNamePrefix.take(safeBaseLength) else spawnerNameWithSequenceNamePrefix
        val regex = Regex("^" + Regex.escape(baseName) + "_(\\d+)$")
        val existingSequences = fakeplayersByOwnerUuid(spawner.uniqueId)
            .map(FakePlayer::name)
            .mapNotNull { regex.matchEntire(it)?.groupValues?.get(1)?.toIntOrNull() }
            .toSet()
        var number = 1
        val maxNumber = if (!spawner.hasPermission(ADMIN)) 10.0.pow(reservedSequenceLength.toDouble()).toInt() - 1 else plugin.config.limit.serverSpawn
        while (number < maxNumber) {
            if (number in existingSequences) {
                number++
                continue
            }
            val checkName = "${baseName}_$number"
            val fakePlayer = withContext(Dispatchers.IO) {
                repository.findByName(checkName)
            }
            if (fakePlayer == null || fakePlayer.isOwnedBy(spawner.uniqueId)) {
                return checkName
            } else if (fakePlayer.creator == null || !fakePlayer.hasOwner) {
                //方便老数据迁移,如果通过序号召唤出来的假人有数据但无所有者,将第一个召唤者变为所有者
                fakePlayer.creator = PlayerDetail.of(spawner)
                fakePlayer.addOwner(spawner.uniqueId)
                withContext(Dispatchers.IO) {
                    repository.save(fakePlayer, true)
                }
                return checkName
            }
            number++
        }
        throw SpawnNoAvailableSequenceNameException()
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    fun preventTeleportOnSpawning(event: PlayerTeleportEvent) {
        val spawnLocation = pendingSpawn.getIfPresent(event.player.uniqueId) ?: return
        if (event.to != spawnLocation) {
            event.isCancelled = true
        }
    }

    @EventHandler(priority = EventPriority.HIGHEST)
    fun onFakePlayerKick(event: PlayerKickEvent) {
        if (plugin.config.msic.preventKicking == PreventKickingType.SPAWNING && pendingSpawn.getIfPresent(event.player.uniqueId) != null) {
            event.isCancelled = true
        }
    }

    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private fun unregisterOnQuit(event: FakePlayerQuitedEvent) {
        registry.unregister(event.fakePlayer.uuid)
    }

    override fun isNameUsed(name: String): Boolean {
        // 在线的有name 直接返回使用过
        val onlineCache = Bukkit.getPlayerExact(name)
        if (onlineCache != null) return true
        // 服务器有name缓存 直接返回未使用过
        val offlineCache = Bukkit.getOfflinePlayerIfCached(name)
        return offlineCache != null && offlineCache.hasPlayedBefore()
    }

    override fun isFake(uuid: UUID, queryFromRepository: Boolean): Boolean {
        val onlineResult = get(uuid) != null
        return if (!queryFromRepository) {
            onlineResult
        } else {
            onlineResult && repository.findByUuid(uuid) != null
        }
    }

    override suspend fun saveSkin(fakePlayer: FakePlayer) {
        withContext(Dispatchers.IO) {repository.saveSkin(fakePlayer)}
    }

    override suspend fun saveSettings(operator: CommandSender, fakePlayer: FakePlayer) {
        withContext(Dispatchers.IO) {repository.saveSettings(fakePlayer)}
    }

    override suspend fun saveActions(uuid: UUID, actives: Collection<ActionState>) {
        withContext(Dispatchers.IO) {repository.saveActions(uuid,actives)}
    }

    override suspend fun addOwner(fakePlayer: FakePlayer, ownerUuid: UUID) {
        fakePlayer.addOwner(ownerUuid)
        registry.register(fakePlayer)
        withContext(Dispatchers.IO) {repository.save(fakePlayer, true)}
    }

    override suspend fun removeOwner(fakePlayer: FakePlayer, ownerUuid: UUID) {
        fakePlayer.removeOwner(ownerUuid)
        registry.register(fakePlayer)
        withContext(Dispatchers.IO) {repository.save(fakePlayer, true)}
    }

    override fun saveManuallyRemoved(fakePlayer: FakePlayer) {
        repository.saveManuallyRemoved(fakePlayer)
    }

    override suspend fun importFakePlayerData(databaseFile: File, tableName: String): Int {
        return repository.importFakePlayerData(databaseFile, tableName)
    }

}
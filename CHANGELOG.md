# Changelog

## [2.2.4](https://github.com/xiplugin/FakePlayerPlus/compare/v2.2.3...v2.2.4) (2026-12-03)


### Bug Fixes

* only resend entity data to players in the same world to prevent fake player ghosting caused by unnecessary packets ([918b353](https://github.com/xiplugin/FakePlayerPlus/commit/918b353e0d12f461dda3d6e80224aba164c930c8))
* prevent fake players from remaining invulnerable after their first death when the death action is set to RESPAWN ([1571411](https://github.com/xiplugin/FakePlayerPlus/commit/1571411d7269c625bdf1233ecf57360e904999b8))
* separate /fp tppos from fakeplayer.basic and use dedicated fakeplayer.tppos permission ([0fa6a7b](https://github.com/xiplugin/FakePlayerPlus/commit/0fa6a7be0867001de40ea89a7e56595a114cc75f))
* trigger PlayerLoginEvent to inject LuckPerms permissions for fakeplayers ([e54a09d](https://github.com/xiplugin/FakePlayerPlus/commit/e54a09dd91174364fd4065739c30b83f6245891e))

## [2.2.3](https://github.com/xiplugin/FakePlayerPlus/compare/v2.2.2...v2.2.3) (2026-11-02)


### Bug Fixes

* apply knockback before the fake player's next tick ([021bb3d](https://github.com/xiplugin/FakePlayerPlus/commit/021bb3d2dd056d8ec61a4a0289fd6454f9b2c8ab))
* apply knockback before the fake player's next tick ([a8cbd7f](https://github.com/xiplugin/FakePlayerPlus/commit/a8cbd7fd27cf28ed82f8c2395ff046452cb02268))
* replace nms.mainHandItem with paper-api to  to prevent asBukkitMirror failures in 26.3 ([bc839d2](https://github.com/xiplugin/FakePlayerPlus/commit/bc839d2bd39ec0d1c45a5f2c6847f3f114c0d57b))
* skip auto-restore for manually removed fake players ([b972a97](https://github.com/xiplugin/FakePlayerPlus/commit/b972a97ac231fba484dc0e3db5751307d7525375))

## [2.2.2](https://github.com/xiplugin/FakePlayerPlus/compare/v2.2.1...v2.2.2) (2026-10-28)


### Bug Fixes

* add KeepingMode.AFTER_SPAWN to make fakeplayers only exist until the next restart, closes [#76](https://github.com/xiplugin/FakePlayerPlus/issues/76) ([3878f3c](https://github.com/xiplugin/FakePlayerPlus/commit/3878f3cce64b32b38bc7863364d4bb60582a94cc))

## [2.2.1](https://github.com/xiplugin/FakePlayerPlus/compare/v2.2.0...v2.2.1) (2026-10-05)


### Bug Fixes

* player cannot use action start/execute command ([8dcfdcc](https://github.com/xiplugin/FakePlayerPlus/commit/8dcfdccf9374e154a92655cd525b067a89757a28))

## [2.2.0](https://github.com/xiplugin/FakePlayerPlus/compare/v2.1.3...v2.2.0) (2026-10-05)


### Features

* add update checker and bStats metrics ([16582ff](https://github.com/xiplugin/FakePlayerPlus/commit/16582ff5a2b5d193c9945deaf49a560a4bed64f0))


### Bug Fixes

* make inventory duplication prevention more reliable ([7cd2986](https://github.com/xiplugin/FakePlayerPlus/commit/7cd2986ca3424bc21366530da25537ff659adc3f))

## [2.1.3](https://github.com/xiplugin/FakePlayerPlus/compare/v2.1.2...v2.1.3) (2026-10-04)


### Bug Fixes

* kick fake players on plugin disable to prevent them from remaining online after hot reload ([db674e9](https://github.com/xiplugin/FakePlayerPlus/commit/db674e917de555aaad0682eada8312f21adf19fc))
* prevent item duplication when viewing a kicked fakeplayer's inventory in ADVANCED invsee ([cc3f909](https://github.com/xiplugin/FakePlayerPlus/commit/cc3f9094d4f6d225e501df1984683adcfe066b9d))

## [2.1.2](https://github.com/xiplugin/FakePlayerPlus/compare/v2.1.1...v2.1.2) (2026-09-28)


### Bug Fixes

* prevent other plugins from modifying fake player spawn location ([7546fea](https://github.com/xiplugin/FakePlayerPlus/commit/7546fea1da3469101df0e49e7ecdb17f0100e670))
* run auto-auth synchronously to prevent login session errors with FastLogin and other plugins ([95ff671](https://github.com/xiplugin/FakePlayerPlus/commit/95ff67190202bcde0381a0f655f1215633feeb72))
* unregister permissions on plugin disable to support hot reload ([32d3ed0](https://github.com/xiplugin/FakePlayerPlus/commit/32d3ed0d2afc530cce2527e7db1e884bc84ab14d))

## [2.1.1](https://github.com/xiplugin/FakePlayerPlus/compare/v2.1.0...v2.1.1) (2026-09-27)


### Bug Fixes

* allow auto-replenish when both hands hold items for tree farms ([ceb46d6](https://github.com/xiplugin/FakePlayerPlus/commit/ceb46d69adad5e00261680b09a0952c2c7a595c8))

## [2.1.0](https://github.com/xiplugin/FakePlayerPlus/compare/v2.0.0...v2.1.0) (2026-09-27)


### Features

* add automatic registration and login support for AuthMe ([822d79f](https://github.com/xiplugin/FakePlayerPlus/commit/822d79f7df759e1d7b923c252559a4e3b4dbbd1a))
* add keepInventory setting to fakeplayer.basic permission ([bb58957](https://github.com/xiplugin/FakePlayerPlus/commit/bb58957fcff09110f9ae6dc4cbf5836bd3780c9f))
* add override-settings config to enforce server-wide fakeplayer settings ([854db4c](https://github.com/xiplugin/FakePlayerPlus/commit/854db4c0d717450740d9520b3b4cca0582aa8981))
* persist fake player action states, consolidate followQuitting into keepingMode, and add always mode ([fc475a6](https://github.com/xiplugin/FakePlayerPlus/commit/fc475a627c6a8506774b351287cd7c7e0c47fdb3))

## [2.0.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.10.1...v2.0.0) (2026-09-25)


### ⚠ BREAKING CHANGES

* release 2.0.0

### Features

* release 2.0.0 ([2d33a04](https://github.com/xiplugin/FakePlayerPlus/commit/2d33a04f8fe51f21edf99ef2425a9b98a7b55a70))

## [1.10.1](https://github.com/xiplugin/FakePlayerPlus/compare/v1.10.0...v1.10.1) (2026-09-02)


### Bug Fixes

* add ground check before jumping in JumpProcessor ([4bab090](https://github.com/xiplugin/FakePlayerPlus/commit/4bab0902f700ae074bae53f22dbd06b5df3a6309)), closes [#47](https://github.com/xiplugin/FakePlayerPlus/issues/47)
* prevent fake player model from twitching after respawn ([ffbf9f8](https://github.com/xiplugin/FakePlayerPlus/commit/ffbf9f8d843803c49953c8b63232ff2254462c7d)), closes [#46](https://github.com/xiplugin/FakePlayerPlus/issues/46)
* prevent race condition causing already retired error ([7a988fe](https://github.com/xiplugin/FakePlayerPlus/commit/7a988fe8368f58b58d735166927acde3b4a3f7df)), closes [#49](https://github.com/xiplugin/FakePlayerPlus/issues/49)
* resolve fakeplayer logic bugs and thread safety issues ([94e480e](https://github.com/xiplugin/FakePlayerPlus/commit/94e480e1758ec8428b919f7afa990dffe509e2a1))

## [1.10.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.9.1...v1.10.0) (2026-08-25)


### Features

* add /fp rename command to rename fake players and update language files ([c7c4f8b](https://github.com/xiplugin/FakePlayerPlus/commit/c7c4f8b3859ce47a38e16e6ed1685fac88dec917))

## [1.9.1](https://github.com/xiplugin/FakePlayerPlus/compare/v1.9.0...v1.9.1) (2026-08-24)


### Bug Fixes

* **i18n:** fix traditional chinese strings in messages_zh_TW ([b0bcbb7](https://github.com/xiplugin/FakePlayerPlus/commit/b0bcbb79047c73a56ae8a0419babf4b9c6d46441))

## [1.9.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.8.0...v1.9.0) (2026-08-23)


### Features

* add /fp help command and traditional chinese (zh_TW) support ([2cbe32f](https://github.com/xiplugin/FakePlayerPlus/commit/2cbe32fec9049c3af9dc66ffa422cca2467ae849))
* add help command and zh_TW language support ([2333244](https://github.com/xiplugin/FakePlayerPlus/commit/2333244ecf1a3081f75d10953e94b537df9212d6))


### Bug Fixes

* remove invalid empty @Command annotation on help handler ([7351b15](https://github.com/xiplugin/FakePlayerPlus/commit/7351b15f8562514f053b3ee6dfe5559545a4f06b))

## [1.8.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.7.1...v1.8.0) (2026-08-23)


### Features

* add sequence name prefix config for fakeplayer ([4b8568a](https://github.com/xiplugin/FakePlayerPlus/commit/4b8568ac6b6ff37e1f0e1056fbe886e0192c899b)), closes [#33](https://github.com/xiplugin/FakePlayerPlus/issues/33)


### Bug Fixes

* make useItem support entity interactions ([2a71155](https://github.com/xiplugin/FakePlayerPlus/commit/2a71155eb7aebd3bbcbd32059a98558929a2b4ef))
* prevent loadData from overriding the fakeplayer's spawn position ([692a239](https://github.com/xiplugin/FakePlayerPlus/commit/692a23976ff3636864c7d40fd92548ec1d83007e)), closes [#34](https://github.com/xiplugin/FakePlayerPlus/issues/34)
* replenish bone meal after fertilizing ([b4b0d67](https://github.com/xiplugin/FakePlayerPlus/commit/b4b0d672a63438136e9a23f595d6827f1ecba9c4))
* teleport to last death location without entity dispatcher ([eee12ee](https://github.com/xiplugin/FakePlayerPlus/commit/eee12eee98a0e1661cc7ee5f59b28a6c6266499b))

## [1.7.1](https://github.com/xiplugin/FakePlayerPlus/compare/v1.7.0...v1.7.1) (2026-07-23)


### Bug Fixes

* correct action permission check logic ([319970a](https://github.com/xiplugin/FakePlayerPlus/commit/319970a3c73a3aaf10c0177d4c45090d83319348))

## [1.7.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.6.2...v1.7.0) (2026-07-23)


### Features

* add DropItemAction and processor, implement item drop functionality ([c10f44a](https://github.com/xiplugin/FakePlayerPlus/commit/c10f44a245df38fc93ba509d2166e0aa9686afc0))
* allow executing actions directly without gui ([d88008e](https://github.com/xiplugin/FakePlayerPlus/commit/d88008e7739191e345ae69c275607e3c60fc4ee5))
* static-fakeplayers ([1da3573](https://github.com/xiplugin/FakePlayerPlus/commit/1da3573bfdae20c2e4d4d86200490b9f4ff9a848))


### Bug Fixes

* use ceil for block reach distance in useItem ray tracing ([e89eb32](https://github.com/xiplugin/FakePlayerPlus/commit/e89eb325ce9807d833ddca86068565462e9016cb))

## [1.6.2](https://github.com/xiplugin/FakePlayerPlus/compare/v1.6.1...v1.6.2) (2026-07-17)


### Bug Fixes

* change some Player commands to CommandSender ([6e1c67c](https://github.com/xiplugin/FakePlayerPlus/commit/6e1c67c021b09b27ff55ad015a4002724960038d))

## [1.6.1](https://github.com/xiplugin/FakePlayerPlus/compare/v1.6.0...v1.6.1) (2026-07-13)


### Bug Fixes

* the inventory be emptied when spawning fakeplayer ([7fe3d9e](https://github.com/xiplugin/FakePlayerPlus/commit/7fe3d9e77db52314d6037154e2fa74a943124105))

## [1.6.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.5.0...v1.6.0) (2026-07-04)


### Features

* overhaul scheduler implementation and add Folia support ([e0416b8](https://github.com/xiplugin/FakePlayerPlus/commit/e0416b8a51e8b4659d7283db2bf884db786fbf39))

## [1.5.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.4.3...v1.5.0) (2026-07-01)


### Features

* more placeholder vars ([4c19b6e](https://github.com/xiplugin/FakePlayerPlus/commit/4c19b6e31c4a267aaa54841aae5573f05c264f7e))
* sort fakeplayer list by spawnTime and optimize concurrent read/write ([e41497b](https://github.com/xiplugin/FakePlayerPlus/commit/e41497ba7c1d26051a19e3866e1b05a7513fffb3))


### Bug Fixes

* clear pending queue when fakeplayer login is denied ([611c38a](https://github.com/xiplugin/FakePlayerPlus/commit/611c38ab84f18d52883a34593935552001fab0d3))

## [1.4.3](https://github.com/xiplugin/FakePlayerPlus/compare/v1.4.2...v1.4.3) (2026-07-01)


### Bug Fixes

* admin cannot force spawn ([fedd442](https://github.com/xiplugin/FakePlayerPlus/commit/fedd442b7b91866a359ba8b967c1a673cdb11405))
* fakeplayer fail to follow-quit when spawned by admin but owned by others ([daf4b19](https://github.com/xiplugin/FakePlayerPlus/commit/daf4b19665e3d832caf2ffdb7e10b0607ff3d23a))

## [1.4.2](https://github.com/xiplugin/FakePlayerPlus/compare/v1.4.1...v1.4.2) (2026-06-30)


### Bug Fixes

* fake players unable to be kicked in 26.1.1+ by using `/kick` or `/fp remove` ([4f9e196](https://github.com/xiplugin/FakePlayerPlus/commit/4f9e19663f331ff58bcd98aca8eabc7b991f10ad))

## [1.4.1](https://github.com/xiplugin/FakePlayerPlus/compare/v1.4.0...v1.4.1) (2026-06-30)


### Bug Fixes

* fix severe CPU and RAM spikes from Lamp @Flag and custom ParameterType conflict ([ab356ec](https://github.com/xiplugin/FakePlayerPlus/commit/ab356ec8438f08325c43603e273720257bdbaf32))
* prevent duplicate fakeplayer spawning tasks ([756d028](https://github.com/xiplugin/FakePlayerPlus/commit/756d02833f77222a2dd0becdb1fce6814ba782c4))

## [1.4.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.3.1...v1.4.0) (2026-06-29)


### Features

* save exp on death and add expme command ([7045f7e](https://github.com/xiplugin/FakePlayerPlus/commit/7045f7e2632e466ecec664ecb8dbe4eab194df9e))


### Performance Improvements

* avoid redundant metadata and address creation per channel ([9ed8b63](https://github.com/xiplugin/FakePlayerPlus/commit/9ed8b63831337b0facc820ade1e6a438c5202c46))
* remove redundant player.isOnline check in fake player ticker ([2d47298](https://github.com/xiplugin/FakePlayerPlus/commit/2d47298cbb2f0ca437260daa5311e43dc919336b))

## [1.3.1](https://github.com/xiplugin/FakePlayerPlus/compare/v1.3.0...v1.3.1) (2026-06-29)


### Bug Fixes

* **security:** patch item duplication exploit via keepInventory ([a923591](https://github.com/xiplugin/FakePlayerPlus/commit/a9235916d2eb4b9208ba3bd37ccbd2776c5df2d2))

## [1.3.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.2.0...v1.3.0) (2026-06-28)


### Features

* add keep inventory config option ([d3f1c01](https://github.com/xiplugin/FakePlayerPlus/commit/d3f1c01dcf355321a18aabcfa6784002f8840b6f))
* add prevent kicking option for fake players to enhance compatibility ([08860ca](https://github.com/xiplugin/FakePlayerPlus/commit/08860ca939ba1d657533825dc98bf6b21a31ad0f))


### Bug Fixes

* call AsyncPlayerPreLoginEvent before spawn ([d31c0a1](https://github.com/xiplugin/FakePlayerPlus/commit/d31c0a10de2c98ee03a843384c906f75818e2d30))
* ensure quitting on spawn failure runs on the main thread ([6deef83](https://github.com/xiplugin/FakePlayerPlus/commit/6deef83dd28c0b3eaa1993a53a1d65c71fbbc8ff))

## [1.2.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.1.4...v1.2.0) (2026-06-28)


### Features

* implement fakeplayer default skin option ([54e94ac](https://github.com/xiplugin/FakePlayerPlus/commit/54e94ac92addfea1861b4b996613ea4b02e4ffef))


### Bug Fixes

* admin cannot select unowned fakeplayer ([5835328](https://github.com/xiplugin/FakePlayerPlus/commit/583532802a2e88c26f4d0c71b154720d6274bdd9))
* unable to remove fake players in 26.2 ([c916968](https://github.com/xiplugin/FakePlayerPlus/commit/c9169682604a4880dfeaf415eb2f9739e7e613e8))

## [1.1.4](https://github.com/xiplugin/FakePlayerPlus/compare/v1.1.3...v1.1.4) (2026-06-27)


### Bug Fixes

* admin cannot open unowned fakeplayer inventory ([65b5a86](https://github.com/xiplugin/FakePlayerPlus/commit/65b5a8657331b75d00a60d997b4c28b060919242))

## [1.1.3](https://github.com/xiplugin/FakePlayerPlus/compare/v1.1.2...v1.1.3) (2026-06-27)


### Bug Fixes

* remove unused code ([d8aaf0d](https://github.com/xiplugin/FakePlayerPlus/commit/d8aaf0d86d2e312b836aa8ed9c777bdeb8b99c12))

## [1.1.2](https://github.com/xiplugin/FakePlayerPlus/compare/v1.1.1...v1.1.2) (2026-06-27)


### Bug Fixes

* rectify improper api usage and ([72052e5](https://github.com/xiplugin/FakePlayerPlus/commit/72052e5762f72e3bc362275c20ab60922d43362c))

## [1.1.1](https://github.com/xiplugin/FakePlayerPlus/compare/v1.1.0...v1.1.1) (2026-06-27)


### Bug Fixes

* unable to send chat messages without a chat plugin ([174239b](https://github.com/xiplugin/FakePlayerPlus/commit/174239b15b2b8333790565b50a58c16acbabf0d2))
* update getDestroyProgress implementation for v26_1_1 ([4512c07](https://github.com/xiplugin/FakePlayerPlus/commit/4512c0761e435396b3523b2f619c9c57a4b7147a))

## [1.1.0](https://github.com/xiplugin/FakePlayerPlus/compare/v1.0.1...v1.1.0) (2026-06-27)


### Features

* support importing fakeplayer data ([6c4e827](https://github.com/xiplugin/FakePlayerPlus/commit/6c4e827dbd61cda652193f4afbcf1a1cd7aee711))

## [1.0.1](https://github.com/xiplugin/FakePlayerPlus/compare/v1.0.0...v1.0.1) (2026-06-26)


### Bug Fixes

* reduce click callback lifetime to prevent memory leak ([c207cab](https://github.com/xiplugin/FakePlayerPlus/commit/c207cabebbff835cf19373e034853469927b6329))

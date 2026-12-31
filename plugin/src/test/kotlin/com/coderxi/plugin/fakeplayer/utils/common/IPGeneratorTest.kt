package com.coderxi.plugin.fakeplayer.utils.common

import java.net.InetSocketAddress
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class IPGeneratorTest {

    @Test
    fun `next pre-populates numeric hostname to avoid reverse DNS lookups`() {
        val addresses = List(5) { IPGenerator.next() }
        assertEquals(5, addresses.map { it.hostAddress }.toSet().size)

        for (address in addresses) {
            val numericIp = address.hostAddress
            assertTrue(numericIp.startsWith("127."), "Expected loopback IP, got $numericIp")
            // InetAddress.toString() reads holder.hostName directly without invoking the name service;
            // "<ip>/<ip>" confirms the hostname is already populated before getHostName() is called.
            assertEquals("$numericIp/$numericIp", address.toString())
            assertEquals(numericIp, address.hostName)
            assertEquals(numericIp, InetSocketAddress(address, 25565).hostName)
        }
    }

}

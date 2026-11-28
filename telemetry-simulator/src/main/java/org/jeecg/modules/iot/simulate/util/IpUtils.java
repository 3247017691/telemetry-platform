package org.jeecg.modules.iot.simulate.util;

import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * @author muht
 * @date 2025/4/19 18:33
 */
public class IpUtils {






    public static List<String> getLocalIPs() {
        List<String> ipList = new ArrayList<>();
        try {
 
            for (NetworkInterface networkInterface :
                    Collections.list(NetworkInterface.getNetworkInterfaces())) {
 
                if (!networkInterface.isUp() || networkInterface.isLoopback()) {
                    continue;
                }
 
                for (InetAddress inetAddress :
                        Collections.list(networkInterface.getInetAddresses())) {
 
                    if (inetAddress instanceof Inet4Address &&
                            !inetAddress.isLinkLocalAddress()) {
                        ipList.add(inetAddress.getHostAddress());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return ipList;
    }
}

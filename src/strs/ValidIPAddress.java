package strs;

/**
 * 给定一个字符串 queryIP，判断它是一个有效的 IPv4 地址、IPv6 地址还是 Neither。
 *
 * 算法的注意点：
 * 对于 IPv4 地址：
 * 长度为四个，注意最后一个不能是点，不能有前导零，范围在 0-255。
 *
 * 对于 IPv6 地址：
 * 长度为八个，注意最后一个不能是’：‘，范围在 0-FFFF（十六进制）。
 */

public class ValidIPAddress {
    public static void main(String[] args) {
        System.out.println(validIPAddress("192.168.1.1"));
    }

    public static String validIPAddress(String queryIP) {
        if (queryIP.contains(".")) {
            if (queryIP.charAt(queryIP.length() - 1) == '.') {
                return "Neither";
            }
            String[] IPv4 = queryIP.split("\\.");
            if (IPv4.length != 4) {
                return "Neither";
            }
            for (String ip : IPv4) {
                if (ip.length() > 1 && ip.charAt(0) == '0') {
                    return "Neither";
                }
                if (ip.isEmpty() || ip.length() > 3) {
                    return "Neither";
                }
                for (int i = 0; i < ip.length(); i++) {
                    if (ip.charAt(i) < '0' || ip.charAt(i) > '9') {
                        return "Neither";
                    }
                }
                if (Integer.parseInt(ip) > 255) {
                    return "Neither";
                }
            }
            return "IPv4";
        } else if (queryIP.contains(":")) {
            if (queryIP.charAt(queryIP.length() - 1) == ':') {
                return "Neither";
            }
            String[] IPv6 = queryIP.split(":");
            if (IPv6.length != 8) {
                return "Neither";
            }
            for (String ip : IPv6) {
                if (ip.length() > 4 || ip.isEmpty()) {
                    return "Neither";
                }
                for (int i = 0; i < ip.length(); i++) {
                    char temp = ip.charAt(i);
                    if (temp < '0' || temp > '9') {
                        if (temp < 'a' || temp > 'f') {
                            if (temp < 'A' || temp > 'F') {
                                return "Neither";
                            }
                        }
                    }
                }
            }
            return "IPv6";

        } else {
            return "Neither";
        }

    }
}

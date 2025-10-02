package strs;

/**
 *
 * 比较两个版本号 version1 和 version2。
 * * 版本号由一个或多个以 '.' 分隔的数字组成。每个版本号至少包含一个数字。版本号中的数字可以是任意长度。
 * * 版本号的比较规则如下：
 * * 如果 version1 > version2 返回 1，如果 version1 < version2 返回 -1，其他情况返回 0。
 * * 版本号的每个部分都可以包含前导零。
 * * 例如，版本 1.0.1 和 1.0.001 是相等的。
 *
 */

public class CompareVersion {
    public int compareVersion(String version1, String version2) {
        String[] v1 = version1.split("\\.");
        String[] v2 = version2.split("\\.");
        int min_len = Math.min(v1.length, v2.length);
        int i = 0;
        for (; i < min_len; i++) {
            if (Integer.parseInt(v1[i]) < Integer.parseInt(v2[i])) {
                return -1;
            } else if (Integer.parseInt(v1[i]) > Integer.parseInt(v2[i])) {
                return 1;
            }
        }
        if (v1.length == v2.length) {
            return 0;
        } else if (v1.length > v2.length) {
            for (; i < v1.length; i++) {
                if (Integer.parseInt(v1[i]) != 0) {
                    return 1;
                }
            }
        } else {
            for (; i < v2.length; i++) {
                if (Integer.parseInt(v2[i]) != 0) {
                    return -1;
                }
            }
        }

        return 0;
    }
}

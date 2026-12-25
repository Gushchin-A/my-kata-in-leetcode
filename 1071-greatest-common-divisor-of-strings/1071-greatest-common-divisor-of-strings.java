class Solution {
    public String gcdOfStrings(String str1, String str2) {
        if (str1.length() == str2.length()) {
            if (str1.equals(str2)) {
                return str1;
            } else {
                return "";
            }
        }

        String minStr = str1.length() < str2.length() ? str1 : str2;
        String maxStr = str1.length() > str2.length() ? str1 : str2;

        for (int i = 0; i < maxStr.length(); i++) {
            if (maxStr.charAt(i) != minStr.charAt(i % minStr.length())) {
                return "";
            }
        }

        for (int i = minStr.length(); i >= 1; i--) {
            if (minStr.length() % i == 0 && maxStr.length() % i == 0) {
                String candidate = minStr.substring(0, i);

                for (int j = 0; j < minStr.length(); j++) {
                    if (minStr.charAt(j) != candidate.charAt(j % candidate.length())) {
                        return "";
                    }
                }

                for (int j = 0; j < maxStr.length(); j++) {
                    if (maxStr.charAt(j) != candidate.charAt(j % candidate.length())) {
                        return "";
                    }
                }

                return candidate;
            }
        }

        return "";
    }
}

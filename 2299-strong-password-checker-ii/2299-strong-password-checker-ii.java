class Solution {
    static Set<Character> specialChars = Set.of('!', '@', '#', '$', '%', '^', '&', '*', '(', ')', '-', '+');
    public boolean strongPasswordCheckerII(String password) {
        if (password.length() < 8) {
            return false;
        }
        
        boolean hasLowerCase = false;
        boolean hasUpperCase = false;
        boolean hasDigit = false;
        boolean hasSpecialChars = false;
        
        for (int i = 0; i < password.length(); i++) {
            if (i + 1 < password.length()) {
                if (password.charAt(i) == password.charAt(i + 1)) {
                    return false;
                }
            }
            if (Character.isDigit(password.charAt(i))) {
                hasDigit = true;
            }
            if (Character.isLowerCase(password.charAt(i))) {
                hasLowerCase = true;
            }
            if (Character.isUpperCase(password.charAt(i))) {
                hasUpperCase = true;
            }
            if (specialChars.contains(password.charAt(i))) {
                hasSpecialChars = true;
            }
        }
        
        return hasLowerCase 
        && hasUpperCase 
        && hasDigit
        && hasSpecialChars;
    }
}
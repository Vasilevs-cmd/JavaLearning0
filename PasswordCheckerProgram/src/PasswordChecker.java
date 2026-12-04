public class PasswordChecker {
    private boolean isMinLengthInitialized = false;
    private int minLength;

    private boolean isMaxRepeatsInitialized = false;
    private int maxRepeats;

    public void setMinLength(int minLength) {
        if (minLength < 0) {
            throw new IllegalArgumentException();
        }
        this.minLength = minLength;
        isMinLengthInitialized = true;
    }

    public void setMaxRepeats(int maxRepeats) {
        if (maxRepeats <= 0) {
            throw new IllegalArgumentException();
        }
        this.maxRepeats = maxRepeats;
        isMaxRepeatsInitialized = true;
    }

    boolean verify(String password) {
        try {
            if (!isMinLengthInitialized || !isMaxRepeatsInitialized) {
                throw new IllegalStateException();
            }
        } catch (IllegalStateException e) {
            e.printStackTrace();
            System.out.println("Не все Параметры проверки заданы.");
        }

        boolean isLengthSuccess = true;
        if (minLength > password.length()) {
            isLengthSuccess = false;
        }

        boolean isRepeatsSuccess = true;
        int count = 1;
        for (int i = 1; i < password.length(); i++) {
            if (password.charAt(i - 1) == password.charAt(i)) {
                count++;
                if (count > maxRepeats) {
                    isRepeatsSuccess = false;
                }
            }
        }

        return isLengthSuccess && isRepeatsSuccess;
    }
}

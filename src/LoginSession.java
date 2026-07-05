public class LoginSession {
    private final String username;
    private int failedAttempts;

    public static final int MAX_FAILED_ATTEMPTS = 3;

    public LoginSession(String username) {
        this.username = username;
        failedAttempts = 0;
    }

    public void failLogin(){
        failedAttempts++;

    }

    public void successLogin (){
        failedAttempts=0;

    }

    public boolean isBlocked(){
        return failedAttempts >= MAX_FAILED_ATTEMPTS;
    }

    public void printStatus(){
        System.out.println(username + ": failedAttempts = " + failedAttempts + ", blocked = "+ isBlocked());
    }
}


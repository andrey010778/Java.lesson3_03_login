public class Main {
    public static void main(String[] args){
        LoginSession session = new LoginSession("student_java");

        session.printStatus();

        session.failLogin();
        session.printStatus();

        session.failLogin();
        session.printStatus();

        session.failLogin();
        session.printStatus();
    }
}
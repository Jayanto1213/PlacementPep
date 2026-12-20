@FunctionalInterface
interface Message{
    void show();
}

public class LambdaExpressionPractice {
    public static void main(String[] args) {
        Message obj =()->
            System.out.println("Welcome to Java 8!");
        obj.show();
    }
}

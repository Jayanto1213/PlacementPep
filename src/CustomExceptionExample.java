class InvalidAgeException extends Exception{
    InvalidAgeException(String message){
        super(message);
    }
}

public class CustomExceptionExample {
    static void checkAge(int age)throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Age must be 18+");
        }
        System.out.println("Eligible");
    }

    public static void main(String[] args) {
        try{
            checkAge(18);
        }
        catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}

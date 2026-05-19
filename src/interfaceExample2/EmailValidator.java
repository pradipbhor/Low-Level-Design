package interfaceExample2;

public class EmailValidator implements Validator {

    public boolean validate(String email) {
        return email != null &&
               !email.contains(" ") &&
               email.endsWith("@gmail.com");
    }
}
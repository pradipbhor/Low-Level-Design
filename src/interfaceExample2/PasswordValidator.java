package interfaceExample2;

public class PasswordValidator implements Validator {

    public boolean validate(String input) {
        return input.length() >= 8;
    }
}
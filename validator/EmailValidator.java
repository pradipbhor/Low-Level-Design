package validator;

public class EmailValidator implements Validator{
    public boolean validate(String input){
        return input.contains("@");
    }
}

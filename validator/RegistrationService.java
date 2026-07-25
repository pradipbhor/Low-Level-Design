package validator;

import java.util.List;

public class RegistrationService {
    private List<Validator> validator;
    public RegistrationService(List<Validator> validator){
        this.validator=validator;
    }
    public void register(String input){
        for(Validator val:validator){
            System.out.println("Input: "+val.validate(input));
        }
    }
}

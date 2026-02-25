package mx.edu.cetys.software_quality_lab.validators;

public class EmailValidatorService {

    public boolean isValid(String email){
        return email != null && !email.isEmpty();
    }

}

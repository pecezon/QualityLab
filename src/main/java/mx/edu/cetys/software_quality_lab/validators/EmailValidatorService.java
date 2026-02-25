package mx.edu.cetys.software_quality_lab.validators;
import java.util.Set;
import java.util.HashSet;
import java.lang.reflect.Array;

public class EmailValidatorService {
    private final Set<Character> user_special_charcodes = new HashSet<>(Set.of('.','-', '_', '+'));
    private final Set<Character> domain_special_charcodes = new HashSet<>(Set.of('.'));
    private final Set<Character> vowels = new HashSet<>(Set.of('a', 'e', 'i', 'o', 'u'));

    // Split email with #
    private String[] splitEmail(String email){
        return email.split("#", 2);
    }

    // Has Valid Characters (1-0, a-z, special characters)
    private boolean ruleOneAndTwo(String email){
        String[] splitedEmail = splitEmail(email);
        String user = splitedEmail.length > 0 ? splitedEmail[0] : "";
        String domain = splitedEmail.length > 1 ? splitedEmail[1] : "";

        // Check User (1-0, a-z, . - _ +)
        for(int i = 0; i < user.length(); i++){
            char c = user.charAt(i);
            if(!Character.isLetterOrDigit(c) && !user_special_charcodes.contains(c)){
                return false;
            }
        }

        // Check Domain
        for(int i = 0; i < domain.length(); i++){
            char c = domain.charAt(i);
            if(!Character.isLetterOrDigit(c) && !domain_special_charcodes.contains(c)){
                return false;
            }
        }

        return true;
    }

    // Separar el user y el domain checar si siquiera existe
    private boolean ruleThree(String email){
        return !(email.equals(splitEmail(email)[0]));
    }

    // Buscar Diptongos
    private boolean ruleFour(String email){
        for(int i = 0; i < email.length() - 1; i++){
            char c = email.charAt(i);
            char nextC = email.charAt(i+1);

            if(vowels.contains(c) && vowels.contains(nextC)){
                return false;
            }
        }

        return true;
    }

    // Check Domain Length
    private boolean ruleFive(String email){
        String[] splitedEmail = splitEmail(email);
        String domain = splitedEmail.length > 1 ? splitedEmail[1] : "";;

        //Check if there is something after the #
        if(domain.isEmpty()){
            return false;
        }

        //Check if there is a domain
        int dotIndex = domain.lastIndexOf('.');
        if(dotIndex == -1){
            return false;
        }

        String realDomain = domain.substring(dotIndex + 1);
        return realDomain.length() <= 5;

    }

    // Check Max Len 45 Characters
    private boolean ruleSix(String email){
        return email.length() <= 47;
    }

    // Mandatory 4 in the email
    private boolean ruleSeven(String email){
        return email.contains("4");
    }

    public boolean isValid(String email){
        return
                email != null &&
                        !email.isEmpty() &&
                        ruleOneAndTwo(email) &&
                        ruleThree(email) &&
                        ruleFour(email) &&
                        ruleFive(email) &&
                        ruleSix(email) &&
                        ruleSeven(email) ;
    }

}

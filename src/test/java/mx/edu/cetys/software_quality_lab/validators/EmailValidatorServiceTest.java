package mx.edu.cetys.software_quality_lab.validators;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class EmailValidatorServiceTest {
    @Test
    void shouldReturnTrue_WhenEmailIsValid(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("p4rr#gm4l.cm");

        //Assert
        assertTrue(isValid);
    }

    @Test
    void shouldReturnFalse_WhenEmailIsNull(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid(null);

        //Assert
        assertFalse(isValid);
    }

    @Test
    void shouldReturnFalse_WhenEmailIsEmpty(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("");

        //Assert
        assertFalse(isValid);
    }

    // Rule 1 and 2 - Invalid characters everything else is valid
    @Test
    void shouldReturnFalse_WhenEmailUserHasInvalidCharacter(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("p!4rr#gm4l.cm");

        //Assert
        assertFalse(isValid);
    }

    // Rule 1 and 2 - Invalid characters everything else is valid
    @Test
    void shouldReturnFalse_WhenEmailDomainHasInvalidCharacter(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("p4rr#gm4l.c!m");

        //Assert
        assertFalse(isValid);
    }

    // Rule 3 - Email does not have a hashtag
    @Test
    void shouldReturnFalse_WhenEmailDoesNotHaveHashtag(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("p4rrgm4l.cm");

        //Assert
        assertFalse(isValid);
    }

    // Rule 4 - Email has diptongo
    @Test
    void shouldReturnFalse_WhenEmailHasDiptongo(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("p4ur#gmail.cm");

        //Assert
        assertFalse(isValid);
    }

    // Rule 5 - Email does not have a valid domain
    @Test
    void shouldReturnFalse_WhenEmailDoesNotHaveValidDomain(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("p4rr#gm4l.to00olong");

        //Assert
        assertFalse(isValid);
    }

    @Test
    void shouldReturnFalse_WhenEmailDoesNotHaveADomain(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("p4rr#");

        //Assert
        assertFalse(isValid);
    }

    @Test
    void shouldReturnFalse_WhenEmailDoesNotHaveADomainWithADot(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("p4rr#perro");

        //Assert
        assertFalse(isValid);
    }

    // Rule 6 - Email exceeds length
    @Test
    void shouldReturnFalse_WhenEmailExceedsLength(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("p4rrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrrr#gm4l.cm");

        //Assert
        assertFalse(isValid);
    }

    // Rule 7 - Email does not have a 4
    @Test
    void shouldReturnFalse_WhenEmailDoesNotHaveFour(){
        // Arrange
        EmailValidatorService emailValidator = new EmailValidatorService();

        //Act
        var isValid = emailValidator.isValid("prrr#gml.cm");

        //Assert
        assertFalse(isValid);
    }
}

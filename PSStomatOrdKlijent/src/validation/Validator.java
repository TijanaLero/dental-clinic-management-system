/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package validation;

import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 *
 * @author Lero
 */
public class Validator {
    private final List<String> validationErrors;
      
    private Validator() {
        validationErrors = new ArrayList();
    }
    
    public static Validator startValidation() {
        return new Validator();
    }
    
    public Validator validateNotNullOrEmpty(String value, String errorMessage) throws ValidationException {
        if (value == null || value.trim().isEmpty()) {
            this.validationErrors.add(errorMessage);
        }
        return this;
    }
    
     public Validator validateNotNull(Object value, String errorMessage) throws ValidationException {
        if (value == null) {
            this.validationErrors.add(errorMessage);
        }
        return this;
    }

    public Validator validateValueIsNumber(String value, String errorMessage) throws ValidationException {
        try {
            if (value != null) {
                new BigDecimal(value);
            } else {
                this.validationErrors.add(errorMessage);
            }
        } catch (NumberFormatException nfe) {
            this.validationErrors.add(errorMessage);
        }
        return this;
    }
    
    public Validator validateValueIsInteger(String value, String errorMessage) {
    try {
        if (value != null) {
            int i = Integer.parseInt(value);
            if(i==0) this.validationErrors.add("Količina ne smije biti jednaka 0!");
            if(i<0) this.validationErrors.add("Morate unijeti pozitivan broj za količinu!");   
        } else {
            this.validationErrors.add(errorMessage);
        }
    } catch (NumberFormatException nfe) {
        this.validationErrors.add(errorMessage);
    }
    return this;
    }
    
    public Validator validateValueIsDouble(String value, String errorMessage) throws ValidationException {
    try {
        if (value != null) {
            double d = Double.parseDouble(value);
            if(d==0) this.validationErrors.add("Cijena ne smije biti jednaka 0!");
            if(d<0){
                this.validationErrors.add("Cijena ne smije biti negativna!");
            }
        } else {
            this.validationErrors.add(errorMessage);
        }
    } catch (NumberFormatException nfe) {
        this.validationErrors.add(errorMessage);
    }
    return this;
}
    
    public Validator validateValueIsDate(String value, String pattern , String errorMessage) throws ValidationException {
        try {
            if (value != null) {
                SimpleDateFormat sdf = new SimpleDateFormat(pattern);
                sdf.parse(value);
            } else {
                this.validationErrors.add(errorMessage);
            }
        } catch (ParseException ex) {
            this.validationErrors.add(errorMessage);
        }
        return this;
    }
    
    public Validator validateListIsNotEmpty(List list , String errorMessage) throws ValidationException {
            if (list == null || list.isEmpty()) {
                this.validationErrors.add(errorMessage);
            }
        return this;
    }

    public void throwIfInvalide() throws ValidationException {
        if (!validationErrors.isEmpty()) {
            throw new ValidationException(this.validationErrors.stream().collect(Collectors.joining("\n")));
        }
    }
    
}

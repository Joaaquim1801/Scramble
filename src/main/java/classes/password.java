package classes;

import java.security.SecureRandom;

public class password {
    private String upper = "ABCDEFGHIJKLNMOPQRSTUVWXYZ";
    private String lower = "abcdefghijklnmopqrstuvwxyz";
    private String numbers = "0123456789";
    private String specialSymbols = "!@#$%^&*()-_+=[]{},.:;";

    private SecureRandom random;

    public password(){
        //random = new Random();
        random =  new SecureRandom();

    }

    public String generatorPassword(int length, boolean includeUpper, boolean includeLower, boolean includeNumbers, boolean includeSymbols){

        StringBuilder passswordBuilder =  new StringBuilder();
        String validCharacters = "";
        if (includeUpper) validCharacters += upper;
        if (includeLower) validCharacters += lower;
        if (includeNumbers) validCharacters += numbers;
        if (includeSymbols) validCharacters += specialSymbols;
        try{
            for (int i = 0; i < length; i++){
                int randomIndex = random.nextInt(validCharacters.length());
                char randomChar = validCharacters.charAt(randomIndex);

                passswordBuilder.append(randomChar);
            }
        }
        catch (Exception e){
            System.out.println("The user has not applied any filter");
            passswordBuilder.append("ERROR! Select at least 1 filter.");
        }


        return passswordBuilder.toString();
    }
}


package classes;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;

public class cryptography {
    private static final String ALGORITHM = "AES";
    private static final int KEY_SIZE = 256;
    private static final String TRANSFORMATION = "AES/CBC/PKCS5Padding";
    private static final String KEY_FILE = "src/config/key_aes.key";

    public static String byteToHex(byte[] bytes ){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < bytes.length; i++) {
            sb.append(String.format("%02X", bytes[i]));
            if (i % 4 == 3 && i != bytes.length - 1) sb.append("  ");
            else if (i != bytes.length - 1) sb.append(" ");
        }
        return sb.toString();
    }

    public static SecretKey getOrCreateKey() throws IOException, NoSuchAlgorithmException {
        File keyFile = new File(KEY_FILE);
        if(keyFile.exists()){
            if(!Files.exists(Paths.get(KEY_FILE))){
                throw new IllegalStateException("Key not found" + KEY_FILE +
                        "\n Run the main script first to generate the key");
            }

            byte[] keyBytes = Files.readAllBytes(Paths.get(KEY_FILE));
            return new SecretKeySpec(keyBytes, ALGORITHM);
        }
        else{
            KeyGenerator keyGen =  KeyGenerator.getInstance(ALGORITHM);
            keyGen.init(KEY_SIZE);
            SecretKey secretKey = keyGen.generateKey();
            byte[] keyBytes =  secretKey.getEncoded();
            try(FileOutputStream fos = new FileOutputStream(KEY_FILE)){
                fos.write(keyBytes);
            }
            catch (Exception e){
                System.out.println("An error arise in generating key process!" + "\n" + e.getMessage());
            }
            System.out.println("Sucess for creating and saving key! ");
            return secretKey;
        }
    }

    public static String encrypt(String plainText, SecretKey key) throws Exception{
        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        byte[] iv =  new byte[16];
        new SecureRandom().nextBytes(iv);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        cipher.init(Cipher.ENCRYPT_MODE,key, ivSpec);
        byte[] encrypted = cipher.doFinal(plainText.getBytes());

        byte[] combined = new byte[iv.length + encrypted.length];
        System.arraycopy(iv, 0, combined, 0, iv.length);
        System.arraycopy(encrypted, 0, combined, iv.length, encrypted.length);

        return Base64.getEncoder().encodeToString(combined);
    }

    public static String decrypt(String input, SecretKey key) throws Exception {
        byte[] combined = Base64.getDecoder().decode(input);
        byte[] iv = new byte[16];
        byte[] encrypted = new byte[combined.length - 16];
        System.arraycopy(combined, 0, iv, 0, 16 );
        System.arraycopy(combined,16, encrypted, 0, encrypted.length);

        Cipher cipher = Cipher.getInstance(TRANSFORMATION);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);
        cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);
        byte[] decrypted = cipher.doFinal(encrypted);
        return new String(decrypted, "UTF-8");
    }
}

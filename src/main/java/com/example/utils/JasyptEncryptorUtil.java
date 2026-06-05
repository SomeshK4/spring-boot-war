package com.example.utils;

import org.jasypt.util.text.AES256TextEncryptor;

public class JasyptEncryptorUtil {

     static void main() {

        String masterPassword = "mySecretKey"; // same as env var

        AES256TextEncryptor encryptor = new AES256TextEncryptor();
        encryptor.setPassword(masterPassword);

        String plainPassword = "mypassword123";

        String encPassword = encryptor.encrypt(plainPassword);

        System.out.println("Encrypted Username: ENC(" + encPassword + ")");
    }
}
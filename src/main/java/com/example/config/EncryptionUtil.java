package com.example.config;

import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;

/**
 * One-off helper to generate encrypted values for {@code application.properties}
 * using the SAME {@link TextEncryptor} ({@link Encryptors#delux}) that
 * {@link CryptoConfig} exposes at runtime.
 *
 * <p>Run from project root after a {@code mvn compile}:
 * <pre>
 *   mvn -q exec:java -Dexec.mainClass=com.example.config.EncryptionUtil ^
 *       -Dexec.args="MyS3cretP@ss my-super-secret-key-change-me deadbeefcafebabe"
 * </pre>
 * or with a plain classpath:
 * <pre>
 *   java -cp target\classes;&lt;spring-security-crypto.jar&gt; ^
 *        com.example.config.EncryptionUtil MyS3cretP@ss
 * </pre>
 * Then paste the printed value (no {cipher} prefix) into the corresponding
 * {@code *.encrypted} property.
 *
 * @author Somesh Kumar
 */
public final class EncryptionUtil {

    private static final String DEFAULT_KEY  = "my-super-secret-key-change-me";
    private static final String DEFAULT_SALT = "deadbeefcafebabe"; // hex, even length

    private EncryptionUtil() {
    }

    public static String encrypt(String key, String salt, String plainText) {
        TextEncryptor encryptor = Encryptors.delux(key, salt);
        return encryptor.encrypt(plainText);
    }

    public static String decrypt(String key, String salt, String cipherText) {
        TextEncryptor encryptor = Encryptors.delux(key, salt);
        return encryptor.decrypt(cipherText);
    }

    public static void main(String[] args) {
        if (args.length < 1) {
            System.err.println("Usage: EncryptionUtil <plain-text> [encrypt-key] [hex-salt]");
            System.exit(1);
        }
        String plain = args[0];
        String key   = args.length > 1 ? args[1] : DEFAULT_KEY;
        String salt  = args.length > 2 ? args[2] : DEFAULT_SALT;

        String cipher = encrypt(key, salt, plain);
        System.out.println("encrypt.key       = " + key);
        System.out.println("encrypt.salt      = " + salt);
        System.out.println("plain text        = " + plain);
        System.out.println("encrypted value   = " + cipher);
        System.out.println("round-trip decrypt= " + decrypt(key, salt, cipher));
    }
}


package com.example.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.encrypt.Encryptors;
import org.springframework.security.crypto.encrypt.TextEncryptor;

/**
 * Exposes a single {@link TextEncryptor} bean used to decrypt secrets
 * (DB password, MQ password, etc.) that are stored encrypted in
 * {@code application.properties}.
 *
 * <p>Uses {@link Encryptors#delux(CharSequence, CharSequence)} — AES-256 in
 * CBC mode with PBKDF2WithHmacSHA1 key derivation. The salt MUST be a
 * hex-encoded string (even length, chars {@code 0-9 a-f}).
 *
 * <p>For production, supply both {@code encrypt.key} and {@code encrypt.salt}
 * via environment variables (or a JVM {@code -D} flag), never commit them.
 *
 * @author Somesh Kumar
 */
@Configuration
public class CryptoConfig {

    @Bean
    public TextEncryptor textEncryptor(
            @Value("${encrypt.key}") String key,
            @Value("${encrypt.salt}") String salt) {
        return Encryptors.delux(key, salt);
    }
}


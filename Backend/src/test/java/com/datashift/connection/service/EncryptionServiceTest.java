package com.datashift.connection.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Base64;

import static org.junit.jupiter.api.Assertions.*;

class EncryptionServiceTest {

    private EncryptionService encryptionService;

    @BeforeEach
    void setUp() {

        String testKey = Base64.getEncoder().encodeToString(
                new byte[32]
        );

        encryptionService = new EncryptionService(testKey);
    }

    @Test
    void shouldEncryptAndDecryptSuccessfully() throws Exception {

        String original = "mongodb://test-user:test-password@localhost:27017/testdb";

        String encrypted = encryptionService.encrypt(original);

        String decrypted = encryptionService.decrypt(encrypted);

        assertNotEquals(original, encrypted);
        assertEquals(original, decrypted);
    }

    @Test
    void shouldGenerateDifferentCiphertextForSameInput() throws Exception {

        String original = "test-database-uri";

        String encrypted1 = encryptionService.encrypt(original);
        String encrypted2 = encryptionService.encrypt(original);

        assertNotEquals(encrypted1, encrypted2);
    }

    @Test
    void shouldRejectTamperedCiphertext() throws Exception {

        String encrypted = encryptionService.encrypt("test-database-uri");

        byte[] data = Base64.getDecoder().decode(encrypted);

        data[data.length - 1] ^= 1;

        String tampered = Base64.getEncoder().encodeToString(data);

        assertThrows(
                Exception.class,
                () -> encryptionService.decrypt(tampered)
        );
    }
}
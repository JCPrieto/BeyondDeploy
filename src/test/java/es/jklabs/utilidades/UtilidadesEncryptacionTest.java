package es.jklabs.utilidades;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;

import static org.junit.Assert.*;

public class UtilidadesEncryptacionTest {

    private Path tempDir;

    @Before
    public void setup() throws Exception {
        tempDir = Files.createTempDirectory("bd-secure");
        System.setProperty("beyonddeploy.storage.dir", tempDir.toString());
        byte[] key = new byte[32];
        new java.security.SecureRandom().nextBytes(key);
        System.setProperty("beyonddeploy.masterkey.b64", Base64.getEncoder().encodeToString(key));
        SecureStorageManager.resetForTest();
    }

    @After
    public void cleanup() {
        SecureStorageManager.resetForTest();
        System.clearProperty("beyonddeploy.storage.dir");
        System.clearProperty("beyonddeploy.masterkey.b64");
    }

    @Test
    public void encryptDecryptRoundtrip() {
        String original = "secreto-123";

        String encrypted = UtilidadesEncryptacion.encrypt(original);

        assertNotNull(encrypted);
        assertTrue(encrypted.startsWith("ref:"));
        assertEquals(original, UtilidadesEncryptacion.decrypt(encrypted));
    }

    @Test
    public void encryptNoGuardaTextoPlanoEnVault() throws Exception {
        String original = "secreto-super-sensible";

        UtilidadesEncryptacion.encrypt(original);

        String vault = Files.readString(tempDir.resolve("credentials-config.json"));
        assertFalse(vault.contains(original));
        assertTrue(vault.contains("nonceB64"));
        assertTrue(vault.contains("ciphertextB64"));
    }

    @Test
    public void encryptGeneraReferenciasYNoncesDiferentesParaMismoTexto() throws Exception {
        String first = UtilidadesEncryptacion.encrypt("mismo-secreto");
        String second = UtilidadesEncryptacion.encrypt("mismo-secreto");

        assertNotEquals(first, second);
        String vault = Files.readString(tempDir.resolve("credentials-config.json"));
        assertEquals(2, contarOcurrencias(vault));
    }

    @Test
    public void decryptConBase64InvalidoLanzaExcepcion() {
        try {
            UtilidadesEncryptacion.decrypt("###no-base64###");
            fail("Se esperaba IllegalStateException");
        } catch (IllegalStateException expected) {
            // esperado
        }
    }

    @Test
    public void encryptConNullLanzaExcepcion() {
        try {
            UtilidadesEncryptacion.encrypt(null);
            fail("Se esperaba IllegalArgumentException");
        } catch (IllegalArgumentException expected) {
            // esperado
        }
    }

    @Test
    public void decryptReferenciaInexistenteLanzaExcepcion() {
        try {
            UtilidadesEncryptacion.decrypt("ref:no-existe");
            fail("Se esperaba IllegalStateException");
        } catch (IllegalStateException expected) {
            // esperado
        }
    }

    private int contarOcurrencias(String text) {
        int count = 0;
        int index = 0;
        while ((index = text.indexOf("ciphertextB64", index)) >= 0) {
            count++;
            index += "ciphertextB64".length();
        }
        return count;
    }
}

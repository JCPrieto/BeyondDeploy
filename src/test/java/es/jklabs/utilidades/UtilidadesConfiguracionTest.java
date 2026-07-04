package es.jklabs.utilidades;

import es.jklabs.json.configuracion.BucketConfig;
import es.jklabs.json.configuracion.CannonicalId;
import es.jklabs.json.configuracion.Configuracion;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import software.amazon.awssdk.regions.Region;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Collections;

import static org.junit.Assert.*;

public class UtilidadesConfiguracionTest {

    @Rule
    public TemporaryFolder temp = new TemporaryFolder();

    @Test
    public void guardarYLeerConfiguracionMantieneDatos() throws Exception {
        File configFile = temp.newFile("config.json");
        Configuracion configuracion = new Configuracion();
        BucketConfig bucket = new BucketConfig();
        bucket.setBucketName("bucket");
        bucket.setAccesKey("access");
        bucket.setSecretKey("ref:secret");
        bucket.setRegion(Region.EU_WEST_1);
        configuracion.setBucketConfig(bucket);
        configuracion.setCannonicalIds(Collections.singletonList(new CannonicalId("cuenta", "canonical-id")));

        UtilidadesConfiguracion.guardarConfiguracion(configuracion, configFile);
        Configuracion leida = UtilidadesConfiguracion.loadConfig(configFile);

        assertNotNull(leida);
        assertEquals("bucket", leida.getBucketConfig().getBucketName());
        assertEquals("access", leida.getBucketConfig().getAccesKey());
        assertEquals("ref:secret", leida.getBucketConfig().getSecretKey());
        assertEquals(Region.EU_WEST_1, leida.getBucketConfig().getRegion());
        assertEquals("canonical-id", leida.getCannonicalIds().getFirst().getId());
    }

    @Test
    public void loadConfigIgnoraCamposDesconocidosYNormalizaRegionLegacy() throws Exception {
        File configFile = temp.newFile("config-legacy.json");
        String json = "{"
                + "\"campoDesconocido\":\"valor\","
                + "\"bucketConfig\":{"
                + "\"bucketName\":\"bucket\","
                + "\"accesKey\":\"access\","
                + "\"secretKey\":\"ref:secret\","
                + "\"region\":\"EU_WEST_1\","
                + "\"extra\":\"ignorado\""
                + "},"
                + "\"cannonicalIds\":[]"
                + "}";
        Files.writeString(configFile.toPath(), json, StandardCharsets.UTF_8);

        Configuracion leida = UtilidadesConfiguracion.loadConfig(configFile);

        assertNotNull(leida);
        assertEquals("bucket", leida.getBucketConfig().getBucketName());
        assertEquals(Region.EU_WEST_1, leida.getBucketConfig().getRegion());
    }

    @Test
    public void loadConfigDevuelveNullSiNoExiste() {
        File missing = new File(temp.getRoot(), "no-existe.json");

        Configuracion leida = UtilidadesConfiguracion.loadConfig(missing);

        assertNull(leida);
    }
}

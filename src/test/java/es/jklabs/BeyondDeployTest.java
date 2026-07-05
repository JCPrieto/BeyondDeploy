package es.jklabs;

import es.jklabs.gui.MainUI;
import es.jklabs.gui.configuracion.ConfiguracionUI;
import es.jklabs.json.configuracion.Configuracion;
import org.junit.After;
import org.junit.Test;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class BeyondDeployTest {

    @After
    public void limpiarInterrupcion() {
        Thread.interrupted();
    }

    @Test
    public void mostrarAplicacionAbreConfiguracionYPrincipalSiNoHayConfiguracion() {
        BeyondDeployStub app = new BeyondDeployStub();

        app.mostrarAplicacion(null);

        assertEquals(1, app.configuracionesCreadas);
        assertSame(app.configuracionCreada, app.configuracionesMain.getFirst());
        assertSame(app.configuracionCreada, app.configuracionesDialogo.getFirst());
        assertEquals(List.of("configuracion", "principal"), app.ventanasVisibles);
    }

    @Test
    public void mostrarAplicacionAbreSoloPrincipalSiHayConfiguracion() {
        BeyondDeployStub app = new BeyondDeployStub();
        Configuracion configuracion = new Configuracion();

        app.mostrarAplicacion(configuracion);

        assertEquals(0, app.configuracionesCreadas);
        assertEquals(List.of(configuracion), app.configuracionesMain);
        assertTrue(app.configuracionesDialogo.isEmpty());
        assertEquals(List.of("principal"), app.ventanasVisibles);
    }

    @Test
    public void gestionarErrorCargaMarcaElHiloComoInterrumpido() {
        BeyondDeploy app = new BeyondDeploy();

        app.gestionarErrorCarga(new Exception("fallo de carga"));

        assertTrue(Thread.currentThread().isInterrupted());
    }

    private static class BeyondDeployStub extends BeyondDeploy {

        private final List<Configuracion> configuracionesMain = new ArrayList<>();
        private final List<Configuracion> configuracionesDialogo = new ArrayList<>();
        private final List<String> ventanasVisibles = new ArrayList<>();
        private Configuracion configuracionCreada;
        private int configuracionesCreadas;

        @Override
        Configuracion crearConfiguracion() {
            configuracionesCreadas++;
            configuracionCreada = new Configuracion();
            return configuracionCreada;
        }

        @Override
        MainUI crearMainUI(Configuracion configuracion) {
            configuracionesMain.add(configuracion);
            return null;
        }

        @Override
        ConfiguracionUI crearConfiguracionUI(MainUI mainUI, Configuracion configuracion) {
            configuracionesDialogo.add(configuracion);
            return null;
        }

        @Override
        void mostrar(JFrame ventana) {
            ventanasVisibles.add("principal");
        }

        @Override
        void mostrar(JDialog dialogo) {
            ventanasVisibles.add("configuracion");
        }
    }
}

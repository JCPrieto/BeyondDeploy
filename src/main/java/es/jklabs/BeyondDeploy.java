package es.jklabs;

import es.jklabs.gui.MainUI;
import es.jklabs.gui.configuracion.ConfiguracionUI;
import es.jklabs.gui.utilidades.Growls;
import es.jklabs.json.configuracion.Configuracion;
import es.jklabs.utilidades.Logger;
import es.jklabs.utilidades.UtilidadesConfiguracion;

import javax.swing.*;

public class BeyondDeploy {

    public static void main(String[] args) {
        Logger.eliminarLogsVacios();
        Logger.init();
        SwingUtilities.invokeLater(() -> new BeyondDeploy().iniciar());
    }

    void iniciar() {
        configurarInterfaz();
        crearWorkerConfiguracion().execute();
    }

    private void configurarInterfaz() {
        try {
            Growls.init();
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException |
                 UnsupportedLookAndFeelException e) {
            Logger.error("Cargar el LookAndFeel del S.O", e);
        }
    }

    private SwingWorker<Configuracion, Void> crearWorkerConfiguracion() {
        return new SwingWorker<>() {
            @Override
            protected Configuracion doInBackground() {
                return UtilidadesConfiguracion.loadConfig();
            }

            @Override
            protected void done() {
                try {
                    mostrarAplicacion(get());
                } catch (Exception e) {
                    gestionarErrorCarga(e);
                }
            }
        };
    }

    void mostrarAplicacion(Configuracion configuracion) {
        if (configuracion == null) {
            mostrarConfiguracionInicial();
        } else {
            mostrarPantallaPrincipal(configuracion);
        }
    }

    private void mostrarConfiguracionInicial() {
        Configuracion configuracion = crearConfiguracion();
        MainUI mainUI = crearMainUI(configuracion);
        ConfiguracionUI configuracionUI = crearConfiguracionUI(mainUI, configuracion);
        mostrar(configuracionUI);
        mostrar(mainUI);
    }

    private void mostrarPantallaPrincipal(Configuracion configuracion) {
        MainUI mainUI = crearMainUI(configuracion);
        mostrar(mainUI);
    }

    Configuracion crearConfiguracion() {
        return new Configuracion();
    }

    MainUI crearMainUI(Configuracion configuracion) {
        return new MainUI(configuracion);
    }

    ConfiguracionUI crearConfiguracionUI(MainUI mainUI, Configuracion configuracion) {
        return new ConfiguracionUI(mainUI, configuracion);
    }

    void mostrar(JFrame ventana) {
        ventana.setVisible(true);
    }

    void mostrar(JDialog dialogo) {
        dialogo.setVisible(true);
    }

    void gestionarErrorCarga(Exception e) {
        Logger.error("Cargar configuracion", e);
        Thread.currentThread().interrupt();
    }
}

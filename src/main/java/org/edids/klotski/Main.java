package org.edids.klotski;

import org.edids.klotski.ui.GameUI;
import javax.swing.*;

public class Main
{
    /**
     * Punto di ingresso dell'applicazione. Avvia l'interfaccia utente del gioco.
     *
     * @param args gli argomenti della riga di comando (non utilizzati).
     */
    public static void main(String[] args)
    {
        try
        {
            // Imposta il look and feel cross-platform per l'interfaccia utente.
            UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
            // Avvia l'interfaccia utente del gioco utilizzando l'invocazione swingUtilities.invokeLater().
            SwingUtilities.invokeLater(() -> new GameUI());
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}

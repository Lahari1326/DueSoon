package edu.cpp.cs2400.starter;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        if (args.length > 0 && args[0].equalsIgnoreCase("cli")) {

            CLI_final cli = new CLI_final();
            cli.run();

        } else {

            SwingUtilities.invokeLater(() -> {
                GUI gui = new GUI();
                gui.showWindow();
            });
        }
    }
}
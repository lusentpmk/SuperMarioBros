package game.ui;

import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class JoinMenu {

    public static class ConnectionData {
        public final String username;
        public final String serverIp;
        public final int serverPort;

        public ConnectionData(String username, String serverIp, int serverPort) {
            this.username = username;
            this.serverIp = serverIp;
            this.serverPort = serverPort;
        }
    }

    public static ConnectionData showJoinDialog() {
        JTextField nameField = new JTextField("Player");
        JTextField ipField = new JTextField("127.0.0.1");
        JTextField portField = new JTextField("5000");
        JPanel panel = new JPanel(new GridLayout(3, 2));
        panel.add(new JLabel("Username:"));
        panel.add(nameField);
        panel.add(new JLabel("Server IP:"));
        panel.add(ipField);
        panel.add(new JLabel("Port:"));
        panel.add(portField);
        int result = JOptionPane.showConfirmDialog(null, panel, "Join Host", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String username = nameField.getText().trim();
            String serverIp = ipField.getText().trim();
            int serverPort = Integer.parseInt(portField.getText().trim());
            return new ConnectionData(username, serverIp, serverPort);
        }
        return null;
    }
}
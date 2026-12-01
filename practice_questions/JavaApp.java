import java.awt.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

class SQLDB {
    public static Connection conn = null;
    public static Statement stmt = null;
    public static ResultSet rset = null;

    public static boolean connect(String dbpath) {
        try {
            Class.forName("org.sqlite.JDBC");
            conn = DriverManager.getConnection("jdbc:sqlite:" + dbpath);
            stmt = conn.createStatement();
            System.out.println(" Connected to SQLite successfully!");
            return true;
        } catch (Exception e) {
            System.err.println(" Database connection failed:");
            e.printStackTrace();
            return false;
        }
    }

    public static void execute(String query) {
        try {
            if (stmt != null) {
                rset = stmt.executeQuery(query);
            } else {
                System.err.println(" Statement is null. Database not connected!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

class Login extends WindowAdapter implements ActionListener {
    Frame f = new Frame("Login");
    Label l1 = new Label("User Name");
    Label l2 = new Label("Password");
    TextField t1 = new TextField();
    TextField t2 = new TextField();
    Button b1 = new Button("Login");
    Button b2 = new Button("Reset");

    Login() {
        f.setTitle("Login");
        f.setSize(350, 200);
        f.setLayout(new GridLayout(3, 2, 10, 10));

        // Hide password characters
        t2.setEchoChar('*');

        f.add(l1);
        f.add(t1);
        f.add(l2);
        f.add(t2);
        f.add(b1);
        f.add(b2);

        b1.addActionListener(this);
        b2.addActionListener(this);
        f.addWindowListener(this);

        f.setLocationRelativeTo(null); // center on screen
        f.setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getActionCommand().equals("Login")) {
            // Point to your login.db file
            String dbPath = "C:\\Users\\tarun\\Downloads\\sqlite-tools-win-x64-3540100\\login.db";

            if (!SQLDB.connect(dbPath)) {
                showDialog("Error: Could not connect to database or driver missing!");
                return;
            }

            String user = t1.getText().trim();
            String pass = t2.getText().trim();

            String q = "SELECT * FROM login WHERE username='" + user + "' AND password='" + pass + "'";
            SQLDB.execute(q);

            String msg = "Invalid user name or password";
            try {
                if (SQLDB.rset != null && SQLDB.rset.next()) {
                    msg = "Login success! Welcome " + SQLDB.rset.getString("username");
                }
            } catch (Exception e1) {
                e1.printStackTrace();
            }

            showDialog(msg);

        } else if (ae.getActionCommand().equals("Reset")) {
            t1.setText("");
            t2.setText("");
        }
    }

    // Helper method to show message dialog
    private void showDialog(String message) {
        Dialog d = new Dialog(f, "Alert", true);
        d.setLayout(new FlowLayout());
        d.setSize(300, 120);
        d.add(new Label(message));

        Button ok = new Button("OK");
        ok.addActionListener(e -> d.setVisible(false));
        d.add(ok);

        d.setLocationRelativeTo(f);
        d.setVisible(true);
    }

    public void windowClosing(WindowEvent we) {
        we.getWindow().dispose();
        System.exit(0);
    }
}

public class JavaApp {
    public static void main(String[] args) {
        new Login();
    }
}
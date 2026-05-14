//Rakshya Kafle

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.ArrayList;

public class PersonGUI extends JFrame {
    private ArrayList<Person> personList = new ArrayList<>();
    private DefaultListModel<Person> listModel = new DefaultListModel<>();
    private JList<Person> displayList = new JList<>(listModel);
    
    private JComboBox<String> typeBox = new JComboBox<>(new String[]{"Person", "RegisteredPerson", "OCCCPerson"});
    private JTextField fName = new JTextField(10), lName = new JTextField(10);
    private JTextField mm = new JTextField(2), dd = new JTextField(2), yy = new JTextField(4);
    private JTextField rId = new JTextField(10), sId = new JTextField(10);
    
    private JMenuItem saveItem, saveAsItem;
    private File activeFile = null;
    private boolean changed = false;

    public PersonGUI() {
        setTitle("Person GUI - Final Project");
        setSize(600, 450);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout());

        // Menus
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem n = new JMenuItem("New"), o = new JMenuItem("Open...");
        saveItem = new JMenuItem("Save"); saveAsItem = new JMenuItem("Save As...");
        JMenuItem e = new JMenuItem("Exit");
        file.add(n); file.add(o); file.addSeparator(); file.add(saveItem); file.add(saveAsItem); file.addSeparator(); file.add(e);
        bar.add(file); setJMenuBar(bar);

        // UI Panels
        JPanel top = new JPanel(new GridLayout(0, 2, 5, 5));
        top.add(new JLabel("Type:")); top.add(typeBox);
        top.add(new JLabel("First Name:")); top.add(fName);
        top.add(new JLabel("Last Name:")); top.add(lName);
        
        JPanel dPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        dPanel.add(mm); dPanel.add(new JLabel("/")); dPanel.add(dd); dPanel.add(new JLabel("/")); dPanel.add(yy);
        top.add(new JLabel("DOB (M/D/Y):")); top.add(dPanel);
        top.add(new JLabel("Reg ID:")); top.add(rId);
        top.add(new JLabel("Student ID:")); top.add(sId);

        add(new JScrollPane(displayList), BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        JButton addBtn = new JButton("Add Person");
        JButton delBtn = new JButton("Delete Selected");
        JPanel bot = new JPanel(); bot.add(addBtn); bot.add(delBtn);
        add(bot, BorderLayout.SOUTH);

        // Logic: Construction Lock
        KeyAdapter lock = new KeyAdapter() { public void keyTyped(KeyEvent e) { saveItem.setEnabled(false); saveAsItem.setEnabled(false); } };
        fName.addKeyListener(lock); lName.addKeyListener(lock);

        addBtn.addActionListener(ev -> {
            try {
                OCCCDate date = new OCCCDate(Integer.parseInt(mm.getText()), Integer.parseInt(dd.getText()), Integer.parseInt(yy.getText()));
                String sel = (String)typeBox.getSelectedItem();
                Person p;
                if(sel.equals("OCCCPerson")) p = new OCCCPerson(fName.getText(), lName.getText(), date, rId.getText(), sId.getText());
                else if(sel.equals("RegisteredPerson")) p = new RegisteredPerson(fName.getText(), lName.getText(), date, rId.getText());
                else p = new Person(fName.getText(), lName.getText(), date);
                
                personList.add(p); listModel.addElement(p);
                changed = true; clear();
                saveItem.setEnabled(true); saveAsItem.setEnabled(true);
            } catch (OCCCDateException ex) {
                JOptionPane.showMessageDialog(this, "Invalid Date!");
                mm.setText(""); dd.setText(""); yy.setText("");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Check inputs!"); }
        });

        delBtn.addActionListener(ev -> {
            int i = displayList.getSelectedIndex();
            if(i != -1) { personList.remove(i); listModel.remove(i); changed = true; }
        });

        // File Logic
        n.addActionListener(ev -> { if(confirm()) { personList.clear(); listModel.clear(); activeFile = null; changed = false; } });
        saveItem.addActionListener(ev -> save(false));
        saveAsItem.addActionListener(ev -> save(true));
        o.addActionListener(ev -> open());
        e.addActionListener(ev -> { if(confirm()) System.exit(0); });
        addWindowListener(new WindowAdapter() { public void windowClosing(WindowEvent ev) { if(confirm()) System.exit(0); } });
    }

    private void clear() { fName.setText(""); lName.setText(""); mm.setText(""); dd.setText(""); yy.setText(""); rId.setText(""); sId.setText(""); }

    private boolean confirm() {
        if(!changed) return true;
        int r = JOptionPane.showConfirmDialog(this, "Save changes?", "Confirm", JOptionPane.YES_NO_CANCEL_OPTION);
        if(r == JOptionPane.YES_OPTION) return save(false);
        return r == JOptionPane.NO_OPTION;
    }

    private boolean save(boolean as) {
        if(as || activeFile == null) {
            JFileChooser j = new JFileChooser();
            if(j.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) activeFile = j.getSelectedFile();
            else return false;
        }
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(activeFile))) {
            out.writeObject(personList); changed = false; return true;
        } catch (Exception ex) { return false; }
    }

    private void open() {
        if(!confirm()) return;
        JFileChooser j = new JFileChooser();
        if(j.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            activeFile = j.getSelectedFile();
            try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(activeFile))) {
                personList = (ArrayList<Person>) in.readObject();
                listModel.clear(); for(Person p : personList) listModel.addElement(p);
                changed = false;
            } catch (Exception ex) { }
        }
    }

    public static void main(String[] args) { SwingUtilities.invokeLater(() -> new PersonGUI().setVisible(true)); }
}
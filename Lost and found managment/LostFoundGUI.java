import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LostFoundGUI extends JFrame implements ActionListener {

    JTextField idField, nameField;
    JComboBox<String> typeBox;
    JTextArea outputArea;

    Item[] list = new Item[50];
    int count = 0;

    public LostFoundGUI() {

        setTitle("Lost and Found Management");
        setSize(520, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());


        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        inputPanel.add(new JLabel("Item ID:"));
        idField = new JTextField();
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Item Name:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Type:"));
        typeBox = new JComboBox<>(new String[]{"Lost", "Found"});
        inputPanel.add(typeBox);

        add(inputPanel, BorderLayout.NORTH);


        JPanel buttonPanel = new JPanel(new FlowLayout());
        String[] btns = {"Add", "Search", "Update", "Delete", "Display"};

        for (String b : btns) {
            JButton btn = new JButton(b);

            if (b.equals("Add"))
                btn.setBackground(new Color(0, 153, 76));
            else if (b.equals("Delete"))
                btn.setBackground(Color.RED);
            else if (b.equals("Update"))
                btn.setBackground(Color.ORANGE);
            else if (b.equals("Search"))
                btn.setBackground(Color.CYAN);
            else
                btn.setBackground(Color.LIGHT_GRAY);

            btn.setForeground(Color.BLACK);
            btn.setOpaque(true);
            btn.setBorderPainted(false);

            btn.addActionListener(this);
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);


        outputArea = new JTextArea(8, 45);
        outputArea.setEditable(false);
        add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        String cmd = e.getActionCommand();
        int id;

        try {
            id = Integer.parseInt(idField.getText());
        } catch (Exception ex) {
            outputArea.setText("Invalid ID!");
            return;
        }

        String name = nameField.getText();

        if (cmd.equals("Add")) {
            if (count < list.length) {
                if (typeBox.getSelectedItem().equals("Lost"))
                    list[count] = new LostItem(id, name);
                else
                    list[count] = new FoundItem(id, name);

                count++;
                outputArea.setText("Item Added");
            } else {
                outputArea.setText("List Full");
            }
        }


        else if (cmd.equals("Search")) {
            for (int i = 0; i < count; i++) {
                if (list[i].getId() == id) {
                    outputArea.setText(list[i].display());
                    return;
                }
            }
            outputArea.setText("Not Found");
        }


        else if (cmd.equals("Update")) {
            for (int i = 0; i < count; i++) {
                if (list[i].getId() == id) {
                    list[i].setName(name);
                    outputArea.setText("Item Updated");
                    return;
                }
            }
            outputArea.setText("Not Found");
        }

        else if (cmd.equals("Delete")) {
            for (int i = 0; i < count; i++) {
                if (list[i].getId() == id) {
                    for (int j = i; j < count - 1; j++) {
                        list[j] = list[j + 1];
                    }
                    count--;
                    outputArea.setText("Item Deleted");
                    return;
                }
            }
            outputArea.setText("Not Found");
        }

        else if (cmd.equals("Display")) {
            String data = "";
            for (int i = 0; i < count; i++) {
                data += list[i].display() + "\n";
            }
            outputArea.setText(data);
        }
    }

    public static void main(String[] args) {
        new LostFoundGUI();
    }
}
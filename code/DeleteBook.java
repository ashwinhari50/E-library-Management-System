package code;

import javax.swing.*;
import java.awt.event.*;
import java.io.File;

public class DeleteBook extends JFrame {

    public DeleteBook() {
        setTitle("Delete Book");
        setSize(400, 200);
        setLayout(null);

        JLabel label = new JLabel("Enter File Name (with .pdf):");
        JTextField fileField = new JTextField();
        JButton deleteBtn = new JButton("Delete");

        label.setBounds(20, 20, 200, 30);
        fileField.setBounds(220, 20, 150, 30);
        deleteBtn.setBounds(150, 80, 100, 30);

        add(label);
        add(fileField);
        add(deleteBtn);

        // Action listener for delete button
        deleteBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String fileName = fileField.getText().trim();

                    if (fileName.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "File name cannot be empty!");
                        return;
                    }

                    // Delete book by file name
                    int status = BookDAO.deleteBookByFileName(fileName);

                    if (status > 0) {
                        // Optional: delete the actual PDF from disk
                        File file = new File("D:\\Library management\\" + fileName);
                        if (file.exists()) {
                            file.delete();
                        }

                        JOptionPane.showMessageDialog(null, "Book removed successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "File not found!");
                    }

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Error deleting book!");
                    ex.printStackTrace();
                }
            }
        });

        setVisible(true);
    }
}

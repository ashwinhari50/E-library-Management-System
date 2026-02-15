package code;

import javax.swing.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.*;

public class AddBook extends JFrame {

    private String selectedPDFPath = null;

    public AddBook() {
        setTitle("Add Book");
        setSize(400, 350);
        setLayout(null);

        // Labels and TextFields
        JLabel lId = new JLabel("Book ID:");
        JLabel lTitle = new JLabel("Title:");
        JLabel lAuthor = new JLabel("Author:");
        JTextField tId = new JTextField();
        JTextField tTitle = new JTextField();
        JTextField tAuthor = new JTextField();
        JButton chooseFileBtn = new JButton("Choose PDF");
        JLabel fileLabel = new JLabel("No file selected");
        JButton submit = new JButton("Add Book");

        // Set bounds
        lId.setBounds(20, 20, 100, 30);
        tId.setBounds(120, 20, 150, 30);
        lTitle.setBounds(20, 60, 100, 30);
        tTitle.setBounds(120, 60, 150, 30);
        lAuthor.setBounds(20, 100, 100, 30);
        tAuthor.setBounds(120, 100, 150, 30);
        chooseFileBtn.setBounds(20, 140, 120, 30);
        fileLabel.setBounds(150, 140, 200, 30);
        submit.setBounds(120, 200, 120, 30);

        // Add components
        add(lId); add(tId);
        add(lTitle); add(tTitle);
        add(lAuthor); add(tAuthor);
        add(chooseFileBtn); add(fileLabel);
        add(submit);

        // Choose PDF button
        chooseFileBtn.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            chooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("PDF Files", "pdf"));

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                selectedPDFPath = selectedFile.getAbsolutePath();
                fileLabel.setText(selectedFile.getName());
            }
        });

        // Submit button
        submit.addActionListener(e -> {
            try {
                String idText = tId.getText().trim();
                String title = tTitle.getText().trim();
                String author = tAuthor.getText().trim();

                if (idText.isEmpty() || title.isEmpty() || author.isEmpty() || selectedPDFPath == null) {
                    JOptionPane.showMessageDialog(this, "Fill all fields and choose a PDF file");
                    return;
                }

                int id = Integer.parseInt(idText); // parse ID

                // Copy PDF to project folder
                String destPath = "D:\\Library management\\" + new File(selectedPDFPath).getName();
                Files.copy(Paths.get(selectedPDFPath), Paths.get(destPath), StandardCopyOption.REPLACE_EXISTING);

                // Call DAO method with manual ID
                int status = BookDAO.addBookWithID(id, title, author, destPath);

                if (status > 0)
                    JOptionPane.showMessageDialog(this, "Book Added Successfully");
                else
                    JOptionPane.showMessageDialog(this, "Failed to Add Book (ID may already exist)");

            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(this, "Book ID must be a number");
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Error adding book!");
            }
        });

        setVisible(true);
    }
}

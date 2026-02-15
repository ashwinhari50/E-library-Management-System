package code;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainMenu extends JFrame {

	public MainMenu() {
        setTitle("Library Management System");
        setSize(400, 300);
        setLayout(new GridLayout(3, 1));

        JButton addBookBtn = new JButton("Add Book");
        JButton viewBooksBtn = new JButton("View Books");
        JButton deleteBookBtn = new JButton("Delete Book");
        JButton exitBtn = new JButton("Exit");

        add(addBookBtn);
        add(viewBooksBtn);
        add(deleteBookBtn);
        add(exitBtn);

        addBookBtn.addActionListener(e -> new AddBook());
        viewBooksBtn.addActionListener(e -> new ViewBooks());
        deleteBookBtn.addActionListener(e -> new DeleteBook());
        exitBtn.addActionListener(e -> System.exit(0));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args) {
        new MainMenu();


	}

}

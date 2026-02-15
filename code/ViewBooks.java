package code;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class ViewBooks extends JFrame {

    public ViewBooks() {
        setTitle("All Books");
        setSize(800, 500);
        setLayout(new BorderLayout());

        // Search panel
        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        JLabel searchLabel = new JLabel("Search:");
        JTextField searchField = new JTextField(30);
        searchPanel.add(searchLabel);
        searchPanel.add(searchField);
        add(searchPanel, BorderLayout.NORTH);

        // Column names
        String[] columnNames = {"ID", "Title", "Author", "Action"};

        // Table model
        DefaultTableModel model = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return column == 3; // only Action column editable
            }
        };

        JTable table = new JTable(model);
        table.setRowHeight(30);

        // Load books from DB
        try (Connection con = DBConnection.getConnection()) {
            String sql = "SELECT id, title, author, file_path FROM books";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("id");
                String title = rs.getString("title");
                String author = rs.getString("author");
                String filePath = rs.getString("file_path");

                JButton openBtn = new JButton("Open");
                openBtn.addActionListener(e -> {
                    try {
                        Desktop.getDesktop().open(new java.io.File(filePath));
                    } catch (Exception ex) {
                        ex.printStackTrace();
                        JOptionPane.showMessageDialog(null, "Cannot open file!");
                    }
                });

                model.addRow(new Object[]{id, title, author, openBtn});
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Render buttons in table
        table.getColumn("Action").setCellRenderer((tbl, value, isSelected, hasFocus, row, col) -> (Component) value);
        table.getColumn("Action").setCellEditor(new DefaultCellEditor(new JCheckBox()) {
            JButton button;
            @Override
            public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
                button = (JButton) value;
                return button;
            }
        });

        // Add row sorter for search
        TableRowSorter<TableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        // Filter rows as user types
        searchField.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { search(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { search(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) { search(); }
            private void search() {
                String text = searchField.getText().trim();
                if (text.length() == 0) {
                    sorter.setRowFilter(null);
                } else {
                    // Filter by ID, Title, or Author
                    sorter.setRowFilter(RowFilter.regexFilter("(?i)" + text, 0, 1, 2));
                }
            }
        });

        JScrollPane sp = new JScrollPane(table);
        add(sp, BorderLayout.CENTER);

        setVisible(true);
    }
}

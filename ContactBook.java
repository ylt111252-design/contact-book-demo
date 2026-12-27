import java.awt.*;
import java.util.*;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

/** Run with java ContactBook.java on a desktop JDK 17+. */
public final class ContactBook {
    record Contact(int id, String name, String email) {}

    static final class Directory {
        private final Map<Integer, Contact> rows = new LinkedHashMap<>();
        private int nextId = 1;

        // A new record has no ID. Validate before changing either the record or the counter.
        Contact save(Integer id, String name, String email) {
            if (id != null && !rows.containsKey(id)) throw new IllegalArgumentException("Unknown ID.");
            name = name.strip();
            email = email.strip().toLowerCase(Locale.ROOT);
            if (name.isEmpty() || name.length() > 50) throw new IllegalArgumentException("Enter a name (1-50 characters).");
            if (email.length() > 100 || !email.matches("[^@\\s]+@[^@\\s]+[.][^@\\s]+"))
                throw new IllegalArgumentException("Enter an email such as ada@example.test.");
            for (Contact c : rows.values()) {
                if (!Objects.equals(c.id(), id) && c.email().equals(email))
                    throw new IllegalArgumentException("That email is already in use.");
            }
            Contact updated = new Contact(id == null ? nextId++ : id, name, email);
            rows.put(updated.id(), updated);
            return updated;
        }

        void remove(int id) { rows.remove(id); }

        List<Contact> find(String query) {
            String part = query.strip().toLowerCase(Locale.ROOT);
            return rows.values().stream().filter(c -> c.name().toLowerCase(Locale.ROOT).contains(part)
                || c.email().contains(part)).toList();
        }
    }

    private static final Color INK = new Color(0x122A40), TEAL = new Color(0x086B67);
    private static final Font BODY = new Font("Dialog", Font.PLAIN, 14);
    private final Directory book = new Directory();
    private final JTextField name = new JTextField(), email = new JTextField(), search = new JTextField();
    private final JLabel status = new JLabel("Fictional entries. Changes last until you close the window.");
    private final DefaultTableModel model = new DefaultTableModel(new String[]{"ID", "Name", "Email"}, 0) {
        public boolean isCellEditable(int row, int col) { return false; }
    };
    private final JTable list = new JTable(model);
    private Integer selected;

    private ContactBook() {
        book.save(null, "Ada Reed", "ada@example.test");
        book.save(null, "Kai Lim", "kai@example.test");
        book.save(null, "Mira Tan", "mira@example.test");
    }

    private static JButton button(String title, Runnable action) {
        JButton b = new JButton(title);
        b.setFont(BODY.deriveFont(Font.BOLD));
        b.setForeground(Color.WHITE);
        b.setBackground(title.equals("Delete") ? new Color(0x943849) : TEAL);
        b.setBorder(new EmptyBorder(9, 15, 9, 15));
        b.addActionListener(e -> action.run());
        return b;
    }

    private JPanel field(String label, JTextField input) {
        JPanel part = new JPanel(new BorderLayout(0, 5));
        part.setOpaque(false);
        JLabel caption = new JLabel(label);
        caption.setForeground(INK);
        caption.setLabelFor(input);
        part.add(caption, BorderLayout.NORTH);
        input.setFont(BODY);
        input.setMargin(new Insets(7, 8, 7, 8));
        part.add(input);
        return part;
    }

    private void clear() {
        list.clearSelection();
        selected = null;
        name.setText("");
        email.setText("");
    }

    private void refresh(String note) {
        clear();
        model.setRowCount(0);
        for (Contact c : book.find(search.getText())) model.addRow(new Object[]{c.id(), c.name(), c.email()});
        status.setForeground(TEAL);
        status.setText(note);
    }

    private void save() {
        try {
            Contact result = book.save(selected, name.getText(), email.getText());
            search.setText("");
            refresh("Saved contact #" + result.id() + ".");
        } catch (IllegalArgumentException ex) {
            status.setForeground(new Color(0x943849));
            status.setText(ex.getMessage());
        }
    }

    private void remove() {
        if (selected == null) { status.setText("Select a row first."); return; }
        if (JOptionPane.showConfirmDialog(list, "Delete contact #" + selected + "?", "Confirm deletion",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            book.remove(selected);
            refresh("Contact removed.");
        }
    }

    private JPanel view() {
        JPanel page = new JPanel(new BorderLayout(0, 18));
        page.setBackground(new Color(0xF2F7FA));
        page.setBorder(new EmptyBorder(23, 26, 18, 26));
        JPanel top = new JPanel(new BorderLayout(12, 0));
        top.setOpaque(false);
        JLabel title = new JLabel("Contact book");
        title.setForeground(INK);
        title.setFont(BODY.deriveFont(Font.BOLD, 27f));
        top.add(title, BorderLayout.WEST);
        search.setColumns(19);
        search.addActionListener(e -> refresh("Select a row to edit, or choose New."));
        top.add(field("Filter by name or email", search));
        top.add(button("Search", () -> refresh("Clear the filter and search again to show all.")), BorderLayout.EAST);
        page.add(top, BorderLayout.NORTH);

        list.setFont(BODY);
        list.setRowHeight(38);
        list.setForeground(INK);
        list.getTableHeader().setPreferredSize(new Dimension(0, 30));
        list.setSelectionBackground(new Color(0xD1F0EC));
        list.setSelectionForeground(INK);
        list.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        list.getColumnModel().getColumn(0).setMaxWidth(58);
        list.setGridColor(new Color(0xE1EBF0));
        list.setFillsViewportHeight(true);
        list.setPreferredScrollableViewportSize(new Dimension(640, 160));
        list.getSelectionModel().addListSelectionListener(e -> {
            int r = list.getSelectedRow();
            if (e.getValueIsAdjusting() || r < 0) return;
            selected = (Integer) model.getValueAt(r, 0);
            name.setText((String) model.getValueAt(r, 1));
            email.setText((String) model.getValueAt(r, 2));
            status.setForeground(TEAL);
            status.setText("Editing #" + selected + ". Choose New to add a separate entry.");
        });
        page.add(new JScrollPane(list), BorderLayout.CENTER);
        JPanel bottom = new JPanel(new BorderLayout(0, 10));
        bottom.setOpaque(false);
        JPanel fields = new JPanel(new GridLayout(1, 2, 16, 0));
        fields.setOpaque(false);
        fields.add(field("Display name", name));
        fields.add(field("Email", email));
        bottom.add(fields, BorderLayout.NORTH);
        JPanel actions = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        actions.setOpaque(false);
        actions.add(button("Save", this::save));
        actions.add(button("New", () -> { clear(); status.setText("Adding a new contact."); name.requestFocusInWindow(); }));
        actions.add(button("Delete", this::remove));
        bottom.add(actions);
        status.setFont(BODY);
        bottom.add(status, BorderLayout.SOUTH);
        page.add(bottom, BorderLayout.SOUTH);
        refresh(status.getText());
        return page;
    }

    static void check(boolean ok) { if (!ok) throw new AssertionError("Contact invariant failed"); }
    static void reject(Runnable op) {
        try { op.run(); } catch (IllegalArgumentException expected) { return; }
        throw new AssertionError("Expected invalid input to be rejected");
    }
    static void test() {
        Directory d = new Directory();
        Contact one = d.save(null, "  Ada  ", "ada@example.test");
        Contact two = d.save(null, "Ada", "other@example.test");
        check(one.id() != two.id() && d.find("ADA").size() == 2);
        reject(() -> d.save(two.id(), "Bad edit", " ADA@example.test "));
        check(d.find("other@").equals(List.of(two)));
        reject(() -> d.save(null, " ", "none@example.test"));
        reject(() -> d.save(null, "Test", "bad"));
        Contact edited = d.save(two.id(), "Mei", "other@example.test");
        check(d.find("MEI").equals(List.of(edited)) && d.find("").size() == 2);
        d.remove(one.id());
        reject(() -> d.save(one.id(), "Stale", "new@example.test"));
        check(d.save(null, "Lee", "ada@example.test").id() > two.id());
        ContactBook app = new ContactBook();
        app.view();
        app.list.setRowSelectionInterval(1, 1);
        app.email.setText("ADA@example.test");
        app.save();
        check(app.selected == 2 && app.model.getValueAt(1, 2).equals("kai@example.test"));
        app.name.setText("New name");
        app.email.setText("kai@example.test");
        app.save();
        check(app.model.getValueAt(1, 1).equals("New name") && app.selected == null);
        System.out.println("PASS directory and editor checks");
    }

    public static void main(String[] args) throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            if (args.length == 1 && args[0].equals("--test")) { test(); return; }
            JFrame window = new JFrame("Contact book");
            window.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            window.setContentPane(new ContactBook().view());
            window.pack();
            window.setMinimumSize(window.getSize());
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}

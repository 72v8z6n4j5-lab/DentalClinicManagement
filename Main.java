package bg.dentalclinic;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;

public class Main extends JFrame {
    private final PatientRepository repository = new PatientRepository();
    private final JTextField first = new JTextField(12), last = new JTextField(12);
    private final JTextField phone = new JTextField(12), email = new JTextField(12);
    private final DefaultTableModel model = new DefaultTableModel(
        new String[]{"ID", "Име", "Фамилия", "Телефон", "Имейл"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(model);

    public Main() {
        super("Управление на пациенти – стоматологичен кабинет");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(820, 480); setLocationRelativeTo(null);
        JPanel form = new JPanel(new GridLayout(2, 4, 8, 6));
        form.setBorder(BorderFactory.createTitledBorder("Данни за пациент"));
        form.add(new JLabel("Име")); form.add(first);
        form.add(new JLabel("Фамилия")); form.add(last);
        form.add(new JLabel("Телефон")); form.add(phone);
        form.add(new JLabel("Имейл")); form.add(email);

        JButton add = new JButton("Добави");
        JButton update = new JButton("Редактирай избрания");
        JButton delete = new JButton("Изтрий избрания");
        JButton refresh = new JButton("Обнови списъка");
        JPanel actions = new JPanel();
        actions.add(add); actions.add(update); actions.add(delete); actions.add(refresh);

        add.addActionListener(e -> run(() -> {
            if (first.getText().isBlank() || last.getText().isBlank())
                throw new IllegalArgumentException("Името и фамилията са задължителни.");
            repository.insert(first.getText().trim(), last.getText().trim(),
                phone.getText().trim(), email.getText().trim());
            clear(); load();
        }));
        update.addActionListener(e -> run(() -> {
            int row = table.getSelectedRow();
            if (row < 0) throw new IllegalArgumentException("Изберете пациент от таблицата.");
            int id = (int) model.getValueAt(row, 0);
            repository.update(id, first.getText().trim(), last.getText().trim(),
                phone.getText().trim(), email.getText().trim());
            clear(); load();
        }));
        delete.addActionListener(e -> run(() -> {
            int row = table.getSelectedRow();
            if (row < 0) throw new IllegalArgumentException("Изберете пациент от таблицата.");
            int id = (int) model.getValueAt(row, 0);
            if (JOptionPane.showConfirmDialog(this, "Да изтрия ли избрания пациент?",
                "Потвърждение", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                repository.delete(id); load();
            }
        }));
        refresh.addActionListener(e -> load());
        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && table.getSelectedRow() >= 0) {
                int r = table.getSelectedRow();
                first.setText(String.valueOf(model.getValueAt(r, 1)));
                last.setText(String.valueOf(model.getValueAt(r, 2)));
                phone.setText(String.valueOf(model.getValueAt(r, 3)));
                email.setText(String.valueOf(model.getValueAt(r, 4)));
            }
        });

        add(form, BorderLayout.NORTH); add(new JScrollPane(table), BorderLayout.CENTER);
        add(actions, BorderLayout.SOUTH);
        load();
    }

    private void load() {
        try {
            model.setRowCount(0);
            for (Patient p : repository.findAll())
                model.addRow(new Object[]{p.getId(), p.getFirstName(), p.getLastName(), p.getPhone(), p.getEmail()});
        } catch (SQLException ex) { showError(ex); }
    }
    private void clear() { first.setText(""); last.setText(""); phone.setText(""); email.setText(""); }
    private void run(SqlOperation operation) {
        try { operation.execute(); }
        catch (Exception ex) { showError(ex); }
    }
    private void showError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Грешка",
            JOptionPane.ERROR_MESSAGE);
    }
    @FunctionalInterface private interface SqlOperation { void execute() throws Exception; }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}

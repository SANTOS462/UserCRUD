import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserCRUD {

    private static final String FILE_NAME = "usuarios.txt";
    private List<User> usuarios = new ArrayList<>();

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UserCRUD().menu());
    }

    public UserCRUD() {
        carregarArquivo();
    }

    // ==========================
    // INTERFACE PRINCIPAL
    // ==========================
    public void menu() {
        JFrame frame = new JFrame("CRUD de Usuários");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 350);

        JButton btnCriar = new JButton("Criar Usuário");
        JButton btnListar = new JButton("Listar Usuários");
        JButton btnEditar = new JButton("Editar Usuário");
        JButton btnDeletar = new JButton("Deletar Usuário");

        btnCriar.addActionListener(e -> criarUsuario());
        btnListar.addActionListener(e -> listarUsuarios());
        btnEditar.addActionListener(e -> editarUsuario());
        btnDeletar.addActionListener(e -> deletarUsuario());

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(4, 1, 10, 10));
        panel.add(btnCriar);
        panel.add(btnListar);
        panel.add(btnEditar);
        panel.add(btnDeletar);

        frame.add(panel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // ==========================
    // CRIAR
    // ==========================
    public void criarUsuario() {
        JTextField idField = new JTextField();
        JTextField nomeField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField senhaField = new JPasswordField();

        JPanel panel = criarFormulario(idField, nomeField, emailField, senhaField);

        int result = JOptionPane.showConfirmDialog(null, panel,
                "Criar Usuário", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            int id = Integer.parseInt(idField.getText());
            String nome = nomeField.getText();
            String email = emailField.getText();
            String senha = new String(senhaField.getPassword());

            usuarios.add(new User(id, nome, email, senha));
            salvarArquivo();

            JOptionPane.showMessageDialog(null, "Usuário criado com sucesso!");
        }
    }

    // ==========================
    // LISTAR
    // ==========================
    public void listarUsuarios() {
        StringBuilder sb = new StringBuilder();

        for (User u : usuarios) {
            sb.append("ID: ").append(u.getId()).append("\n");
            sb.append("Nome: ").append(u.getNome()).append("\n");
            sb.append("Email: ").append(u.getEmail()).append("\n");
            sb.append("Senha: ****\n");
            sb.append("----------------------------\n");
        }

        JOptionPane.showMessageDialog(null, sb.toString());
    }

    // ==========================
    // EDITAR
    // ==========================
    public void editarUsuario() {
        String idStr = JOptionPane.showInputDialog("Digite o ID do usuário:");
        if (idStr == null) return;

        int id = Integer.parseInt(idStr);

        User u = buscarPorId(id);
        if (u == null) {
            JOptionPane.showMessageDialog(null, "Usuário não encontrado.");
            return;
        }

        JTextField nomeField = new JTextField(u.getNome());
        JTextField emailField = new JTextField(u.getEmail());
        JPasswordField senhaField = new JPasswordField(u.getSenha());

        JPanel panel = criarFormularioSomenteDados(nomeField, emailField, senhaField);

        int result = JOptionPane.showConfirmDialog(null, panel,
                "Editar Usuário", JOptionPane.OK_CANCEL_OPTION);

        if (result == JOptionPane.OK_OPTION) {
            u.setNome(nomeField.getText());
            u.setEmail(emailField.getText());
            u.setSenha(new String(senhaField.getPassword()));

            salvarArquivo();
            JOptionPane.showMessageDialog(null, "Usuário atualizado!");
        }
    }

    // ==========================
    // DELETAR
    // ==========================
    public void deletarUsuario() {
        String idStr = JOptionPane.showInputDialog("Digite o ID:");
        if (idStr == null) return;

        int id = Integer.parseInt(idStr);

        User u = buscarPorId(id);
        if (u == null) {
            JOptionPane.showMessageDialog(null, "Usuário não encontrado.");
            return;
        }

        usuarios.remove(u);
        salvarArquivo();

        JOptionPane.showMessageDialog(null, "Usuário removido.");
    }

    // ==========================
    // FORMULÁRIOS
    // ==========================
    private JPanel criarFormulario(JTextField id, JTextField nome, JTextField email, JPasswordField senha) {
        JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));

        panel.add(new JLabel("ID:"));
        panel.add(id);

        panel.add(new JLabel("Nome:"));
        panel.add(nome);

        panel.add(new JLabel("Email:"));
        panel.add(email);

        panel.add(new JLabel("Senha:"));
        panel.add(senha);

        return panel;
    }

    private JPanel criarFormularioSomenteDados(JTextField nome, JTextField email, JPasswordField senha) {
        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));

        panel.add(new JLabel("Nome:"));
        panel.add(nome);

        panel.add(new JLabel("Email:"));
        panel.add(email);

        panel.add(new JLabel("Senha:"));
        panel.add(senha);

        return panel;
    }

    // ==========================
    // FUNÇÕES ÚTEIS
    // ==========================
    private User buscarPorId(int id) {
        return usuarios.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    private void carregarArquivo() {
        try {
            File file = new File(FILE_NAME);
            if (!file.exists()) return;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {
                usuarios.add(User.fromString(line));
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void salvarArquivo() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));

            for (User u : usuarios) {
                bw.write(u.toString());
                bw.newLine();
            }

            bw.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


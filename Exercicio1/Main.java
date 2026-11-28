public class Main {
    public static void main(String[] args) {
        Administrador admin = new Administrador("Joao", "joao@email.com", "Basico");
        admin.setNivelAcesso("Total");
        admin.exibirDados();
    }
}
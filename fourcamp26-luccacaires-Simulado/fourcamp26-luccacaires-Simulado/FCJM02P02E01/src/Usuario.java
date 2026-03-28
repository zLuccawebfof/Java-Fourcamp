public class Usuario {
    private String username;
    private String email;
    private String senha;
    private Assinatura assinatura;

    public Usuario(String u, String e, String s) {
        username = u;
        email = e;
        senha = s;
    }

    public boolean temAssinaturaAtiva() {
        return assinatura != null && !assinatura.isCancelada();
    }

    public String getUsername() { return username; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }

    public Assinatura getAssinatura() { return assinatura; }
    public void setAssinatura(Assinatura a) { assinatura = a; }
}
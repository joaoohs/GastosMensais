package service;

import model.Usuario;

public class UsuarioService {
    private Usuario usuario;

    public UsuarioService(Usuario usuario) {
        this.usuario = usuario;
    }

    public void adicionarGasto(String descricao, double valor, String categoria) {
        usuario.adicionarGasto(descricao, valor, categoria);
    }

    public void listarGastos() {
        if (usuario.getDescricaoGasto().isEmpty()) {
            System.out.println("Nenhum gasto registrado ainda.");
        } else {
            for (int i = 0; i < usuario.getDescricaoGasto().size(); i++) {
                System.out.println(usuario.getDescricaoGasto().get(i) + " - R$ " +
                        usuario.getValorGasto().get(i) + " (" + usuario.getCategoriaGasto().get(i) + ")");
            }
        }
    }

    public double calcularTotal() {
        return usuario.getValorGasto().stream().mapToDouble(Double::doubleValue).sum();
    }
}
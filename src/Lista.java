import java.util.ArrayList;
import java.util.List;

public class Lista {

    private List<Object> lista;

    public Lista() {
        this.lista = new ArrayList<>();
    }

    public List<Object> getLista() {
        return lista;
    }

    public void addLista(Object valor) {
        this.lista.add(valor);
    }

    public void mostrarLista() {
        for (int i = 0; i < this.lista.size(); i++) {
            System.out.println(this.lista.get(i));
        }
    }
}

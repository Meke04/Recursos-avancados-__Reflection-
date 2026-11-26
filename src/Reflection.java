import java.lang.reflect.Constructor;
import java.lang.reflect.Field;


public class Reflection {

    void main(String[] args) throws Exception {


        Object objRetorno = instanciarLista(Lista.class);

        Lista obj = (Lista)objRetorno;

        obj.addLista("frase");
        obj.addLista("frase2");
        obj.addLista("frase3");
        obj.addLista("frase4");
        obj.mostrarLista();

    }

    private static void adcionarValor(Object obj, Object valor) throws Exception {

        Field itensLista = obj.getClass().getDeclaredField("lista");
        itensLista.setAccessible(true);

        Lista lista = (Lista) itensLista.get(obj);

        lista.addLista(valor);
    }


    public static Object instanciarLista(Class a) throws Exception {

        Constructor construtor = a.getConstructor();

        return construtor.newInstance();
    }



}

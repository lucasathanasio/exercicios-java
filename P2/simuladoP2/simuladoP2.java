// PadraoDeFila.java
public interface PadraoDeFila <X> {
    void guardeItem (X item) throws Exception;
    X getItem () throws Exception;
    void removaItem () throws Exception;
}

// FilaConsultavel.java
public class FilaConsultavel<X> extends Fila<X> {
    public /*void*/ FilaConsultavel(int tamMax) throws Exception {
        super(tamMax);
    }

    public int getQuantidade() {
        return this.ultimo+1;
    }

    public boolean isVazia() {
        return this.ultimo==-1; // return this.ultimo+1==0;
    }

    public boolean isCheia() {
        return this.ultimo+1==this.elemento.length;
    }

    public /*void*/ FilaConsultavel(FilaConsultavel<X> modelo) throws Exception {
        super(modelo);
    }

    @Override
    public Object clone() {
        FilaConsultavel<X> retorno=null;

        try {
            retorno = new FilaConsultavel<X> (this);
        } catch (Exception erro) {} // sei que this nunca é null

        return retorno;
    }
}


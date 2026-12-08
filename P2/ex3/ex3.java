// PadraoDePilha.java
public interface PadraoDePilha<X> {
    void empilhe(X item) throws Exception;
    X getTopo() throws Exception;
    void desempilhe() throws Exception;
}

//PilhaComMaior.java
public class PilhaComMaior<X extends Comparable<X>> extends Pilha<X> {
    private X maior;

    public PilhaComMaior(int tamInicial) throws Exception {
        super(empilhe());
        this.maior=null;
    }

    @Override
    public void empilhe(X item) throws Exception {
        super.empilhe(item);
        if (this.maior==null || item.compareTo(this.maior)>0)
            this.maior=item;
    }

    @Override
    public void desempilhe() throws Exception {
        X removido = this.getTopo();
        super.desempilhe();

        if (removido.compareTo(this.maior)==0)
            this.recalculeMaior();
    }

    public int getMaior() throws Exception {
        if (this.maior==null)
            throw new Exception ("Pilha vazia");

        return this.maior;
    }

    public int getMenor() throws Exception {
        if (this.isVazia())
            throw new Exception ("Pilha vazia");

        X menor = (X)this.elemento[0];
        for (int i=1; i<=this.ultimo; i++) {
            X atual = (X)this.elemento[i];
            if (atual.compareTo(menor)<0)
                menor=atual;
        }

        return menor;
    }

    public boolean contem(X item) throws Exception {
        if (item==null)
            throw new Exception ("Item ausente");

        for (int i=0; i<=this.ultimo; i++)
            if (this.elemento[i].equals(item))
                return true;

        return false;
    }

    public int getQuantidade() {
        return this.ultimo + 1;
    }

    public boolean isVazia() {
        return this.ultimo == -1;
    }

    private void recalculeMaior() {
        this.maior=null;
        for (int i=0; i<=this.ultimo; i++) {
            X atual = (X)this.elemento[i];
            if (this.maior==null || atual.compareTo(this.maior)>0)
                this.maior=atual;
        }
    }

    public PilhaComMaior(PilhaComMaior<X> modelo) throws Exception {
        super(modelo);
        this.recalculeMaior();
    }

    @Override
    public Object clone() {
        PilhaComMaior<X> retorno = null;

        try {
            retorno = new PilhaComMaior<X> (this);
        } catch(Exception erro)
        {}

        return retorno;
    }
}
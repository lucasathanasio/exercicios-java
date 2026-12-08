//PadraoDePilha.java
public interface PadraoDePilha <X> {
    void Empilhe(X item) throws Exception;
    X getTopo() throws Exception;
    void Desempilhe() throws Exception;
}

//PilhaMonitorada.java
public class PilhaMonitorada <X> extends Pilha <X> {

    private int MaiorQuantidade;

    public PilhaMonitorada(int tamInicial) throws Exception {
        super(tamInicial);
        this.MaiorQuantidade = 0;
    }

    @Override
    public void Empilhe(X item) throws Exception {
        super.empilhe(item);
        if(this.getQuantidade() > this.MaiorQuantidade)
            this.MaiorQuantidade = this.getQuantidade();
    }

    public int getMaiorQuantidade() {
        return this.MaiorQuantidade;
    }   

    public int getQuantidade() {
        return this.ultimo+1;
    }

    public boolean isVazia() {
        return this.ultimo == -1;
    }

    public boolean isCheia() {
        return this.ultimo+1 == this.elemento.length;
    }

    public void zereMaiorQuantidade() {
        this.MaiorQuantidade = this.getQuantidade();
    }

    @Override
    public String toString() {
        return super.toString()+" | maior quantidade: "+this.MaiorQuantidade;
    }

    @Override
    public boolean equals(Object obj) {
        if(this == obj) return true;
        if(obj == null) return false;
        if(this.getClass() != obj.getClass()) return false;

        PilhaMonitorada<X> pil = (PilhaMonitorada<X>)obj;
        if (!super.equals(pil)) return false;
        if (this.maiorQuantidade!=pil.maiorQuantidade) return false;

        return true;
    }

    @Override
    public int hashCode ()
    {
        int retorno=super.hashCode();

        retorno = retorno*2 + ((Integer)this.maiorQuantidade).hashCode();

        if (retorno<0) retorno=-retorno;
        return retorno;
    }

    public PilhaMonitorada (PilhaMonitorada<X> modelo) throws Exception
    {
        super(modelo);
        this.maiorQuantidade=modelo.maiorQuantidade;
    }

    @Override
    public Object clone ()
    {
        PilhaMonitorada<X> retorno=null;

        try{
            retorno = new PilhaMonitorada<X> (this);
        } catch (Exception erro) {}

        return retorno;
    }
}
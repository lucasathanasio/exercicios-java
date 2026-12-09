//PadraoDeDeque.java
public interface PadraoDeDeque<X> {
    void insiraNoFim(X valor)     throws Exception;
    void insiraNoInicio(X valor)  throws Exception;
    X    getInicio()              throws Exception;
    X    getFim()                 throws Exception;
    void removaDoInicio()         throws Exception;
    void removaDoFim()            throws Exception;
}

//DequeConsultavel.java
public class DequeConsultavel<X> extends Deque<X> {
    private String nome;

    public DequeConsultavel(int tamanho, String nome) throws Exception {
        super(tamanho);
        if(nome == null || nome.equals("")) throw new Exception("Nome inválido");
        this.nome = nome;
    }

    public String getNome() {
        return this.nome;
    }

    public int getQuantidade() {
        return this.ultimo+1;
    }

    public boolean isVazia() {
        return this.ultimo==-1;
    }

    public boolean isCheia() {
        return this.ultimo+1 == this.elemento.length;
    }

    public double getPercentualOcupacao() {
        return (this.ultimo+1) * 100.0 / this.elemento.length;
    }

    @Override
    public String toString() {
        return "Nome.......: " + this.nome + "\n" + super.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null) return false;
        if (obj.getClass() != this.getClass()) return false;
        if (!super.equals(obj)) return false;

        DequeConsultavel<X> dq = (DequeConsultavel<X>) obj;
        if (!this.nome.equals(dq.nome)) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int retorno = super.hashCode();

        retorno = retorno * 2 + this.nome.hashCode();

        if (retorno < 0) retorno = -retorno;
        return retorno;
    }

    public DequeConsultavel(DequeConsultavel<X> modelo) throws Exception {
        super(modelo);
        this.nome = modelo.nome;
    }

    @Override
    public Object clone() {
        DequeConsultavel<X> ret = null;

        try {
            ret = new DequeConsultavel<X>(this);
        } catch (Exception erro) {}

        return ret;
    }
}
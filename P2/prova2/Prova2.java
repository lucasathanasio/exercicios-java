// PadraoDeDuasPilhas.java
public interface PadraoDeDuasPilhas <X> {
    void empilhe1(X item) throws Exception;
    void empilhe2(X item) throws Exception;
    X getTopo1()          throws Exception;
    X getTopo2()          throws Exception;
    void desempilhe1()    throws Exception;
    void desempilhe2()    throws Exception;
}

// DuasPilhasConsultavel.java
public class DuasPilhasConsultavel<X> extends DuasPilhas<X> {
    public DuasPilhasConsultavel(int tamanho) throws Exception {
        super(tamanho);
    }

    public int getQuantidade1() {
        return this.topo1+1;
    }

    public int getQuantidade2() {
        return this.elemento.length - this.topo2;
    }

    public boolean isVazia1() {
        return this.topo1 ==-1;
    }

    public boolean isVazia2() {
        return this.topo2 == this.elemento.length;
    }

    public boolean isCheia() {
        return this.topo1+1 == this.topo2;
    }

    public DuasPilhasConsultavel(DuasPilhasConsultavel<X> modelo) throws Exception {
        super(modelo);
    }

    @Override
    public Object clone() {
        DuasPilhasConsultavel<X> ret = null;
        try {
            ret = new DuasPilhasConsultavel<X>(this);
        }
        catch (Exception erro)
        {} // sei que this nunca é null

        return ret;
    }
}
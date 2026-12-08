//PadraoDeFila.java
public interface PadraoDeFila<X> {
    void guardeItem(X item) throws Exception;
    X getItem() throws Exception;
    void removaItem() throws Exception;
    void limpe() throws Exception;
}

//FilaRastreada.java
public class FilaRastreada<X> extends Fila<X>
{
    private int totalGuardado;
    private X ultimoRemovido;

    public FilaRastreada (int tamInicial) throws Exception
    {
        super(tamInicial);
        this.totalGuardado=0;
        this.ultimoRemovido=null;
    }

    @Override
    public void guardeItem(X item) throws Exception
    {
        super.guardeItem(item);
        this.totalGuardado++;
    }

    @Override
    public void removaItem() throws Exception
    {
        X removido = this.getItem();
        super.removaItem();
        this.ultimoRemovido = (X)Clonador.clone(removido);
    }

    @Override
    public void limpe() throws Exception
    {
        super.limpe();
        this.ultimoRemovido=null;
    }

    public int getTotalGuardado()
    {
        return this.totalGuardado;
    }

    public X getUltimoRemovido() throws Exception
    {
        if (this.ultimoRemovido==null)
            throw new Exception("Nenhum valor foi removido ainda");

        return this.ultimoRemovido;
    }

    public int getQuantidade()
    {
        return this.ultimo+1;
    }

    public boolean isVazia()
    {
        return this.ultimo==-1;
    }

    @Override
    public String toString()
    {
        return super.toString()+" | total guardado: "+this.totalGuardado+
               " | ultimo removido: "+
               (this.ultimoRemovido==null ? "nenhum" : this.ultimoRemovido);
    }

    @Override
    public boolean equals(Object obj)
    {
        if (this==obj) return true;
        if (obj==null) return false;
        if (this.getClass()!=obj.getClass()) return false;

        FilaRastreada<X> fila = (FilaRastreada<X>)obj;
        if (!super.equals(fila)) return false;
        if (this.totalGuardado!=fila.totalGuardado) return false;

        if (this.ultimoRemovido==null)
        {
            if (fila.ultimoRemovido!=null) return false;
        }
        else if (!this.ultimoRemovido.equals(fila.ultimoRemovido))
            return false;

        return true;
    }

    @Override
    public int hashCode()
    {
        int retorno=super.hashCode();

        retorno = retorno*2 + ((Integer)this.totalGuardado).hashCode();
        if (this.ultimoRemovido!=null)
            retorno = retorno*2 + this.ultimoRemovido.hashCode();

        if (retorno<0) retorno=-retorno;
        return retorno;
    }

    public FilaRastreada(FilaRastreada<X> modelo) throws Exception
    {
        super(modelo);
        this.totalGuardado=modelo.totalGuardado;

        if (modelo.ultimoRemovido==null)
            this.ultimoRemovido=null;
        else
            this.ultimoRemovido = (X)Clonador.clone(modelo.ultimoRemovido);
    }

    @Override
    public Object clone()
    {
        FilaRastreada<X> retorno=null;

        try
        {
            retorno = new FilaRastreada<X> (this);
        }
        catch(Exception erro)
        {}

        return retorno;
    }
}
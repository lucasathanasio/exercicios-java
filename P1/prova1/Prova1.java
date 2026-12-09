public class Investimento implements Cloneable {
    private int codigo;
    private String descricao;
    private Data abertura;
    private double valor,
    private double taxa;    

    public Investimento(int c, String d, Data a, double v, double t) throws Exception {
        if (c <= 0) throw new Exception ("Código inválido");
        if (d == null || d.equals("")) throw new Exception ("Descrição inválida");
        if (a == null) throw new Exception ("Data de abertura inválida");
        if (v <= 0) throw new Exception ("Valor inválido");
        if (t <= 0) throw new Exception ("Taxa inválida");

        this.codigo = c;
        this.descricao = d;
        this.abertura = (Data)d.clone(); // A T E N Ç Ã O
        this.valor = v;
        this.taxa = t;
    }

    public void aplicar(double v) throws Exception {
        if (v <= 0) throw new Exception ("Valor inválido");
        this.valor += v;
    }

    public void resgatar(double v) throws Exception {
        if (v <= 0 || v > this.valor) throw new Exception ("Valor inválido");
        this.valor -= v;
    }

    public double getValorProjetado(int qtdMeses) throws Exception {
        if (qtdMeses <= 0) throw new Exception ("Quantidade inválida");
        return this.valor*Math.pow(1+this.taxa,qtdMeses);
    }

    @Override
    public String toString() {
        return "Código.....: " + this.codigo      + "\n" +
               "Descrição..: " + this.descricao    + "\n" +
               "Dt.Abertura: " + this.abertura + "\n" +
               "Valor......: " + this.valor    + "\n" +
               "Taxa.......: " + this.taxa;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null) return false;

        if (obj.getClass()!=this.getClass()) return false;
        Invetimento inv = (Investimento)obj;

        if (this.codigo != inv.codigo) return false;
        if (!this.descricao.equals(inv.descricao)) return false;
        if (!this.abertura.equals(inv.abertura)) return false;
        if (this.valor != inv.valor) return false;
        if (this.taxa != inv.taxa) return false;

        return true;
    }

    @Override
    public int hashCode() {
        int retorno = 1;

        retorno = retorno*2 + ((Integer)this.codigo).hashCode();
        retorno = retorno*2 + this.descricao.hashCode();
        retorno = retorno*2 + this.abertura.hashCode();
        retorno = retorno*2 + ((Double)this.valor).hashCode();
        retorno = retorno*2 + ((Double)this.taxa).hashCode();

        if (retorno < 0) retorno = -retorno;
        return retorno;
    }

    // construtor de cópia
    public Investimento(Investimento modelo) throws Exception {
        if (modelo==null) throw new Exception ("Modelo ausente");

        this.codigo = modelo.codigo;
        this.descricao = modelo.descricao;
        this.abertura = modelo.abertura;
        this.valor = modelo.valor;
        this.taxa = modelo.taxa;
    }

    @Override
    public Object clone() {
        Investimento retorno = null;

        try {
            retorno = new Investimento(this);
        }
        catch(Exception erro)
        {} // sei que não vai dar erro

        return retorno;
    }
}
public class Livro implements Cloneable {

    // Requisito 1
    private String isbn;
    private String titulo;
    private String autor;
    private int paginas;

    // Requisito 2
    public Livro(int isbn, String titulo, String autor, int paginas) throws Exception {

        // Requisitos 3 e 7
        if(isbn == null) throw new Exception("isbn inválido");
        this.isbn = isbn;

        // Requisitos 4 e 7
        if(titulo == null) throw new Exception("Titulo invalido");
        this.titulo = titulo;

        // Requisitos 5 e 7
        if(autor == null) throw new Exception("Autor inválido");
        this.autor = autor;

        // Requisitos 6 e 7
        if (paginas <= 0) throw new Exception("Páginas inválidas");
            this.paginas = paginas;
        }

        // Requisito 8
        public int getISBN() {
            return this.isbn;
        }

        // Requisito 8
        public String getTitulo() {
            return this.titulo;
        }

        // Requisito 8
        public String getAutor() {
            return this.autor;
        }

        // Requisito 8
        public int getPaginas() {
            return this.paginas;
        }

        // Requisitos 9 e 10
        public void setISBN(String isbn) throws Exception {
            if(isbn == null || isbn.equals("")) throw new Exception("isbn inválido");
            this.isbn = isbn;
        }

        // Requisitos 9 e 10
        public void setTitulo(String titulo) throws Exception {
            if(titulo == null || titulo.equals("")) throw new Exception("Título inválido");
            this.titulo = titulo;
        }

        // Requisitos 9 e 10
        public void setAutor(String autor) throws Exception {
            if(autor == null || autor.equals("")) throw new Exception("Autor inválido");
            this.autor = autor;
        }

        // Requisitos 9 e 10
        public void setPaginas(int paginas) throws Exception {
            if(paginas == null || paginas <= 0) throw new Exception("Páginas inválidas");
        }

        // Item Extra
        public Livro(Livro modelo) throws Exception {
            if(modelo == null) throw new Exception("Modelo ausente");

            this.isbn = modelo.isbn;
            this.titulo = modelo.titulo;
            this.autor = modelo.autor;
            this.pagina = modelo.pagina;
        }

        @Override
        public Object clone() {
            Livro ret = null;

            try {
                ret = new Livro(this);
            } catch (Exception erro) {}

            return ret;
        }
}
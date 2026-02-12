package org.diegopacco.exercicesSolid;

class Libro {
    private String titulo;
    private String autor;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }
}

class LibroRepositorio {
    public void guardarEnArchivo(Libro libro) {
        // lógica de guardado
        System.out.println("Guardando libro en archivo...");
    }
}

class LibroImpresora {

    public void imprimir(Libro libro) {
        System.out.println(libro.getTitulo() + " - " + libro.getAutor());
    }
}

class LibroEmailService {

    public void enviar(Libro libro, String destinatario) {
        System.out.println("Enviando libro por email a " + destinatario);
    }
}

public class SingleResponsability {
    public static void main(String[] args) {
        Libro libro = new Libro("Clean Code", "Robert C. Martin");

        LibroRepositorio repo = new LibroRepositorio();
        repo.guardarEnArchivo(libro);

        LibroImpresora impresora = new LibroImpresora();
        impresora.imprimir(libro);

        LibroEmailService email = new LibroEmailService();
        email.enviar(libro, "test@mail.com");
    }
}

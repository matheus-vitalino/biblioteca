/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author 026002
 */
public class Livro {
    private String titulo;
    private String genero;
    private String autor;
    private int id;
    
    private int paginas;

    public Livro(String titulo, String genero, String autor, int paginas, int id) {
        validarPaginas(paginas);
        validarAutor(autor);
        validarGenero(genero);
        validarTitulo(titulo);
                
        this.titulo = titulo;
        this.genero = genero;
        this.autor = autor;
        this.paginas = paginas;
        this.id = id;
    }
    
    public int getId() {
        return id;
    }
    
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        validarTitulo(titulo);
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        validarGenero(genero);
        this.genero = genero;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        validarAutor(autor);
        this.autor = autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public void setPaginas(int paginas) {
        validarPaginas(paginas);
        this.paginas = paginas;
    }
    
    public void validarGenero(String texto){
        if(texto.length() < 3 || texto.length() > 50)
            throw new IllegalArgumentException("O gênero deve ter entre 3 e 50 digitos.");  
    }
    
    public void validarTitulo(String texto){
        if(texto.length() < 3 || texto.length() > 100)
            throw new IllegalArgumentException("O titulo deve ter entre 3 e 100 digitos.");  
    }
    
    public void validarAutor(String texto){
        if(texto.length() < 3 || texto.length() > 100)
            throw new IllegalArgumentException("O nome do autor deve ter entre 3 e 100 letras.");  
    }
    
    public void validarPaginas(int paginas){
        if(paginas < 20)
            throw new IllegalArgumentException("O livro deve ter pelo menos 20 páginas.");  
    }
}

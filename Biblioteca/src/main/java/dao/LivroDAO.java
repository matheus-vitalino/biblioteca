/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import models.Livro;

/**
 *
 * @author 026002
 */
public class LivroDAO {
    public void cadastrar(Livro livro) throws SQLException
    {
        String sql = "INSERT INTO livros VALUES(?, ?, ?, ?, ?)";
        
        PreparedStatement ps;
        ps = Conexao.getConexao().prepareStatement(sql);
        
        ps.setInt(1, 0);
        ps.setString(2, livro.getTitulo());
        ps.setString(3, livro.getGenero());
        ps.setString(4, livro.getAutor());
        ps.setInt(5, livro.getPaginas());
        
        ps.execute();
        ps.close();
    }
    
    public void remover(Livro livro) throws SQLException
    {
        String sql = "DELETE FROM LIVROS WHERE ID = " + livro.getId();
        
        PreparedStatement ps;
        ps = Conexao.getConexao().prepareStatement(sql);
        
        ps.execute();
        ps.close();
    }
    
    public List<Livro> listar() throws SQLException
    {
        String sql = "SELECT * FROM LIVROS";
        List<Livro> livros = new ArrayList<>();
        
        PreparedStatement ps;
        ps = Conexao.getConexao().prepareStatement(sql);
        
        ResultSet rs = ps.executeQuery();
        
        while(rs.next()) {
            String titulo = rs.getString("Titulo");
            String genero = rs.getString("Genero");
            String autor = rs.getString("Autor");
            int paginas = rs.getInt("Paginas");
            int id = rs.getInt("Id");
                        
            Livro livro = new Livro(titulo, genero, autor, paginas, id);
            livros.add(livro);
        }
        ps.close();
        
        return livros;
    }
}

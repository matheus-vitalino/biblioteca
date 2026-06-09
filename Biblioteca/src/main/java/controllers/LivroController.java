/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import dao.LivroDAO;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JPanel;
import models.Livro;

/**
 *
 * @author 026002
 */
public class LivroController {
    private LivroDAO dao = new LivroDAO();
    
    public boolean cadastrarLivro(Livro livro)
    {
        try
        {
            dao.cadastrar(livro);
            return true;
        }
        catch(SQLException ex)
        {
            System.out.println(ex.getMessage());
            return false;
        }
        catch(Exception ex)
        {
            System.out.println(ex.getMessage());
            return false;
        }
    }
    
    public boolean remover(Livro livro) throws SQLException
    {
        try
        {
            dao.remover(livro);
            return true;
        }
        catch(Exception ex)
        {
            System.out.println(ex.getMessage());
            return false;
        }
    }
    
    public List<Livro> buscarLivros()
    {
        try
        {
            return dao.listar();
        }
         catch(SQLException ex)
        {
            System.out.println(ex.getMessage());
            return null;
        }
        catch(Exception ex)
        {
            System.out.println(ex.getMessage());
            return null;
        }
    }
}

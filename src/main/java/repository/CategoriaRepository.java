package repository;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Categoria;

public class CategoriaRepository {

    public boolean InsertarCategoria(Categoria categoria) {
        if (categoria.getNom_categoria() == null || categoria.getNom_categoria().trim().isEmpty()) {
            System.err.println("Error: El nombre de la categoría es obligatorio.");
            return false;
        }

        if (categoria.getEmail() == null || categoria.getEmail().trim().isEmpty()) {
            System.err.println("Error: El email de la categoría es obligatorio.");
            return false;
        }

        String sql = "INSERT INTO Categoria (nom_categoria, email, estado) VALUES (?, ?, ?)";
        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, categoria.getNom_categoria());
            preparedStatement.setString(2, categoria.getEmail());
            preparedStatement.setString(3, categoria.getEstado());

            int filasAfectadas = preparedStatement.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Categoría insertada con éxito");
            } else {
                System.out.println("No se pudo insertar la categoría");
            }
        } catch (Exception e) {
            System.err.println("Error al insertar categoría: " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    public List<Categoria> ListarCategorias() {
        String sql = "SELECT * FROM Categoria";
        List<Categoria> categorias = new ArrayList<>();

        try (Connection connection = Conexion.getConnection()) {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                categorias.add(new Categoria(
                        resultSet.getLong("ID"),
                        resultSet.getString("nom_categoria"),
                        resultSet.getString("email"),
                        resultSet.getString("estado")
                ));
            }

            if (categorias.isEmpty()) {
                System.out.println("No hay categorías registradas.");
            }

        } catch (Exception e) {
            System.err.println("Error al listar categorías: " + e.getMessage());
            e.printStackTrace();
        }
        return categorias;
    }

    public Categoria ConsultarCategoriaPorID(Long ID) {
        String sql = "SELECT * FROM Categoria WHERE ID = ?";
        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setLong(1, ID);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Categoria categoria = new Categoria(
                        resultSet.getLong("ID"),
                        resultSet.getString("nom_categoria"),
                        resultSet.getString("email"),
                        resultSet.getString("estado")
                );
                System.out.println("Categoría encontrada :" + categoria.getNom_categoria());
                System.out.println("Email: " + categoria.getEmail());
                System.out.println("Estado: " + categoria.getEstado());

            } else {
                System.out.println("No se encontró ninguna categoria con ID: " + ID);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void EliminarCategoriaPorID(Long ID) {
        String sql = "DELETE FROM Categoria WHERE ID = ?";
        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setLong(1, ID);
            int filasAfectadas = preparedStatement.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Categoría eliminada con éxito");
            } else {
                System.out.println("No se encontró ninguna categoría con ID: " + ID);
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                System.err.println("No se puede eliminar la categoría porque tiene cursos asociados.");
            } else {
                System.err.println("Error al eliminar categoría: " + e.getMessage());
                e.printStackTrace();
            }
        } catch (Exception e) {
            System.err.println("Error al eliminar categoría: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public void EditarCategoriaPorID(Long ID, String nombre, String email, String estado) {
        String sql = "UPDATE Categoria SET nom_categoria = ?, email = ?, estado = ? WHERE ID = ?";
        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nombre);
            preparedStatement.setString(2, email);
            preparedStatement.setString(3, estado);
            preparedStatement.setLong(4, ID);

            int filasAfectadas = preparedStatement.executeUpdate();

            if (filasAfectadas > 0) {
                System.out.println("Categoría editada con éxito");
            } else {
                System.out.println("No se encontró ninguna categoría con ID: " + ID);
            }
        } catch (Exception e) {
            System.err.println("Error al editar categoría: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package MiServlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;



@WebServlet("/ConexionServlet")
public class ConexionServlet extends HttpServlet {
    private static final String USER = "inmo_user";
    private static final String PASSWORD = "mi_password";
    private static final String URL = "jdbc:mysql://localhost:3306/inmosoft";

    //metodo para mostrar mensaje en HTML
    protected void processRequest(HttpServletRequest request, HttpServletResponse response, String msg)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet ConexionServlet</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet ConexionServlet at " + msg+ "</h1>");
            out.println("</body>");
            out.println("</html>");
        }
    }   
   
 @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String user= request.getParameter("usuario");
        String pass= request.getParameter("password");
        
        try {
            // 🔑 Cargar explícitamente el driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            try (Connection conexion = DriverManager.getConnection(URL, USER, PASSWORD)) {
                if ("admin".equals(user) && "1234".equals(pass)) {
                    processRequest(request, response, "Registro Exitoso");
                } else {
                    processRequest(request, response, "Registro Invalido");
                }
            }
        } catch (ClassNotFoundException e) {
            processRequest(request, response, "Driver JDBC no encontrado: " + e.getMessage());
        } catch (SQLException e) {
            processRequest(request, response, "Error de conexión: " + e.getMessage());
        }
    }
}



    

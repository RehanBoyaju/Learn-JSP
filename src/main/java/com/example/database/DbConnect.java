package com.example.database;
import java.sql.*;

//Autocloseable is a java interface with one method void close() throws Exception
public class DbConnect implements AutoCloseable{

    private static final String URL = "jdbc:postgresql://localhost:5432/school";
    private static final String USER = "reytan";           // your DB user
    private static final String PASSWORD = "Inspiron15"; // your DB password
    Connection conn;
    public DbConnect()
            throws SQLException, ClassNotFoundException
    {
        Class.forName("org.postgresql.Driver");
        conn = DriverManager.getConnection(URL,USER,PASSWORD);
    }
    public ResultSet getStudent(int id) throws SQLException{
        PreparedStatement st = conn.prepareStatement("SELECT * FROM Student WHERE id=?");
        st.setInt(1,id);

        return st.executeQuery();
    }

    @Override
    public void close() throws Exception{

    }
}

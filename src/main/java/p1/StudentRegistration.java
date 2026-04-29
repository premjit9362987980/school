package p1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


@WebServlet("/StudentRegistration")
public class StudentRegistration extends HttpServlet {

	String id=null;
	String name=null;
	String address=null;
	String standard=null;
	ResultSet res=null;
	PreparedStatement pstmt=null;
	Connection con=null;
	String url="jdbc:mysql://localhost:3306/school";//jdbc-java database connectivity
	String userid="root";
	String password="system";

	
	public void init()
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Driver load success");
		}
		catch(Exception e)
		{
			System.out.println("Driver load failed");
		}
		
		try
		{
			Object con = DriverManager.getConnection(url,userid,password);
			System.out.println("Connection success");
		}
		catch(Exception e)
		{
			System.out.println("Connection failed");
		}
	}
		protected void service(HttpServletRequest req, HttpServletResponse response) throws ServletException, IOException 
		{
			try
			{
				id=req.getParameter("student_id");//id=002
				name=req.getParameter("student_id");//id=002
				address=req.getParameter("student_id");//id=002
				standard=req.getParameter("student_id");//id=002	
				
				pstmt=con.prepareStatement("INSERT INTO STUDENTS VALUES(?,?,?,?)");
				
				pstmt.setString(1, id);
				pstmt.setString(2, name);
				pstmt.setString(3, address);
				pstmt.setString(4, standard);
				
				int row=pstmt.executeUpdate();
				
				response.sendRedirect("Data Submitted");
				
			}
			catch(Exception e)
			{
				response.sendRedirect("Failed Submit");
			}
		}
	}
			
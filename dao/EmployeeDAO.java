package in.kce.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {
	//Store Employee
	public boolean saveEmployee(Employee employee) {
		//
		Connection connection=DBUtil.getConnection();
		String query = "INSERT INTO employee2 VALUES(?,?,?)";
		try {
			PreparedStatement preparedStatement=connection.prepareStatement(query);
			preparedStatement.setInt(1, employee.getEmpId());
			preparedStatement.setString(2, employee.getEmpName());
			preparedStatement.setString(3, employee.getDesignation());
			int row=preparedStatement.executeUpdate();
			if(row>=1) {
				return true;
			}
				
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;

		
	}
	//update Employee
	public boolean updateEmployee(Employee employee) {

		    Connection connection = DBUtil.getConnection();

		    String query = "UPDATE employee2 SET empName=?, designation=? WHERE empId=?";

		    try {
		      PreparedStatement ps = connection.prepareStatement(query);
		      ps.setInt(3, employee.getEmpId());
		      ps.setString(1, employee.getEmpName());
		      ps.setString(2, employee.getDesignation());
		      

		int row = ps.executeUpdate();
		        if (row >= 1) {
		            return true;
		        }

		    } catch (SQLException e) {
		        e.printStackTrace();
		    }

		    return false;
		}
	//delete Employee
	public boolean deleteEmployee(int empId) {

	    Connection connection = DBUtil.getConnection();

	    String query = "DELETE FROM employee2 WHERE empId=?";

	    try {
	        PreparedStatement preparedStatement =
	                connection.prepareStatement(query);

	        preparedStatement.setInt(1, empId);

	        int row = preparedStatement.executeUpdate();

	        if (row >= 1) {
	            return true;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return false;
	
	}
public Employee getEmployee(int empId) {

	    Connection connection = DBUtil.getConnection();

	    String query = "SELECT * FROM employee2 WHERE empId=?";

	    try {
	        PreparedStatement preparedStatement =
	                connection.prepareStatement(query);

	        preparedStatement.setInt(1, empId);

	        ResultSet rs = preparedStatement.executeQuery();

	        if (rs.next()) {

	            Employee employee = new Employee();

	            employee.setEmpId(rs.getInt("empId"));
	            employee.setEmpName(rs.getString("empName"));
	            employee.setDesignation(rs.getString("designation"));

	            return employee;
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return null;
	}
	//fetch all employees
	public ArrayList<Employee> getAllEmployees(){	 
		Connection c=DBUtil.getConnection();
		String query="select * from employee2";
		ArrayList<Employee> a=new ArrayList<Employee>();
		try {
			PreparedStatement ps = c.prepareStatement(query);
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				Employee emp=new Employee();
				emp.setEmpId(rs.getInt(1));
				emp.setEmpName(rs.getString(2));
				emp.setDesignation(rs.getString(3));
				a.add(emp);
			}
		}
			catch(SQLException e) {
		    e.printStackTrace();
			}

		return a;
	}
}

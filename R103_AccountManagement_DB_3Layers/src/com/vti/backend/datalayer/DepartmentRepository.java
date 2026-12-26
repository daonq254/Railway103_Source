package com.vti.backend.datalayer;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.vti.entity.Department;
import com.vti.utils.JdbcUtils;

public class DepartmentRepository implements IDepartmentRepository {
	private JdbcUtils jdbcUtils;

	public DepartmentRepository() throws FileNotFoundException, IOException {
		jdbcUtils = new JdbcUtils();
	}

	// Thực hiện kết nối tới DB để lấy danh sách phòng ban
	@Override
	public List<Department> getListDepartment() throws ClassNotFoundException, SQLException {
		String sql = "SELECT * FROM Department ORDER BY DepartmentID";
		ResultSet resultSet = jdbcUtils.executeQuery(sql);
		List<Department> listDep = new ArrayList<Department>();
		while (resultSet.next()) {
			Department dep = new Department(resultSet.getInt("DepartmentID"), resultSet.getString("DepartmentName"));
			listDep.add(dep);
		}
		jdbcUtils.disConnection();

		return listDep;

	}

	@Override
	public Department getDepartmentByID(int idFind) throws ClassNotFoundException, SQLException {
		String sql = "SELECT * FROM department WHERE DepartmentID = ?";

		PreparedStatement preStatement = jdbcUtils.createPrepareStatement(sql);
		preStatement.setInt(1, idFind);
		ResultSet result = preStatement.executeQuery();
		if (result.next()) {
			Department department = new Department(result.getInt("DepartmentID"), result.getNString("DepartmentName"));
			return department;
		} else {
			jdbcUtils.disConnection();
			return null;
		}
	}

	@Override
	public Boolean createNewDepartment(String newNameDepartment) throws ClassNotFoundException, SQLException {
		String sql = "INSERT INTO Department (DepartmentName) VALUES (?);";
		PreparedStatement preStatement = jdbcUtils.createPrepareStatement(sql);
		preStatement.setNString(1, newNameDepartment);
		int result = preStatement.executeUpdate();
		if (result == 1) {
			jdbcUtils.disConnection();
			return true;
		} else {
			jdbcUtils.disConnection();
			return false;
		}

	}

	@Override
	public Boolean updateDepartmentName(int id_Update, String newName) throws ClassNotFoundException, SQLException {
		Department depID = getDepartmentByID(id_Update);
		if (depID == null) {
			return false;
		} else {
			String sql = "UPDATE Department SET DepartmentName = ? WHERE (DepartmentID = ?);";
			PreparedStatement preStatement = jdbcUtils.createPrepareStatement(sql);
			preStatement.setNString(1, newName);
			preStatement.setInt(2, id_Update);
			int result = preStatement.executeUpdate();
			if (result == 1) {
				jdbcUtils.disConnection();
				return true;
			} else {
				jdbcUtils.disConnection();
				return false;
			}

		}
	}
}

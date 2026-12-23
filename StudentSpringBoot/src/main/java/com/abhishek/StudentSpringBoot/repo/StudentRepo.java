package com.abhishek.StudentSpringBoot.repo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.abhishek.StudentSpringBoot.model.Student;

@Repository
public class StudentRepo {
	
	JdbcTemplate template;
	
	
	public JdbcTemplate getTemplate() {
		return template;
	}
	
	@Autowired
	public void setTemplate(JdbcTemplate template) {
		this.template = template;
	}

	public void save(Student stud) {
		
		String sql = "insert into studentdata(usn,name,email) values (?,?,?)";
		
		int status = template.update(sql,stud.getUsn(),stud.getName(),stud.getEmail());
		
		System.out.println(status);
	}
	
	public List<Student> getAll(){
		String sql = "Select * from studentdata";
		
		RowMapper<Student> mapper = new RowMapper<Student>() {
			
			@Override
			public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
				Student s = new Student();
				
				s.setUsn(rs.getInt("usn"));
				s.setName(rs.getString("name"));
				s.setEmail(rs.getString("email"));
				
				return s;
			}
		};
		
		List<Student> studs = template.query(sql, mapper);
		
		return studs;
	}
}

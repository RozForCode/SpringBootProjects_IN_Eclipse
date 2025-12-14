package ca.sheridancollege.johnavro.database;

import java.math.BigInteger;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.johnavro.beans.User;

@Repository
public class DatabaseAccess {
	@Autowired
	private PasswordEncoder passwordEncoder;


	@Autowired
	private NamedParameterJdbcTemplate jdbc;
	
	public void addUser(String email, String password) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "INSERT INTO sec_user "
		+ "(email, encryptedPassword, enabled) "
		+ "VALUES (:email, :encryptedPassword, 1)";
		namedParameters.addValue("email", email);
		namedParameters.addValue("encryptedPassword",passwordEncoder.encode(password));
		jdbc.update(query, namedParameters);
	}

//	public List<User> getUserList(){
//		String query = "SELECT * FROM User";
//		return jdbc.query(query, new BeanPropertyRowMapper<>(User.class));
//	}
//
//	public void insertUser(User user) {
//		MapSqlParameterSource namedParameter = new MapSqlParameterSource();
//		namedParameter.addValue("email",user.getEmail());
//		namedParameter.addValue("encryptedPassword",user.getEncryptedPassword());
//		namedParameter.addValue("userRole",user.getUserRole());
//		namedParameter.addValue("enabled",user.getEnabled());
//		String query = "Insert into sec_user(email, encryptedPassword, enabled) values(:email,:encrptedPassword,:enabled)";
//		int rowsAffected = jdbc.update(query, namedParameter);
//		System.out.println(rowsAffected);
//	}
	
	public User findUserAccount(String email) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT * FROM sec_user where email = :email";
		namedParameters.addValue("email", email);
		try {
		return jdbc.queryForObject(query, namedParameters, new BeanPropertyRowMapper<User>(User.class));
		} catch (EmptyResultDataAccessException erdae) {
		return null;
		}
	}
	
	public List<String> getRolesById(Long userId) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT sec_role.roleName "
		+ "FROM user_role, sec_role "
		+ "WHERE user_role.roleId = sec_role.roleId "
		+ "AND userId = :userId";
		namedParameters.addValue("userId", userId);
		return jdbc.queryForList(query, namedParameters, String.class);
	}
	public void addRole(Long userId, Long roleId) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "INSERT INTO user_role (userId, roleId) "
		+ "VALUES (:userId, :roleId)";
		namedParameters.addValue("userId", userId);
		namedParameters.addValue("roleId", roleId);
		jdbc.update(query, namedParameters);
	}
	public Long findRoleId(String roleName) {
		String query = "Select roleId from sec_role where roleName = :roleName";
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		namedParameters.addValue("roleName",roleName);
		BigInteger roleId = jdbc.queryForObject(query, namedParameters, BigInteger.class);
		return roleId.longValue();
	}



}

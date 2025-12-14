package ca.sheridancollege.johnavro.database;

import java.math.BigInteger;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.johnavro.beans.Book;
import ca.sheridancollege.johnavro.beans.User;

@Repository
public class DatabaseAccess {
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	protected NamedParameterJdbcTemplate jdbc;
	
	public List<Book> findAll() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT * FROM book";
		return jdbc.query(query, namedParameters, new BeanPropertyRowMapper<Book>(Book.class));
		}

	public Book findById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT * FROM book WHERE id = :id";
		namedParameters.addValue("id", id);
		return jdbc.queryForObject(query, namedParameters,new BeanPropertyRowMapper<Book>(Book.class));
		}

	public Long update(Book book) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
	    String updateQuery = "UPDATE book SET title = :title, author = :author, publicationYear = :publicationYear WHERE id = :id";
        namedParameters.addValue("title", book.getTitle());
        namedParameters.addValue("author", book.getAuthor());
        namedParameters.addValue("publicationYear", book.getPublicationYear());
        namedParameters.addValue("id", book.getId());

        jdbc.update(updateQuery, namedParameters);
        
        return book.getId();
	}
	public Long save(Book book) {
	    MapSqlParameterSource namedParameters = new MapSqlParameterSource();
	    KeyHolder generatedKeyHolder = new GeneratedKeyHolder();
	        String insertQuery = "INSERT INTO book(title, author, publicationYear) VALUES(:title, :author, :publicationYear)";
	        namedParameters.addValue("title", book.getTitle());
	        namedParameters.addValue("author", book.getAuthor());
	        namedParameters.addValue("publicationYear", book.getPublicationYear());

	        jdbc.update(insertQuery, namedParameters, generatedKeyHolder);
//	        return (Long) generatedKeyHolder.getKey();
	        Object key = generatedKeyHolder.getKey();
	        if (key instanceof BigInteger) {
	            return ((BigInteger) key).longValue(); // Convert BigInteger to Long
	        } 
	            return (Long) key;      
	    
	}
	
	public void saveAll(List<Book> bookList) {
		for(Book s: bookList) {
		save(s);
		}
	}
	//collection
	public void deleteAll() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "DELETE FROM book";
		jdbc.update(query, namedParameters);
	}
	// delete individual
	public void deleteById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "Delete FROM book WHERE id = :id";
		namedParameters.addValue("id", id);
		jdbc.update(query, namedParameters);
	}
	
	public Long count() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT count(*) FROM book";
		return jdbc.queryForObject(query, namedParameters, Long.TYPE);
	}

	// for user
	public void addUser(String email, String password) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "INSERT INTO sec_user "
		+ "(email, encryptedPassword, enabled) "
		+ "VALUES (:email, :encryptedPassword, 1)";
		namedParameters.addValue("email", email);
		namedParameters.addValue("encryptedPassword",passwordEncoder.encode(password));
		jdbc.update(query, namedParameters);
	}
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

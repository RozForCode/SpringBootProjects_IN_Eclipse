package ca.sheridancollege.johnavro.database;

import java.math.BigInteger;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.johnavro.beans.CoffeeProduct;


// table name is CoffeeProducts
@Repository
public class DatabaseAccess {

	@Autowired
	protected NamedParameterJdbcTemplate jdbc;
	
	public List<CoffeeProduct> findAll() {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT * FROM CoffeeProducts";
		return jdbc.query(query, namedParameters, new BeanPropertyRowMapper<CoffeeProduct>(CoffeeProduct.class));
		}
	public CoffeeProduct findById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "SELECT * FROM CoffeeProducts WHERE id = :id";
		namedParameters.addValue("id", id);
		return jdbc.queryForObject(query, namedParameters,new BeanPropertyRowMapper<CoffeeProduct>(CoffeeProduct.class));
		}
	public Long addProduct(CoffeeProduct coffeeproduct) {
	    MapSqlParameterSource namedParameters = new MapSqlParameterSource();
	    KeyHolder generatedKeyHolder = new GeneratedKeyHolder();
	        String insertQuery = "INSERT INTO CoffeeProducts(name, description, price) VALUES(:name, :description, :price)";
	        namedParameters.addValue("name", coffeeproduct.getName());
	        namedParameters.addValue("description", coffeeproduct.getDescription());
	        namedParameters.addValue("price", coffeeproduct.getPrice());

	        jdbc.update(insertQuery, namedParameters, generatedKeyHolder);
//	        return (Long) generatedKeyHolder.getKey();
	        Object key = generatedKeyHolder.getKey();
	        if (key instanceof BigInteger) {
	            return ((BigInteger) key).longValue(); // Convert BigInteger to Long
	        } 
	            return (Long) key;      
	    
	}
	// added Long for testing
	public Long deleteProduct(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "Delete FROM CoffeeProducts WHERE id = :id";
		namedParameters.addValue("id", id);
		jdbc.update(query, namedParameters);
		return id;
	}
	
	public Long updateProduct(CoffeeProduct coffeeproduct) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
	    String updateQuery = "UPDATE CoffeeProducts SET name = :name, description = :description, price = :price WHERE id = :id";
	    namedParameters.addValue("name", coffeeproduct.getName());
        namedParameters.addValue("description", coffeeproduct.getDescription());
        namedParameters.addValue("price", coffeeproduct.getPrice());
        namedParameters.addValue("id", coffeeproduct.getId());

        jdbc.update(updateQuery, namedParameters);
        
        return coffeeproduct.getId();
	}
	
	
	
}

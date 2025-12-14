package ca.sheridancollege.johnavro.database;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.johnavro.beans.Restaurant;


@Repository
public class DatabaseAccess {
	@Autowired
	protected NamedParameterJdbcTemplate jdbc;
	
	public void insertReview(Restaurant restaurant) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query="INSERT INTO restaurant VALUES (:id,:name,:review)";
		namedParameters.addValue("name", restaurant.getName());
		namedParameters.addValue("id", restaurant.getId());
		namedParameters.addValue("review", restaurant.getReview());
		int rowsAffected = jdbc.update(query, namedParameters);
		System.out.println(rowsAffected);
	}
	public List<Restaurant> getReviews() {
		String query = "SELECT * FROM Restaurant";
		return jdbc.query(query, new BeanPropertyRowMapper<Restaurant>(Restaurant.class));
	}
	

}

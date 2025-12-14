package ca.sheridancollege.johnavro.database;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.johnavro.beans.ShoppingCart;

@Repository
public class DatabaseAccess {

	@Autowired
	protected NamedParameterJdbcTemplate jdbc;
	
	public List<ShoppingCart> getShoppingCartList(){
		String query = "SELECT * FROM ShoppingCart";
		return jdbc.query(query, new BeanPropertyRowMapper<>(ShoppingCart.class));
	}
	
	
	
	
	public List<ShoppingCart> getShoppingCartById(Long id){
		MapSqlParameterSource namedParameter = new MapSqlParameterSource();
		namedParameter.addValue("id", id);
		String query = "select * from ShoppingCart  WHERE id=:id";
		return jdbc.query(query,namedParameter, new BeanPropertyRowMapper<ShoppingCart>(ShoppingCart.class));
	}
	
	
	
	public void insertShoppingCart(ShoppingCart ShoppingCart) {
		MapSqlParameterSource namedParameter = new MapSqlParameterSource();
		namedParameter.addValue("name",ShoppingCart.getName());
		namedParameter.addValue("description",ShoppingCart.getDescription());
		namedParameter.addValue("price",ShoppingCart.getPrice());
		namedParameter.addValue("url",ShoppingCart.getUrl());
		namedParameter.addValue("store",ShoppingCart.getStore());
		namedParameter.addValue("addDate",ShoppingCart.getAddDate());
		String query = "Insert into ShoppingCart(name, description, price,url,store,addDate) values(:name,:description,:price,:url,:store,:addDate)";
		int rowsAffected = jdbc.update(query, namedParameter);
		System.out.println(rowsAffected);
	}
	public void updateShoppingCart(ShoppingCart ShoppingCart) {
		MapSqlParameterSource namedParameter = new MapSqlParameterSource();
		namedParameter.addValue("id", ShoppingCart.getId());
		namedParameter.addValue("name",ShoppingCart.getName());
		namedParameter.addValue("description",ShoppingCart.getDescription());
		namedParameter.addValue("price",ShoppingCart.getPrice());
		namedParameter.addValue("url",ShoppingCart.getUrl());
		namedParameter.addValue("store",ShoppingCart.getStore());
		namedParameter.addValue("addDate",ShoppingCart.getAddDate());
		String query = "Update ShoppingCart set name=:name, description=:description, price=:price, url=:url, store=:store, "
				+ "addDate=:addDate where id=:id";
		jdbc.update(query, namedParameter);
	}
	public void deleteShoppingCart( Long id) {
		MapSqlParameterSource namedParameter = new MapSqlParameterSource();
		namedParameter.addValue("id", id);
		String query = "DELETE FROM ShoppingCart WHERE ID=:id";
		jdbc.update(query, namedParameter);
	}
	
}

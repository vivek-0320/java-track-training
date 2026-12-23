package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.model.Policy;

@Repository
public class PolicyDBImpl implements PolicyRepo {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public void savePolicy(Policy policy) {
		String sql = "INSERT INTO policy (id, name, type, premium) VALUES (?, ?, ?, ?)";
		int rows = jdbcTemplate.update(sql, policy.id(), policy.customerName(), policy.policyType(),
				policy.premiumAmount());
		if (rows > 0) {
			System.out.println("Policy added successfully");
		} else {
			System.out.println("Failed to add policy");
		}
	}

	@Override
	public Policy findById(int id) {
		String sql = "SELECT * FROM policy WHERE id = ?";
		return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> 
					new Policy(rs.getInt("id"), rs.getString("name"),
						rs.getString("type"), rs.getDouble("premium"))
					, id);
	}

	@Override
	public List<Policy> findAll() {
		String sql = "SELECT * FROM policy";
		return jdbcTemplate.query(sql, (rs, rowNum) -> 
					new Policy(rs.getInt("id"), rs.getString("name"),
						rs.getString("type"), rs.getDouble("premium"))
				);
	}

}

package com.userregistrationsystem.dto;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name = "users")
public class User
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)  
	@Column(name = "user_id")
	private Long id;
	
	@Column(name ="name", nullable = false)
	private String name;
	
	@Column(name = "email", nullable = false, unique=true)
	private String email;
	
	@Column(name = "address", nullable = false)
	private String address;

	public User(String name, String address, String email)
	{
		this.name=name;
		this.address=address;
		this.email=email;
	}	
	

}

package com.codeoncewidakash.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "emp_tab_09")
@AllArgsConstructor
@NoArgsConstructor
@RequiredArgsConstructor
@Setter
@Getter
@ToString
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@Builder
public class Employee {
	@Id
	@GeneratedValue(generator = "gen1", strategy = GenerationType.SEQUENCE)
	@SequenceGenerator(name = "gen1", sequenceName = "emp_seq_09", initialValue = 100, allocationSize = 1)
	private Long id;

	@Column(name = "first_name", length = 20)
	@NonNull
	private String firstName;
	
	@Column(name = "last_name", length = 20)
	@NonNull
	private String lastName;
	
	@Column(name = "email", length = 254)
	@NonNull
	@EqualsAndHashCode.Include
	private String email;
	
	@Column(name = "mobile_num")
	@NonNull
	@EqualsAndHashCode.Include
	private Long mobile;
	
	@Column(name = "department", length = 20)
	@NonNull
	private String dept;
}

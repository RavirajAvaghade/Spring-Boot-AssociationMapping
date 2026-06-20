package com.nt.entity;

import java.io.Serializable;
import java.util.Set;

import com.nt.Phonenumber.PhoneNumber;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="JPA_OTM_PERSON")
@Getter
@Setter
//@NoArgsConstructor
@RequiredArgsConstructor
public class Person implements Serializable
{
	@Id
	@GeneratedValue
	@Column(length=30)
	@NonNull
    private Integer pid;
	@Column(length=30)
	@NonNull
    private String pname;
	@Column(length=30)
	@NonNull
    private String paddrs;
	public void person()
	{
		System.out.println("Person.person()");
		
	}
	public String toString() 
	{
		return "Person [pid=" + pid + ", pname=" + pname + ", paddrs=" + paddrs + "]";
	}
	
	@OneToMany(targetEntity=PhoneNumber.class,cascade=CascadeType.ALL,fetch=FetchType.LAZY,mappedBy ="PersonInfo")
	
	private Set<PhoneNumber> ContactDetails;
    
}

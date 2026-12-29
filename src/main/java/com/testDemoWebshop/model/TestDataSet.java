package com.testDemoWebshop.model;

import java.util.LinkedHashMap;
import java.util.Map;

import com.testDemoWebshop.model.Enumerations.PriceFilter;
import com.testDemoWebshop.model.Enumerations.ProductAttribute;
import com.testDemoWebshop.model.Enumerations.SortOption;

public class TestDataSet {
	
	private String BaseUrl;
	private String Gender;
	private String First_Name;
	private String Last_Name;
	private String Email;
	private String PhoneNumber;
	private String Address;
	private String Password;
	
	// Catalogue selections made during the test
	private SortOption SortBy;
	private PriceFilter PriceFilter;
	private int PageSize;
	
	// Product name -> its attributes, kept in the order shown on the page
	private Map<String, Map<ProductAttribute, String>> Products = new LinkedHashMap<>();
	
	public String getBaseUrl() {
		return BaseUrl;
	}
	public void setBaseUrl(String baseUrl) {
		this.BaseUrl = baseUrl;
	}
	public String getGender() {
		return Gender;
	}
	public void setGender(String gender) {
		this.Gender = gender;
	}
	public String getFirst_Name() {
		return First_Name;
	}
	public void setFirst_Name(String first_Name) {
		this.First_Name = first_Name;
	}
	public String getLast_Name() {
		return Last_Name;
	}
	public void setLast_Name(String last_Name) {
		this.Last_Name = last_Name;
	}
	public String getEmail() {
		return Email;
	}
	public void setEmail(String email) {
		this.Email = email;
	}
	public String getPhoneNumber() {
		return PhoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.PhoneNumber = phoneNumber;
	}
	public String getAddress() {
		return Address;
	}
	public void setAddress(String address) {
		this.Address = address;
	}
	public String getPassword() {
		return Password;
	}
	public void setPassword(String password) {
		this.Password = password;
	}
	public SortOption getSortBy() {
		return SortBy;
	}
	public void setSortBy(SortOption sortBy) {
		this.SortBy = sortBy;
	}
	public PriceFilter getPriceFilter() {
		return PriceFilter;
	}
	public void setPriceFilter(PriceFilter priceFilter) {
		this.PriceFilter = priceFilter;
	}
	public int getPageSize() {
		return PageSize;
	}
	public void setPageSize(int pageSize) {
		this.PageSize = pageSize;
	}
	public Map<String, Map<ProductAttribute, String>> getProducts() {
		return Products;
	}
	public void setProducts(Map<String, Map<ProductAttribute, String>> products) {
		this.Products = products;
	}
	public String getProductAttribute(String productName, ProductAttribute attribute) {
		Map<ProductAttribute, String> attributes = Products.get(productName);
		if (attributes == null) {
			throw new IllegalArgumentException("Product not saved in test data: " + productName);
		}
		return attributes.get(attribute);
	}

}

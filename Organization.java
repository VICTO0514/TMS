package model;

public class Organization {
    private Integer id;
    private String name;
    private String email;
    private String description;

    public Organization() {}

    public Organization(String name, String email,String description) {
        this.name = name;
        this.email = email;
        this.description = description;
    }

    public int getId() {
    	return id; 
    }
    public void setId(Integer id) { 
    	this.id = id; 
    }

    public String getName() { 
    	return name; 
    }
    public void setName(String name) { 
    	this.name = name; 
    }
    
    public String getEmail() {
    	return email;
    }
    public void setEmail(String email) {
    	this.email = email;
    }

    public String getDescription() { 
    	return description; 
    }
    public void setDescription(String description) { 
    	this.description = description; 
    }

}

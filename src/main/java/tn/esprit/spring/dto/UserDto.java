package tn.esprit.spring.dto;

import java.util.Date;
import tn.esprit.spring.entities.Role;

public class UserDto {
    private Long id;
    private String firstName;
    private String lastName;
    private Date dateNaissance;
    private Role role;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public Date getDateNaissance() { return dateNaissance; }
    public void setDateNaissance(Date dateNaissance) { this.dateNaissance = dateNaissance; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
}

package com.school.school_management.entity;

import jakarta.persistence.*;
import java.util.Set;


@Entity
@Table(name = "users")
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique=true, nullable=false) private String username;
    @Column(nullable=false) private String password;
    @ElementCollection(fetch = FetchType.EAGER)
    @Enumerated(EnumType.STRING)
    private Set<Role> roles;
    // getters & setters
    // (generate with IDE or use Lombok @Data)
    public Long getId(){return id;} public void setId(Long id){this.id=id;}
    public String getUsername(){return username;} public void setUsername(String u){this.username=u;}
    public String getPassword(){return password;} public void setPassword(String p){this.password=p;}
    public Set<Role> getRoles(){return roles;} public void setRoles(Set<Role> r){this.roles=r;}
}







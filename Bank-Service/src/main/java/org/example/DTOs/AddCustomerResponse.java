package org.example.DTOs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "addCustomerResponse", namespace = "http://example.org/bankservice")
@XmlAccessorType(XmlAccessType.FIELD)
public class AddCustomerResponse {

    @XmlElement(name = "id", namespace = "http://example.org/bankservice")
    private Long id;

    @XmlElement(name = "name", namespace = "http://example.org/bankservice")
    private String name;

    @XmlElement(name = "email", namespace = "http://example.org/bankservice")
    private String email;

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

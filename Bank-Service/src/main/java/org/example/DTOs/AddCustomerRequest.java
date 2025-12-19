package org.example.DTOs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "addCustomerRequest", namespace = "http://example.org/bankservice")
@XmlAccessorType(XmlAccessType.FIELD)
public class AddCustomerRequest {

    @XmlElement
    private String name;

    @XmlElement
    private String email;

    public String getName() { return name; }
    public String getEmail() { return email; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
}

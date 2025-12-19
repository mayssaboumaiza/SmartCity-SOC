package org.example.DTOs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "addAccountResponse", namespace = "http://example.org/bankservice")
@XmlAccessorType(XmlAccessType.FIELD)
public class AddAccountResponse {

    @XmlElement(required = true)
    private Long id;

    @XmlElement(required = true)
    private String type;

    @XmlElement(required = true)
    private double balance;

    @XmlElement(required = true)
    private Long customerId;

    public AddAccountResponse() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
}

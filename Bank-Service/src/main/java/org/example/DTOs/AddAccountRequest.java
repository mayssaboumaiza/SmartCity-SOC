package org.example.DTOs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "addAccountRequest", namespace = "http://example.org/bankservice")
@XmlAccessorType(XmlAccessType.FIELD)
public class AddAccountRequest {

    @XmlElement(required = true)
    private String type;

    @XmlElement(required = true)
    private double balance;

    @XmlElement(required = true)
    private Long customerId;

    public AddAccountRequest() {}

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }
}

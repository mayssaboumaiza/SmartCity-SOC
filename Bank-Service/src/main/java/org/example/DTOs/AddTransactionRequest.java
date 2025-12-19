package org.example.DTOs;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "addTransactionRequest", namespace = "http://example.org/bankservice")
@XmlAccessorType(XmlAccessType.FIELD)
public class AddTransactionRequest {

    @XmlElement(required = true)
    private String type;

    @XmlElement(required = true)
    private double amount;

    @XmlElement(required = true)
    private Long accountId;

    public AddTransactionRequest() {}

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }
}

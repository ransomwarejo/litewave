package com.sogel.litewave.domain.account.vo;

import java.math.BigDecimal;
import java.util.Objects;

import com.sogel.litewave.domain.account.exception.AccountException;

public record Money(BigDecimal amount,Currency currency) {
    public Money{
        Objects.requireNonNull(amount);
        Objects.requireNonNull(currency);
        if(amount.compareTo(BigDecimal.ZERO) < 0){
            throw new AccountException("Le solde du compte ne peut etre negatif");
        }
    }

    public Money add(Money other){
        if (currency != other.currency) {
            throw new AccountException("");
            
        }
        return new Money(this.amount.add(other.amount),currency);
    }

    public Money substract(Money other){
          if (currency != other.currency) {
            throw new AccountException("");
            
        }
        return new Money(this.amount.subtract(other.amount),currency);
    }

}

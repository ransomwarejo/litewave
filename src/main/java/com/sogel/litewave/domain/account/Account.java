package com.sogel.litewave.domain.account;

import java.time.LocalDateTime;
import java.util.Objects;

import com.sogel.litewave.domain.account.exception.AccountException;
import com.sogel.litewave.domain.account.vo.AccountId;
import com.sogel.litewave.domain.account.vo.AccountStatus;
import com.sogel.litewave.domain.account.vo.AccountType;
import com.sogel.litewave.domain.account.vo.Currency;
import com.sogel.litewave.domain.account.vo.Money;
import com.sogel.litewave.domain.client.vo.ClientId;

public class Account {
    private AccountId id;
    private ClientId ownerId;
    private Money balance;
    private AccountStatus status;
    private AccountType type;
    private Currency currency;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

    
    // --- Private Constructor ---
    private Account(AccountId id,
        ClientId ownerId
        ,Money balance,AccountStatus status,
         AccountType type,
        Currency currency,
        LocalDateTime createAt,LocalDateTime updateAt
    ){
        this.id = Objects.requireNonNull(id);
        this.ownerId = Objects.requireNonNull(ownerId);
        this.balance = Objects.requireNonNull(balance);
        this.status = Objects.requireNonNull(status);
        this.type = Objects.requireNonNull(type);
        this.currency = Objects.requireNonNull(currency);
        this.createAt = Objects.requireNonNull(createAt);
        this.updateAt = Objects.requireNonNull(updateAt);

    }

     // ---------- Factory : Creation ----------
     public static Account create(
     
        Currency currency,
        AccountType type
     ){
        LocalDateTime now = LocalDateTime.now();
        return new Account(
            AccountId.generate(),
            ClientId.generate(),
            Money.zero(currency),
            AccountStatus.INACTIVE, 
            type,
            currency,
            now,
            now
        );
     }

     // ---------- Factory : Reconstitution ----------
     public static Account reconstruct(
        AccountId id,
        ClientId ownerId,
        Money balance,
        AccountStatus status,
        AccountType type,
        Currency currency,
        LocalDateTime createAt,
        LocalDateTime updateAt

     ){
        return new Account(
            id, 
            ownerId,
            balance,
            status, 
            type,
            currency,
            createAt, 
            updateAt
            );
     }

    // ------ Domain Methods -------

public boolean canDebit(Money amount){

    Objects.requireNonNull(amount);

    if(!currency.equals(amount.currency())){
        return false;
    }

    return balance.amount().compareTo(amount.amount()) >= 0;
}
    public void debit(Money amount){
       Objects.requireNonNull(amount);

       if(status != AccountStatus.ACTIVE){
         throw new AccountException("");
       }
       if (!currency.equals(amount.currency())) {
        throw new AccountException("null");
        
       }
       if (this.balance.isLessthan(amount) ) {
        throw new AccountException("null");
       }
     

        this.balance = this.balance.subtract(amount);
          this.updateAt = LocalDateTime.now();

    }

    public void credit(Money amount){
       Objects.requireNonNull(amount);
       
       if(status != AccountStatus.ACTIVE){
         throw new AccountException("");
       }
       if (!currency.equals(amount.currency())) {
        throw new AccountException("null");
        
       }
       
        this.balance = this.balance.add(amount);
        this.updateAt = LocalDateTime.now();
    }

    // --- Getters ---
    public AccountId getAccountId(){
        return id;
    }
    public ClientId getClientId(){
        return ownerId;
    }
    public Money getBalance(){
        return balance;
    }

    public AccountStatus getAccountStatus(){
        return status;
    }
    public AccountType getType(){
        return type;
    }
    public Currency getCurrency(){
        return currency;
    }

    public LocalDateTime getCreateAt(){
        return createAt;
    }
    public LocalDateTime getUpdateAt(){
        return updateAt;
    }



}

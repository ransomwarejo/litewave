package com.sogel.litewave.domain.account.vo;

import java.util.Objects;

import com.sogel.litewave.domain.account.exception.AccountException;

public record Currency(String value) {

    public Currency{
      Objects.requireNonNull(value);
      if(value.isBlank()){
         throw new AccountException("");
      }
      if(value.length() != 3) {
        throw new AccountException("");
      }
      value = value.toUpperCase();
    }

}

package com.example.springhibernate.service;

import com.example.springhibernate.entity.Account;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class BankingService {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public void transferMoney(int fromId, int toId, double amount) {
        Account from = em.find(Account.class, fromId);
        Account to = em.find(Account.class, toId);

        if(from.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);
        em.merge(from);
        em.merge(to);
    }
}

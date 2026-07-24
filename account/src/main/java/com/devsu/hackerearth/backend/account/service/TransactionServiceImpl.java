package com.devsu.hackerearth.backend.account.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.exception.BadRequestException;
import com.devsu.hackerearth.backend.account.exception.InsufficientFundsException;
import com.devsu.hackerearth.backend.account.exception.ResourceNotFoundException;
import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.BankStatementDto;
import com.devsu.hackerearth.backend.account.model.dto.TransactionDto;
import com.devsu.hackerearth.backend.account.model.Transaction;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;
import com.devsu.hackerearth.backend.account.repository.TransactionRepository;

@Service
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public List<TransactionDto> getAll() {
        return transactionRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public TransactionDto getById(Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));
        return toDto(transaction);
    }

    @Override
    public TransactionDto create(TransactionDto transactionDto) {
        if (transactionDto == null || transactionDto.getAccountId() == null) {
            throw new BadRequestException("Account id is required for transaction");
        }

        Account account = accountRepository.findById(transactionDto.getAccountId())
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

        double currentBalance = transactionRepository.findTopByAccountIdOrderByDateDesc(account.getId())
                .map(Transaction::getBalance)
                .orElse(account.getCurrentBalance() != 0 ? account.getCurrentBalance() : account.getInitialAmount());

        double newBalance = currentBalance + transactionDto.getAmount();
        if (newBalance < 0) {
            throw new InsufficientFundsException("Saldo no disponible");
        }

        Transaction transaction = new Transaction();
        transaction.setId(null);
        transaction.setDate(transactionDto.getDate() != null ? transactionDto.getDate() : new Date());
        transaction.setType(transactionDto.getType());
        transaction.setAmount(transactionDto.getAmount());
        transaction.setBalance(newBalance);
        transaction.setAccountId(account.getId());

        Transaction saved = transactionRepository.save(transaction);
        account.setCurrentBalance(newBalance);
        accountRepository.save(account);

        return toDto(saved);
    }

    @Override
    public List<BankStatementDto> getAllByAccountClientIdAndDateBetween(Long clientId, Date dateTransactionStart,
                                                                        Date dateTransactionEnd) {
        if (clientId == null) {
            throw new BadRequestException("clientId is required");
        }
        if (dateTransactionStart.after(dateTransactionEnd)) {
            throw new BadRequestException("Invalid date range");
        }

        List<Account> accounts = accountRepository.findByClientId(clientId);
        List<BankStatementDto> result = new ArrayList<>();

        for (Account account : accounts) {
            List<Transaction> transactions = transactionRepository
                    .findByAccountIdAndDateBetweenOrderByDateAsc(account.getId(), dateTransactionStart,
                            dateTransactionEnd);
            for (Transaction transaction : transactions) {
                result.add(new BankStatementDto(
                        clientId,
                        account.getNumber(),
                        account.getType(),
                        account.getInitialAmount(),
                        account.isActive(),
                        transaction.getDate(),
                        transaction.getType(),
                        transaction.getAmount(),
                        transaction.getBalance()));
            }
        }

        return result;
    }

    @Override
    public TransactionDto getLastByAccountId(Long accountId) {
        Transaction last = transactionRepository.findTopByAccountIdOrderByDateDesc(accountId)
                .orElseThrow(() -> new ResourceNotFoundException("No transactions found for account"));
        return toDto(last);
    }

    private TransactionDto toDto(Transaction transaction) {
        if (transaction == null) {
            return null;
        }
        return new TransactionDto(
                transaction.getId(),
                transaction.getDate(),
                transaction.getType(),
                transaction.getAmount(),
                transaction.getBalance(),
                transaction.getAccountId());
    }
}

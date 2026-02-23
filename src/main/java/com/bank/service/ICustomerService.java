package com.bank.service;

import com.bank.entity.Customer;

public interface ICustomerService {
    Customer addCustomer(Customer customer);
    Customer updateCustomer(Customer customer);
    Customer searchCustomer(long id);
}


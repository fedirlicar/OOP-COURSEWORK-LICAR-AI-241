package ua.opnu.service;

import ua.opnu.dto.CustomerCreateRequest;
import ua.opnu.dto.CustomerUpdateRequest;
import ua.opnu.dto.CustomerResponse;
import ua.opnu.entity.Customer;
import ua.opnu.entity.Rental;
import ua.opnu.exception.ConflictOperationException;
import ua.opnu.exception.DuplicateResourceException;
import ua.opnu.exception.ResourceNotFoundException;
import ua.opnu.repository.CustomerRepository;
import ua.opnu.repository.RentalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    @Autowired private CustomerRepository customerRepository;
    @Autowired private RentalRepository rentalRepository;

    public CustomerResponse createCustomer(CustomerCreateRequest request) {

        if (customerRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Клієнт з email " + request.email() + " вже існує");
        }
        Customer customer = new Customer(request.firstName(), request.lastName(), request.email(), request.phone());
        return mapToResponse(customerRepository.save(customer));
    }

    public List<CustomerResponse> getAllCustomers() {
        return customerRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
    }

    public CustomerResponse getCustomerById(Long id) {
        return customerRepository.findById(id).map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Клієнта з ID " + id + " не знайдено"));
    }

    public CustomerResponse updateCustomer(Long id, CustomerUpdateRequest request) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Клієнта з ID " + id + " не знайдено"));

        if (!customer.getEmail().equals(request.email()) && customerRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Email " + request.email() + " вже зайнятий");
        }

        customer.setFirstName(request.firstName());
        customer.setLastName(request.lastName());
        customer.setEmail(request.email());
        customer.setPhone(request.phone());
        return mapToResponse(customerRepository.save(customer));
    }

    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Клієнта з ID " + id + " не знайдено");
        }

        if (rentalRepository.existsByCustomerIdAndStatus(id, Rental.RentalStatus.ACTIVE)) {
            throw new ConflictOperationException("Не можна видалити клієнта з активною орендою");
        }
        customerRepository.deleteById(id);
    }

    public CustomerResponse mapToResponse(Customer customer) {
        return new CustomerResponse(customer.getId(), customer.getFirstName(), customer.getLastName(), customer.getEmail(), customer.getPhone());
    }
}
package ua.opnu.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import ua.opnu.dto.CustomerCreateRequest;
import ua.opnu.dto.CustomerUpdateRequest;
import ua.opnu.dto.CustomerResponse;
import ua.opnu.dto.RentalResponse;
import ua.opnu.exception.ApiErrorResponse;
import ua.opnu.service.CustomerService;
import ua.opnu.service.RentalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
@Tag(name = "1. Управління клієнтами", description = "Ендпоінти для створення, пошуку, оновлення та видалення клієнтів")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private RentalService rentalService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Створити нового клієнта", description = "Додає нового клієнта. Email та номер телефону повинні бути унікальними та валідними.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Клієнта успішно створено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Клієнт з таким email вже існує", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public CustomerResponse createCustomer(@Valid @RequestBody CustomerCreateRequest request) {
        return customerService.createCustomer(request);
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх клієнтів", description = "Повертає масив усіх клієнтів, які є в базі даних.")
    @ApiResponse(responseCode = "200", description = "Список клієнтів успішно отримано")
    public List<CustomerResponse> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Знайти клієнта за ID", description = "Повертає повну інформацію про клієнта за його унікальним ідентифікатором.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Клієнта знайдено"),
            @ApiResponse(responseCode = "404", description = "Клієнта з таким ID не існує", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public CustomerResponse getCustomerById(@PathVariable("id") Long id) {
        return customerService.getCustomerById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані клієнта", description = "Оновлює існуючого клієнта. Всі поля є обов'язковими.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Дані клієнта успішно оновлено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Клієнта з таким ID не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public CustomerResponse updateCustomer(@PathVariable("id") Long id, @Valid @RequestBody CustomerUpdateRequest request) {
        return customerService.updateCustomer(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Видалити клієнта", description = "Видаляет клієнта з бази даних за його ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Клієнта успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Клієнта з таким ID не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public void deleteCustomer(@PathVariable("id") Long id) {
        customerService.deleteCustomer(id);
    }

    @GetMapping("/{id}/rentals")
    @Operation(summary = "Отримати історію оренд клієнта", description = "Повертає список усіх оренд для конкретного клієнта.")
    @ApiResponse(responseCode = "200", description = "Список оренд успішно отримано")
    public List<RentalResponse> getCustomerRentals(@PathVariable("id") Long id) {
        return rentalService.getRentalsByCustomer(id);
    }
}
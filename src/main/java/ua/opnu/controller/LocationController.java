package ua.opnu.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import ua.opnu.dto.LocationCreateRequest;
import ua.opnu.dto.LocationUpdateRequest;
import ua.opnu.dto.LocationResponse;
import ua.opnu.exception.ApiErrorResponse;
import ua.opnu.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locations")
@Tag(name = "2. Управління локаціями", description = "Ендпоінти для додавання, редагування та отримання пунктів видачі/оренди інвентарю")
public class LocationController {

    @Autowired
    private LocationService locationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Створити нову локацію", description = "Додає новий пункт оренди (наприклад, новий магазин або склад).")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Локацію успішно створено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public LocationResponse createLocation(@Valid @RequestBody LocationCreateRequest request) {
        return locationService.createLocation(request);
    }

    @GetMapping
    @Operation(summary = "Отримати список усіх локацій", description = "Повертає масив усіх існуючих пунктів оренди.")
    @ApiResponse(responseCode = "200", description = "Список локацій успішно отримано")
    public List<LocationResponse> getAllLocations() {
        return locationService.getAllLocations();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Знайти локацію за ID", description = "Отримати дані конкретної локації за її унікальним ідентифікатором.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Локацію знайдено"),
            @ApiResponse(responseCode = "404", description = "Локацію з таким ID не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public LocationResponse getLocationById(@PathVariable("id") Long id) {
        return locationService.getLocationById(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Оновити дані локації", description = "Оновлює адресу чи інші дані існуючого пункту оренди.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Локацію успішно оновлено"),
            @ApiResponse(responseCode = "400", description = "Помилка валідації вхідних даних", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Локацію з таким ID не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public LocationResponse updateLocation(@PathVariable("id") Long id, @Valid @RequestBody LocationUpdateRequest request) {
        return locationService.updateLocation(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Видалити локацію", description = "Видаляє пункт оренди з бази даних.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Локацію успішно видалено"),
            @ApiResponse(responseCode = "404", description = "Локацію з таким ID не знайдено", content = @Content(schema = @Schema(implementation = ApiErrorResponse.class)))
    })
    public void deleteLocation(@PathVariable("id") Long id) {
        locationService.deleteLocation(id);
    }
}
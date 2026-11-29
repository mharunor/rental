package com.musical.equipment.rental.controller;

import org.springframework.web.bind.annotation.*;

import com.musical.equipment.rental.dto.BookingRequest;
import com.musical.equipment.rental.dto.BookingResponse;
import com.musical.equipment.rental.dto.EquipmentRequest;
import com.musical.equipment.rental.dto.EquipmentResponse;
import com.musical.equipment.rental.entity.Booking;
import com.musical.equipment.rental.entity.Equipment;
import com.musical.equipment.rental.service.RentalService;

import org.springframework.http.HttpStatus;
import jakarta.validation.Valid;
import java.util.List;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api")
@Tag(name = "Rentals", description = "Manage rental equipment and bookings")
public class RentalController {

	private final RentalService service;

	public RentalController(RentalService service) {
		this.service = service;
	}

	@GetMapping("/equipment")
	@Operation(summary = "List equipment")
	public List<EquipmentResponse> equipment() {
		return service.equipments();
	}

	@GetMapping("/equipment/{id}")
	@Operation(summary = "Get equipment by ID")
	public EquipmentResponse equipment(@PathVariable Long id) {

		return service.equipment(id);
	}

	@PostMapping("/equipment")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Create equipment")
	public EquipmentResponse create(@Valid @RequestBody EquipmentRequest request) {

		return service.saveEquipment(null, request);
	}

	@PutMapping("/equipment/{id}")
	@Operation(summary = "Update equipment")
	public EquipmentResponse update(@PathVariable Long id, @Valid @RequestBody EquipmentRequest request) {

		return service.saveEquipment(id, request);
	}

	@DeleteMapping("/equipment/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Operation(summary = "Delete equipment")
	public void delete(@PathVariable Long id) {
		service.deleteEquipment(id);
	}

	@GetMapping("/bookings")
	@Operation(summary = "List bookings")
	public List<BookingResponse> bookings() {
		return service.bookings();
	}

	@GetMapping("/bookings/{id}")
	@Operation(summary = "Get booking by ID")
	public BookingResponse booking(@PathVariable Long id) {
		return service.booking(id);
	}

	@PostMapping("/bookings")
	@ResponseStatus(HttpStatus.CREATED)
	@Operation(summary = "Create a booking")
	public BookingResponse createBooking(@Valid @RequestBody BookingRequest request) {

		return service.saveBooking(null, request);
	}

	@PutMapping("/bookings/{id}")
	@Operation(summary = "Update a booking")
	public BookingResponse updateBooking(@PathVariable Long id, @Valid @RequestBody BookingRequest request) {

		return service.saveBooking(id, request);
	}

	@DeleteMapping("/bookings/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Operation(summary = "Delete a booking")
	public void deleteBooking(@PathVariable Long id) {
		service.deleteBooking(id);
	}

}
package org.springframework.samples.petclinic.feedback;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/feedback")
public class FeedbackController {

	private final FeedbackRepository repository;

	public FeedbackController(FeedbackRepository repository) {
		this.repository = repository;
	}

	// CREATE
	@PostMapping
	public ResponseEntity<Feedback> create(@RequestBody Feedback feedback) {
		return ResponseEntity.ok(repository.save(feedback));
	}

	// READ ALL
	@GetMapping
	public ResponseEntity<List<Feedback>> getAll() {
		return ResponseEntity.ok(repository.findAll());
	}

	// READ ONE
	@GetMapping("/{id}")
	public ResponseEntity<Feedback> getById(@PathVariable Integer id) {
		Feedback feedback = repository.findById(id);

		if (feedback == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(feedback);
	}

	// UPDATE
	@PutMapping("/{id}")
	public ResponseEntity<Feedback> update(@PathVariable Integer id, @RequestBody Feedback feedback) {

		Feedback existing = repository.findById(id);

		if (existing == null) {
			return ResponseEntity.notFound().build();
		}

		feedback.setId(id);
		return ResponseEntity.ok(repository.save(feedback));
	}

	// DELETE
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		Feedback existing = repository.findById(id);

		if (existing == null) {
			return ResponseEntity.notFound().build();
		}

		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

}

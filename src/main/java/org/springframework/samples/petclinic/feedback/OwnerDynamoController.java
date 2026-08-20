package org.springframework.samples.petclinic.feedback;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/owners")
public class OwnerDynamoController {

	private final OwnerDynamoRepository repository;

	public OwnerDynamoController(OwnerDynamoRepository repository) {
		this.repository = repository;
	}

	@PostMapping
	public ResponseEntity<OwnerDynamo> create(@RequestBody OwnerDynamo owner) {
		return ResponseEntity.ok(repository.save(owner));
	}

	@GetMapping
	public ResponseEntity<List<OwnerDynamo>> getAll() {
		return ResponseEntity.ok(repository.findAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<OwnerDynamo> getById(@PathVariable Integer id) {
		OwnerDynamo owner = repository.findById(id);

		if (owner == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(owner);
	}

	@PutMapping("/{id}")
	public ResponseEntity<OwnerDynamo> update(@PathVariable Integer id, @RequestBody OwnerDynamo owner) {

		OwnerDynamo existing = repository.findById(id);

		if (existing == null) {
			return ResponseEntity.notFound().build();
		}

		owner.setId(id);
		return ResponseEntity.ok(repository.save(owner));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Integer id) {
		OwnerDynamo existing = repository.findById(id);

		if (existing == null) {
			return ResponseEntity.notFound().build();
		}

		repository.deleteById(id);
		return ResponseEntity.noContent().build();
	}

}

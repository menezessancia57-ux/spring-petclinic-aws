package org.springframework.samples.petclinic.feedback;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/feedback")
public class FeedbackWebController {

	private final FeedbackRepository repository;

	public FeedbackWebController(FeedbackRepository repository) {
		this.repository = repository;
	}

	@GetMapping
	public String list(Model model) {
		model.addAttribute("feedbackList", repository.findAll());
		return "feedback/feedbackList";
	}

	@PostMapping
	public String create(@RequestParam Integer id, @RequestParam String petName, @RequestParam Integer rating,
			@RequestParam(defaultValue = "false") Boolean isFollowUpNeeded,
			@RequestParam(required = false) String symptoms, @RequestParam(required = false) String vetNotes,
			@RequestParam(required = false) String visitDate) {

		Feedback feedback = new Feedback();
		feedback.setId(id);
		feedback.setPetName(petName);
		feedback.setRating(rating);
		feedback.setIsFollowUpNeeded(isFollowUpNeeded);
		feedback.setVisitDate(visitDate);

		List<String> symptomList = new ArrayList<>();
		if (symptoms != null && !symptoms.isBlank()) {
			for (String symptom : symptoms.split(",")) {
				if (!symptom.trim().isEmpty()) {
					symptomList.add(symptom.trim());
				}
			}
		}
		feedback.setSymptoms(symptomList);

		Map<String, String> notes = new HashMap<>();
		if (vetNotes != null && !vetNotes.isBlank()) {
			notes.put("diagnosis", vetNotes);
		}
		feedback.setVetNotes(notes);

		repository.save(feedback);

		return "redirect:/feedback";
	}

	@PostMapping("/update/{id}")
	public String update(@PathVariable Integer id, @RequestParam String petName, @RequestParam Integer rating,
			@RequestParam(defaultValue = "false") Boolean isFollowUpNeeded,
			@RequestParam(required = false) String symptoms, @RequestParam(required = false) String vetNotes,
			@RequestParam(required = false) String visitDate) {

		Feedback feedback = repository.findById(id);

		if (feedback == null) {
			return "redirect:/feedback";
		}

		feedback.setPetName(petName);
		feedback.setRating(rating);
		feedback.setIsFollowUpNeeded(isFollowUpNeeded);
		feedback.setVisitDate(visitDate);

		List<String> symptomList = new ArrayList<>();
		if (symptoms != null && !symptoms.isBlank()) {
			for (String symptom : symptoms.split(",")) {
				if (!symptom.trim().isEmpty()) {
					symptomList.add(symptom.trim());
				}
			}
		}
		feedback.setSymptoms(symptomList);

		Map<String, String> notes = new HashMap<>();
		if (vetNotes != null && !vetNotes.isBlank()) {
			notes.put("diagnosis", vetNotes);
		}
		feedback.setVetNotes(notes);

		repository.save(feedback);

		return "redirect:/feedback";
	}

	@GetMapping("/edit/{id}")
	public String edit(@PathVariable Integer id, Model model) {
		Feedback feedback = repository.findById(id);

		if (feedback == null) {
			return "redirect:/feedback";
		}

		model.addAttribute("feedback", feedback);
		return "feedback/editFeedback";
	}

	@PostMapping("/delete/{id}")
	public String delete(@PathVariable Integer id) {
		repository.deleteById(id);
		return "redirect:/feedback";
	}

}

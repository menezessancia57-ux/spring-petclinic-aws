package org.springframework.samples.petclinic.feedback;

import java.util.List;
import java.util.Map;

import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;

@DynamoDbBean
public class Feedback {

	private Integer id;

	private String petName;

	private Integer rating;

	private Boolean isFollowUpNeeded;

	private List<String> symptoms;

	private Map<String, String> vetNotes;

	private String visitDate;

	@DynamoDbPartitionKey
	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getPetName() {
		return petName;
	}

	public void setPetName(String petName) {
		this.petName = petName;
	}

	public Integer getRating() {
		return rating;
	}

	public void setRating(Integer rating) {
		this.rating = rating;
	}

	public Boolean getIsFollowUpNeeded() {
		return isFollowUpNeeded;
	}

	public void setIsFollowUpNeeded(Boolean isFollowUpNeeded) {
		this.isFollowUpNeeded = isFollowUpNeeded;
	}

	public List<String> getSymptoms() {
		return symptoms;
	}

	public void setSymptoms(List<String> symptoms) {
		this.symptoms = symptoms;
	}

	public Map<String, String> getVetNotes() {
		return vetNotes;
	}

	public void setVetNotes(Map<String, String> vetNotes) {
		this.vetNotes = vetNotes;
	}

	public String getVisitDate() {
		return visitDate;
	}

	public void setVisitDate(String visitDate) {
		this.visitDate = visitDate;
	}

}

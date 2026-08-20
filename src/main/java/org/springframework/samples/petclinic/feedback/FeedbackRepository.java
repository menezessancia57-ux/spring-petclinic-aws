package org.springframework.samples.petclinic.feedback;

import java.util.List;

import org.springframework.stereotype.Repository;

import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

@Repository
public class FeedbackRepository {

	private final DynamoDbTable<Feedback> table;

	public FeedbackRepository(DynamoDbEnhancedClient client) {
		this.table = client.table("petclinic-feedback", TableSchema.fromBean(Feedback.class));
	}

	public Feedback save(Feedback feedback) {
		table.putItem(feedback);
		return feedback;
	}

	public Feedback findById(Integer id) {
		return table.getItem(r -> r.key(k -> k.partitionValue(id)));
	}

	public List<Feedback> findAll() {
		return table.scan().items().stream().toList();
	}

	public void deleteById(Integer id) {
		table.deleteItem(r -> r.key(k -> k.partitionValue(id)));
	}

}

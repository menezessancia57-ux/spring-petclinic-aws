package org.springframework.samples.petclinic.feedback;

import java.util.List;

import org.springframework.stereotype.Repository;

import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;

@Repository
public class OwnerDynamoRepository {

	private final DynamoDbTable<OwnerDynamo> table;

	public OwnerDynamoRepository(DynamoDbEnhancedClient client) {
		this.table = client.table("petclinic-owners", TableSchema.fromBean(OwnerDynamo.class));
	}

	public OwnerDynamo save(OwnerDynamo owner) {
		table.putItem(owner);
		return owner;
	}

	public OwnerDynamo findById(Integer id) {
		return table.getItem(r -> r.key(k -> k.partitionValue(id)));
	}

	public List<OwnerDynamo> findAll() {
		return table.scan().items().stream().toList();
	}

	public void deleteById(Integer id) {
		table.deleteItem(r -> r.key(k -> k.partitionValue(id)));
	}

}

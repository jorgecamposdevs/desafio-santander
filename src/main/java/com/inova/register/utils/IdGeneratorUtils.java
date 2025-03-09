package com.inova.register.utils;

import com.inova.register.entities.SequenceEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

import java.util.Random;

@Component
public class IdGeneratorUtils {

    private static final Random random = new Random();

    private static final String SEQUENCE_ID = "accessNumber";
    private static final long BASE_NUMBER = 2000000000000L;

    @Autowired
    private MongoOperations mongoOperations;

    public long getNextSequence() {
        Query query = new Query(Criteria.where("_id").is(SEQUENCE_ID));
        Update update = new Update().inc("value", 1);
        FindAndModifyOptions options = new FindAndModifyOptions().returnNew(true).upsert(true);

        SequenceEntity sequence = mongoOperations.findAndModify(query, update, options, SequenceEntity.class);

        if (sequence == null) {
            throw new RuntimeException("erro ao gerar sequência de accessNumber");
        }

        return BASE_NUMBER + sequence.getValue();

    }

    public static String generateNumericId(int length) {
        StringBuilder sb = new StringBuilder();

        sb.append(1 + random.nextInt(9));

        for (int i = 1; i < length; i++) {
            sb.append(random.nextInt(10));
        }

        return sb.toString();
    }
}

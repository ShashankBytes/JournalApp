package com.shashank.journalApp.journalRepositary;

import com.shashank.journalApp.entity.JournalEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalRepositoryEntry extends MongoRepository<JournalEntry, ObjectId> {
}

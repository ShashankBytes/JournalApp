package com.shashank.journalApp.entity;

import lombok.*;
import org.bson.types.ObjectId;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@NoArgsConstructor
@Data
@Document(collection = "config_journal_app")
@Getter
@Setter
public class ConfigJournalAppEntity {
    @Id
    private ObjectId id;
    @NonNull
    private String key;
    private String value;
    private LocalDate date;
}

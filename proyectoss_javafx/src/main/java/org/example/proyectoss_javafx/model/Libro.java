package org.example.proyectoss_javafx.model;

import lombok.*;

import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class Libro implements Serializable {

    private static final Long serialVersionUID=1L;

        private long id;
        private long Year;
        private String Title;
        private String handle;
        private String Publisher;
        private String ISBN;
        private long Pages;
        private List<String> Notes;

@Override
public String toString(){
return String.format("id %d: %d - %s", id, Year, Title);
}
}





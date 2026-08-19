package com.pairalabs.student_management_fully.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "countries")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Integer id ;

    String name ;

    @OneToMany(mappedBy = "country" , cascade = CascadeType.ALL)
    List<State> states = new ArrayList<>();


}

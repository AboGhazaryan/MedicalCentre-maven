package model;


import lombok.*;
import java.io.Serializable;

@Getter
@NoArgsConstructor
@Setter
@AllArgsConstructor
public class Person implements Serializable {
    private String name;
    private String surname;
    private String id;
    private String phoneNumber;
}

package model;


import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public class Patient extends Person implements Serializable {

    private Doctor doctor;
    private Date registerDateTime;
    private User user;

}

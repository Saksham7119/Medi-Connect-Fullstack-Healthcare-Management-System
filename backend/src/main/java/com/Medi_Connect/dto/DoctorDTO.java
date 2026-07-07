package com.Medi_Connect.dto;

import lombok.Data;
import java.util.Date;

@Data
public class DoctorDTO {

    private Integer doctorId;
    private String name;
    private String email;
    private String contact;
    private Date practiceStartDate;
    private String aboutMe;
    private Integer userId;
}


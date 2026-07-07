package com.Medi_Connect.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Date;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", unique = true, nullable = false)
    private String email;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "contact", unique = true)
    private String contact;

    @Column(name = "dob")
    @Temporal(TemporalType.DATE)
    private Date dob;

    @Column(name = "gender", nullable = false)
    private Integer gender;

    @Column(name = "address", nullable = false)
    private String address;

    @Column(name = "user_type_id", nullable = false)
    private Integer userTypeId;

    @Column(name = "status_id")
    private Integer statusId;

    public enum UserType {
        PATIENT(1), DOCTOR(2), MANUFACTURER(3);

        private final int id;

        UserType(int id) {
            this.id = id;
        }

        public int getId() {
            return id;
        }

        public static UserType fromId(int id) {
            for (UserType type : values()) {
                if (type.id == id)
                    return type;
            }
            throw new IllegalArgumentException("Unknown userType id: " + id);
        }
    }

    public UserType getUserType() {
        return UserType.fromId(this.userTypeId);
    }
}

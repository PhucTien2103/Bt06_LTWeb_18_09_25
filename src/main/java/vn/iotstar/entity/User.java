package vn.iotstar.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "Users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition="NVARCHAR(255)", unique=true, nullable=false)
    @NotBlank(message="Username không được để trống")
    private String username;

    @Column(nullable=false)
    @NotBlank(message="Password không được để trống")
    private String password;

    @Column(columnDefinition="NVARCHAR(255)")
    private String fullName;

    @Email(message="Email không hợp lệ")
    private String email;

    @Column(length=20)
    private String role = "USER"; // hoặc ADMIN

    private Boolean active = true;

    private LocalDateTime createdAt = LocalDateTime.now();
}

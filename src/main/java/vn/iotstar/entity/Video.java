package vn.iotstar.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Table(name = "Videos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Video implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition="NVARCHAR(255)", nullable=false)
    @NotBlank(message="Tiêu đề không được để trống")
    private String title;

    @Column(columnDefinition="NVARCHAR(MAX)")
    private String description;

    @Column(columnDefinition="NVARCHAR(500)")
    private String url;    // link video

    @Column(columnDefinition="NVARCHAR(500)")
    private String poster; // thumbnail

    private Long views = 0L;
    private Boolean active = true;
    private LocalDateTime uploadDate = LocalDateTime.now();
}

package partydj.backend.rest.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.SuperBuilder;
import org.hibernate.validator.constraints.UUID;

@Data
@SuperBuilder
@NoArgsConstructor
@MappedSuperclass
public abstract class PlatformCredential {
    @Id
    @GeneratedValue
    private int id;

    @UUID
    private String state;

    @Column(length = 512)
    private String token;
    private String refreshToken;

    @EqualsAndHashCode.Exclude
    @NotNull
    @OneToOne
    private User owner;
}

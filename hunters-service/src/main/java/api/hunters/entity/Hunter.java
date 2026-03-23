package api.hunters.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "hunter")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Hunter {
  @Id
  @Column(name = "id")
  private String id;
  @Column(name = "hunterName")
  private String hunterName;
  @Column(name = "origin")
  private String origin;
  @Column(name = "weapon")
  private String weapon;
  @Column(name = "insightLevel")
  private Long insightLevel;
}
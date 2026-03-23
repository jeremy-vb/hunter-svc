package api.hunters.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class HunterRequestDto {
  private String hunterName;
  private String origin;
  private String weapon;
  private Long insightLevel;
}
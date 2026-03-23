package api.hunters.service.creator;

import api.hunters.dto.HunterRequestDto;
import api.hunters.entity.Hunter;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HunterCreator {

  public Hunter create(final HunterRequestDto hunterRequestDto){
    var hunter = new Hunter();
    var id = UUID.randomUUID().toString();
    hunter.setId(id);
    hunter.setHunterName(hunterRequestDto.getHunterName());
    hunter.setOrigin(hunterRequestDto.getOrigin());
    hunter.setWeapon(hunterRequestDto.getWeapon());
    hunter.setInsightLevel(hunterRequestDto.getInsightLevel());
    return hunter;
  }
}
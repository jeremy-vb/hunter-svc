package api.hunters.service.saver;

import api.hunters.dto.HunterRequestDto;
import api.hunters.entity.Hunter;
import api.hunters.repository.HunterRepository;
import api.hunters.service.creator.HunterCreator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HunterSaver {

  private final HunterRepository hunterRepository;
  private final HunterCreator hunterCreator;

  public Hunter save(final HunterRequestDto hunterRequestDto){
    var hunter = hunterCreator.create(hunterRequestDto);
    return hunterRepository.save(hunter);
  }
}
package api.hunters.service.getter;

import api.hunters.entity.Hunter;
import api.hunters.repository.HunterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class HunterGetter {
  private final HunterRepository hunterRepository;

  public Hunter getById(String hunterId){
    return hunterRepository.findById(hunterId)
        .orElseThrow(() -> new RuntimeException("Hunter not found"));
  }
}

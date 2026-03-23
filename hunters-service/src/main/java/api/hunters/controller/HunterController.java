package api.hunters.controller;

import api.hunters.dto.HunterRequestDto;
import api.hunters.entity.Hunter;
import api.hunters.service.getter.HunterGetter;
import api.hunters.service.saver.HunterSaver;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/hunter")
public class HunterController {

  private final HunterSaver hunterSaver;
  private final HunterGetter hunterGetter;

  @PostMapping("/save")
  public Hunter save(@RequestBody final HunterRequestDto hunterRequestDto){
    return hunterSaver.save(hunterRequestDto);
  }

  @GetMapping("/getHunter/{hunterId}")
  public Hunter getHunter(@PathVariable("hunterId") final String hunterId){
    return hunterGetter.getById(hunterId);
  }
}

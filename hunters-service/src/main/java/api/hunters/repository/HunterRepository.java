package api.hunters.repository;

import api.hunters.entity.Hunter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HunterRepository extends JpaRepository<Hunter, String> {

}
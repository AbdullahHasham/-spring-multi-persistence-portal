package be.kdg.programming3.project.Repository.springDataRepo;

import be.kdg.programming3.project.Domain.Magazine;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Profile("springdata")
public interface MagazineSDRepository extends JpaRepository<Magazine, Integer> {
    Magazine findById(int id);
}

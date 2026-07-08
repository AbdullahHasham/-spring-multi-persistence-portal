package be.kdg.programming3.project.Service;

import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Domain.Magazine;
import be.kdg.programming3.project.Repository.MagazineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.util.List;
@Profile({"list","jdbc","jpa"})
@Service
public class MagazineServiceImpl implements MagazineService {
    private MagazineRepository magazineRepository;

    public MagazineServiceImpl(MagazineRepository magazineRepository) {
        this.magazineRepository = magazineRepository;
    }

    @Override
    public List<Magazine> showAllMagazines() {
        return magazineRepository.showAllMagazines();
    }

    @Override
    public Magazine addMagazine(Magazine magazine) {
        return magazineRepository.addMagazine(magazine);
    }

    @Override
    public void removeMagazine(int id) {
         magazineRepository.removeMagazine(id);
    }

    @Override
    public void updateMagazine(Magazine magazine) {
        magazineRepository.updateMagazine(magazine);
    }
    @Override
    public Magazine findMagazineById(int id) {
        return magazineRepository.findMagazineById(id);
    }
}

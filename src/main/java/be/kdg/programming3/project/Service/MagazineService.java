package be.kdg.programming3.project.Service;

import be.kdg.programming3.project.Domain.Author;
import be.kdg.programming3.project.Domain.Magazine;

import java.util.List;

public interface MagazineService {
    List<Magazine> showAllMagazines();
    Magazine addMagazine(Magazine magazine );
    void removeMagazine(int id );
    void updateMagazine( Magazine magazine );
    Magazine findMagazineById(int id);
}

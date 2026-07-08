package be.kdg.programming3.project.Repository;
import be.kdg.programming3.project.Domain.Magazine;

import java.util.List;

public interface MagazineRepository {
    List<Magazine> showAllMagazines();
    Magazine addMagazine(Magazine magazine );
    void removeMagazine(int id );
    void updateMagazine( Magazine magazine );
    Magazine findMagazineById(int id); // Ensure this method is declared
 }

package examen.dao.pkg2025;

import java.util.ArrayList;
import java.util.List;

public class SingletonArchive {
    private static SingletonArchive instance;
    private List<String> archives;

    private SingletonArchive() {
        archives = new ArrayList<>();
    }

    public static SingletonArchive getInstance() {
        if (instance == null) {
            instance = new SingletonArchive();
        }
        return instance;
    }

    public void ajouterLigne(String ligne) {
        archives.add(ligne);
    }

    public List<String> getArchives() {
        return archives;
    }
}

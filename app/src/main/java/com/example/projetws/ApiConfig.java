package com.example.projetws;

public final class ApiConfig {
    public static final String BASE_URL = "http://10.0.2.2/projet/ws/";
    public static final String CREATE_ETUDIANT_URL = BASE_URL + "createEtudiant.php";
    public static final String LOAD_ETUDIANT_URL = BASE_URL + "loadEtudiant.php";

    private ApiConfig() {
        // Utility class.
    }
}

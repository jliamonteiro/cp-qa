package br.com.juliamonteiro.cp4;

public class Apdex {

    public float calculateApdexScore(int satisfiedUsers, int toleratingUsers, int totalUsers) {
        if (totalUsers == 0) return 0f;
        return (satisfiedUsers + (toleratingUsers / 2.0f)) / totalUsers;
    }

    public String getApdexClassification(float score) {
        if (score >= 0.94) {
            return "Excelente";
        } else if (score >= 0.85) {
            return "Bom";
        } else if (score >= 0.70) {
            return "Razoável";
        } else if (score >= 0.50) {
            return "Ruim";
        } else {
            return "Inaceitável";
        }
    }
}

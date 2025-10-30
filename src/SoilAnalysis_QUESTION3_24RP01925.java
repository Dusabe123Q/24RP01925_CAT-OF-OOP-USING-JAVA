class SoilData {
    private String farmerID;
    private String district;
    private String cropType;
    private double nitrogenLevel;
    private double phosphorusLevel;
    private double potassiumLevel;

    public SoilData(String farmerID, String district, String cropType,
                    double nitrogenLevel, double phosphorusLevel, double potassiumLevel) {
        this.farmerID = farmerID;
        this.district = district;
        this.cropType = cropType;
        this.nitrogenLevel = nitrogenLevel;
        this.phosphorusLevel = phosphorusLevel;
        this.potassiumLevel = potassiumLevel;
    }

    // method to generate recommendation
    public String generateRecommendation() {
        if (nitrogenLevel < 0 || phosphorusLevel < 0 || potassiumLevel < 0) {
            return "ERROR";
        }

        if (nitrogenLevel > 8 || phosphorusLevel > 8 || potassiumLevel > 8) {
            return "EXCESS - Reduce Nitrogen application";
        } else if (nitrogenLevel < 4 || phosphorusLevel < 4 || potassiumLevel < 4) {
            return "DEFICIENT - High application needed for Nitrogen Phosphorus Potassium";
        } else if (nitrogenLevel >= 4 && nitrogenLevel <= 6 &&
                phosphorusLevel >= 4 && phosphorusLevel <= 6 &&
                potassiumLevel >= 4 && potassiumLevel <= 6) {
            return "OPTIMAL - Maintenance fertilizer only";
        } else {
            return "DEFICIENT - High application needed for Nitrogen";
        }
    }

    public void displayData() {
        String recommendation = generateRecommendation();

        if (recommendation.equals("ERROR")) {
            System.out.println("FarmerID: " + farmerID);
            System.out.println("Error: Invalid nutrient reading");
        } else {
            System.out.println("FarmerID: " + farmerID);
            System.out.println("District: " + district);
            System.out.println("Crop Type: " + cropType);
            System.out.println("Nitrogen Level: " + nitrogenLevel);
            System.out.println("Phosphorus Level: " + phosphorusLevel);
            System.out.println("Potassium Level: " + potassiumLevel);
            System.out.println("Recommendation: " + recommendation);
        }
        System.out.println("--------------------------------------------------");
    }
}

public class SoilAnalysis_QUESTION3_24RP01925 {
    public static void main(String[] args) {

        SoilData[] samples = {
                new SoilData("F001", "Kirehe", "Maize", 5.0, 5.5, 5.8),
                new SoilData("F002", "Bugesera", "Rice", 3.0, 4.5, 3.8),
                new SoilData("F003", "Nyagatare", "Beans", 9.2, 7.0, 6.5),
                new SoilData("F004", "Rwamagana", "Wheat", -1.0, 4.0, 5.0),
                new SoilData("F005", "Huye", "Rice", 3.2, 3.5, 2.8)
        };

        int balanced = 0, deficient = 0;

        for (SoilData sample : samples) {
            sample.displayData();
            String rec = sample.generateRecommendation();
            if (rec.contains("OPTIMAL")) balanced++;
            if (rec.contains("DEFICIENT")) deficient++;
        }

        System.out.println("SUMMARY REPORT");
        System.out.println("Balanced Samples: " + balanced);
        System.out.println("Deficient Samples: " + deficient);
    }
}

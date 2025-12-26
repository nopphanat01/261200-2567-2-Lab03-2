public class Patient {
    private int id;
    private String name;
    private int birthYear;
    private double height;
    private double weight;
    private String bloodGroup;
    private String phoneNumber;



    public Patient(int id, String name, int birthYear, double height, double weight, String bloodGroup, String phoneNumber) {
        this.id = id;
        this.name = name;

        if (birthYear > 0) {
            this.birthYear = birthYear;
        } else {
            this.birthYear = 0;
        }

        if (height > 0) {
            this.height = height;
        } else {
            this.height = 0;
        }

        if (weight > 0) {
            this.weight = weight;
        } else {
            this.weight = 0;
        }

        if (bloodGroup != null) {
            this.bloodGroup = bloodGroup;
        } else {
            this.bloodGroup = "Unknown";
        }

        if (phoneNumber != null) {
            this.phoneNumber = phoneNumber;
        } else {
            this.phoneNumber = "Unknown";
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    public double getHeight() {
        return height;
    }

    public double getWeight() {
        return weight;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public int getAge(int currentYear) {
        if (currentYear >= birthYear) {
            return currentYear - birthYear;
        } else {
            return 0;
        }
    }

    public double getBMI() {
        if (height <= 0 || weight <= 0) {
            return 0.0;
        }

        double heightMeters = height / 100.0;

        return weight / (heightMeters * heightMeters);
    }

    public void displayDetails(int currentYear) {
        System.out.println("Patient Name: " + name);
        System.out.println("Patient Age: " + getAge(currentYear));
        System.out.println("Patient Height (cm): " + height);
        System.out.println("Patient Weight (kg): " + weight);
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("BMI: " + getBMI());
        System.out.println("------------------------");
    }
}
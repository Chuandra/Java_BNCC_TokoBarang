package EmployeeClass;

import java.util.Random;

public class Employee {
    private String kode;
    private String name;
    private String jenKelamin;
    private String Jabatan;
    private Double salary;

    //Getter and Setters
    public String getKode() {
        return kode;
    }
    public void setKode(String kode) {
        this.kode = kode;
    }

    public String getJabatan() {
        return Jabatan;
    }
    public void setJabatan(String jabatan) {
        this.Jabatan = jabatan;
    }

    public String getJenKelamin() {
        return jenKelamin;
    }
    public void setJenKelamin(String jenKelamin) {
        this.jenKelamin = jenKelamin;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public Double getSalary() {
        return salary;
    }
    public void setSalary(Double salary) {
        this.salary = salary;
    }



    private String RandomCodeGenerator(){
        //Generator Dua Character untuk String Kode Karyawan
        Random rand = new Random();
        String output;
        final String charList = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        StringBuilder sb = new StringBuilder("");
        for (int i = 0; i < 2; i++){
            int index = rand.nextInt(charList.length());
            sb.append(charList.charAt(index));
        }
        output = sb.toString();
        return output;
    }
    private String zeroCt(int num){
        // Fungsi : Untuk mengetahui berapa banyak 0 yang harus ditambahkan di depannya
        int count0;
        if (num/1000 == 0){
            if(num/100 == 0){
                if(num/10 == 0){
                    count0 = 3;
                }
                else count0 = 2;
            }
            else count0 = 1;
        }
        else count0 = 0;

        String zeros = "";
        for (int i = 0; i < count0; i++){
            if (zeros.isEmpty()) zeros = "0";
            else zeros = zeros.concat("0");
        }

        return zeros;
    }

    public Employee(String Jabatan, String jenKelamin, String name) {
        Random rand = new Random();
        this.Jabatan = Jabatan;
        this.jenKelamin = jenKelamin;
        this.name = name;
        switch (Jabatan) {
            case "Manager":
                salary = 8000000.0;
                break;
            case "Supervisor" :
                salary = 6000000.0;
                break;
            case "Admin" :
                salary = 4000000.0;
                break;
        }

        //kode = RandomCodeGenerator();
        int random = rand.nextInt(10000);
        String zeros=zeroCt(random); //String berisi 0 di depan angka
        if (zeros.isBlank()){
            kode = RandomCodeGenerator() + "-" +  random;
        }
        else{
            kode = RandomCodeGenerator() + "-" + zeros + random;
        }
        return;
    }

    public void plusSalary(double percentage) {
        double plNum = percentage * salary;
        salary = salary + plNum;
    }
}

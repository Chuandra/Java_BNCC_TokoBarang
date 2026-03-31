package MainPack;

import EmployeeClass.Employee;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<Employee> empList = new ArrayList<>();
    static int ctManager, ctSupervisor, ctAdmin;

    private static String alignLeft(String input, int length) {
        return String.format("%-" + length + "s", input);
    }

    private static String alignRight(String input, int length) {
        return String.format("%" + length + "s", input);
    }

    public static void main(String[] args) {
        ctManager = 0; ctSupervisor = 0; ctAdmin = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the app!");

        int nameMaxLength = 20;

        while (true) {
            System.out.println("What Would you like to do?\n");
            System.out.println("1. Insert Data Karyawan");
            System.out.println("2. View Data Karyawan");
            System.out.println("3. Update data Karyawan");
            System.out.println("4. Delete data Karyawan");
            System.out.println("5. Exit");
            System.out.print("\n\n");
            System.out.print("Input your choice [1-5]: ");
            int x=0; String input;
            input = sc.nextLine();
            try {
                x=Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println(input+" is not a valid number");
            }
//            x = sc.nextInt();
//            sc.nextLine();
            switch(x) {
                case 1: {
                    int currMaxLength = insertData();
                    if (currMaxLength > nameMaxLength-2) nameMaxLength = currMaxLength+2;
                    break;
                }
                case 2:
                    viewData(nameMaxLength);
                    System.out.print("Press [Enter] to continue...");
                    sc.nextLine();
                    System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
                    break;
                case 3:
                    updateData(nameMaxLength);
                    break;
                case 4:
                    deleteData(nameMaxLength);
                    break;
                case 5:
                    System.out.println("Thank you for using the App!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
            if (x==5) {
                break;
            }
            else {
                System.out.println("\n\n\n\n\n\n\n\n\n");
            }
        }
    }


    private static int insertData() {
        String nama="", jenKelamin="", Jabatan="";
        Scanner sc = new Scanner(System.in);
        System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n" + "Insert data Menu");
        while(nama.isEmpty() || nama.length()<3) {
            System.out.print("1. Input nama Karyawan [>=3]: ");
            nama = sc.nextLine();
        }
        while (!jenKelamin.equals("Laki-laki") && !jenKelamin.equals("Perempuan")) {
            System.out.print("2. Input Jenis Kelamin [Laki-laki | Perempuan] (Case sensitive): ");
            jenKelamin = sc.nextLine();
        }
        while (!Jabatan.equals("Manager") && !Jabatan.equals("Supervisor") && !Jabatan.equals("Admin")) {
            System.out.print("3. Input Jabatan [Manager | Supervisor | Admin] (Case sensitive): ");
            Jabatan = sc.nextLine();
        }
        switch (Jabatan) {
            case "Manager" :
                ctManager++;
                if(ctManager%3==1 && ctManager>1){
                    int found = 0;
                    for(int i=0; found<ctManager-1; i++){
                        if(empList.get(i).getJabatan().equals("Manager")){
                            Employee e = empList.get(i);
                            e.plusSalary(0.1);
                            empList.set(i, e);
                            found++;
                        }
                    }
                }
                break;
            case "Supervisor" :
                ctSupervisor++;
                if(ctSupervisor%3==1 && ctSupervisor>1){
                    int found = 0;
                    for(int i=0; found<ctSupervisor-1; i++){
                        if(empList.get(i).getJabatan().equals("Supervisor")){
                            Employee e = empList.get(i);
                            e.plusSalary(0.075);
                            empList.set(i, e);
                            found++;
                        }
                    }
                }
                break;
            case "Admin" :
                ctAdmin++;
                if(ctAdmin%3==1 && ctAdmin>1){
                    int found = 0;
                    for(int i=0; found<ctAdmin-1; i++){
                        if(empList.get(i).getJabatan().equals("Admin")){
                            Employee e = empList.get(i);
                            e.plusSalary(0.05);
                            empList.set(i, e);
                            found++;
                        }
                    }
                }
                break;
        }


        Employee e = new Employee(Jabatan, jenKelamin, nama);
        empList.add(e);
        System.out.println("Data dimasukkan dengan Kode : " + e.getKode() + " | Jabatan : " + e.getJabatan());
        System.out.print("Press [Enter] to continue...");
        sc.nextLine();
        return nama.length();
    }

    private static boolean viewData(int lenString){
        int sCol = 4,  sKode=17, sNama = lenString, sJK = 15, sJab=15, sGaji = 13;

        Scanner sc = new Scanner(System.in);
        if (empList.isEmpty()) {
            System.out.println("Data Kosong!");
            System.out.println("Silahkan input data karyawan terlebih dahulu...");
            return false;
        }
        else{
            System.out.println("\n\n\n\n\n\n\n\n\n\n\n\n\n\n\n");
            System.out.println("Data Karyawan:");
            ArrayList<Employee> temp = empList;
            temp.sort((o1, o2) -> o1.getName().compareTo(o2.getName()));
            printTable(sCol,sKode,sNama,sJK,sJab,sGaji, temp);
            return true;
        }

    }

    private static void printTable(int sCol,  int sKode, int sNama, int sJK, int sJab, int sGaji, ArrayList<Employee> temp) {
        for(int i=0;i<3;i++){
            if(i==1) {
                System.out.printf("|%s|%s|%s|%s|%s|%s|%n",
                        alignLeft("No", sCol),
                        alignLeft("Kode Karyawan", sKode),
                        alignLeft("Nama Karyawan", sNama),
                        alignLeft("Jenis Kelamin", sJK),
                        alignLeft("Jabatan", sJab),
                        alignLeft("Gaji Karyawan", sGaji)
                );
            }
            else{
                System.out.print("|");
                for(int j=0;j<sCol;j++) System.out.print("-");
                System.out.print("|");
                for(int j=0;j<sKode;j++) System.out.print("-");
                System.out.print("|");
                for(int j=0;j<sNama;j++) System.out.print("-");
                System.out.print("|");
                for(int j=0;j<sJK;j++) System.out.print("-");
                System.out.print("|");
                for(int j=0;j<sJab;j++) System.out.print("-");
                System.out.print("|");
                for(int j=0;j<sGaji;j++) System.out.print("-");
                System.out.print("|");
                System.out.println();
            }
        }
        for (int i=0; i<temp.size(); i++){
            System.out.print("|");
            System.out.printf(String.format("%"+ sCol + "d", i+1));
            System.out.print("|");
            System.out.printf("%s", alignRight(temp.get(i).getKode(), sKode));
            System.out.print("|");
            System.out.printf("%s", alignRight(temp.get(i).getName(), sNama));
            System.out.print("|");
            System.out.printf("%s", alignRight(temp.get(i).getJenKelamin(), sJK));
            System.out.print("|");
            System.out.printf("%s", alignRight(temp.get(i).getJabatan(), sJab));
            System.out.print("|");
            System.out.printf(String.format("%" + sGaji + ".0f", temp.get(i).getSalary()));
            System.out.print("|");
            System.out.println();
        }

        System.out.print("|");
        for(int j=0;j<sCol;j++) System.out.print("-");
        System.out.print("|");
        for(int j=0;j<sKode;j++) System.out.print("-");
        System.out.print("|");
        for(int j=0;j<sNama;j++) System.out.print("-");
        System.out.print("|");
        for(int j=0;j<sJK;j++) System.out.print("-");
        System.out.print("|");
        for(int j=0;j<sJab;j++) System.out.print("-");
        System.out.print("|");
        for(int j=0;j<sGaji;j++) System.out.print("-");
        System.out.print("|");
        System.out.println();


    }

    private static void updateData(int lenString){
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> temp = empList;
        temp.sort((o1, o2) -> o1.getName().compareTo(o2.getName()));
        int choice=0;
        boolean flag=viewData(lenString);
        while (flag) {
            System.out.print("Input angka Entry yang ingin di ubah: ");
            String choiceTemp = sc.nextLine();
            try {
                choice = Integer.parseInt(choiceTemp);
                if (choice <= 0 || choice > temp.size()) {
                    System.out.println("Number out of range");
                } else {
                    flag = false;
                }
            } catch (NumberFormatException e) {
                System.out.println(choiceTemp + " is not a number.");
            }

        }
        choice = choice-1;
        String kodeToModified = "";
        try {
            kodeToModified = temp.get(choice).getKode();
        } catch (Exception _) {} //ignored (Error massage sudah tertera dari viewtable)
        int entry = searchEntry(kodeToModified);
        if (entry == -1){
            System.out.println("Error! Invalid Entry...");
        }else if(entry == -2){
            System.out.println("Error! Data appeared to be empty...");
        } else{
            Employee e = empList.get(entry);
            boolean loop = true;
            String newKode="";
            while(loop) {
                System.out.println("Update Kode [isi dengan 'same as before' to keep the code]: ");
                newKode = sc.nextLine();
                loop = checkKode(newKode, e);

            }
            if(!newKode.equals("same as before")) e.setKode(newKode);
            do {
                System.out.print("\nInput nama Karyawan [>=3]: ");
                e.setName(sc.nextLine());
            } while(e.getName().length() < 3);

            do {
                System.out.print("Input Jenis Kelamin [Laki-laki | Perempuan] (Case sensitive): ");
                e.setJenKelamin(sc.nextLine());
            }while(!e.getJenKelamin().equals("Laki-laki") && !e.getJenKelamin().equals("Perempuan"));

            switch (e.getJabatan()) {
                case "Manager" -> ctManager--;
                case "Supervisor" -> ctSupervisor--;
                case "Admin" -> ctAdmin--;
            }

            do {
                System.out.print("Input Jabatan [Manager | Supervisor | Admin] (Case sensitive): ");
                e.setJabatan(sc.nextLine());
            }while(!e.getJabatan().equals("Manager") && !e.getJabatan().equals("Supervisor") && !e.getJabatan().equals("Admin") );

            switch (e.getJabatan()) {
                case "Manager" -> ctManager++;
                case "Supervisor" -> ctSupervisor++;
                case "Admin" -> ctAdmin++;
            }

            do {
                System.out.println("Danger! Mengubah gaji akan mengganggu skema kenaikan Gaji Sebelumnya!");
                System.out.print("Input (-1) untuk cancel, atau jumlah gaji yang >=0: ");
                Double gaji = sc.nextDouble();
                if (gaji == -1) {
                    break;
                }else{
                    if (gaji>=0) {
                        e.setSalary(gaji);
                        break;
                    }
                }
            } while(true);
            empList.set(entry, e);
            System.out.println("Data berhasil diubah...");
        }
        System.out.print("Press [Enter] to continue...");
        sc.nextLine();
    }

    private static int searchEntry(String kode){
        if (kode.equals("")) return -2;
        for(int i=0;i<empList.size();i++){
            if(empList.get(i).getKode().equals(kode)){
                return i;
            }
        }
        return -1;
    }

    private static boolean checkKode(String newKode, Employee e){
        if (newKode.equals("same as before") || e.getKode().equals(newKode) ) {
            return false;
        }
        else if (newKode.length() != 7) {
            return true;
        }
        else{
            for (int i = 0; i<7; i++){
                if(i==0 || i==1){
                    if (newKode.charAt(i)<65  || newKode.charAt(i)>90){
                        return true;
                    }
                }
                else if(i==2){
                    if(newKode.charAt(i)!= '-'){
                        return true;
                    }
                }
                else{
                    if (newKode.charAt(i) < '0'  || newKode.charAt(i) > '9'){
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static void deleteData(int lenString){
        Scanner sc = new Scanner(System.in);
        ArrayList<Employee> temp = empList;
        temp.sort((o1, o2) -> o1.getName().compareTo(o2.getName()));
        int choice=0;
        boolean flag=viewData(lenString);
        while (flag) {
            System.out.print("Input angka Entry yang ingin di ubah: ");
            String choiceTemp = sc.nextLine();
            try {
                choice = Integer.parseInt(choiceTemp);
                if (choice <= 0 || choice > temp.size()) {
                    System.out.println("Number out of range");
                } else {
                    flag = false;
                }
            } catch (NumberFormatException e) {
                System.out.println(choiceTemp + " is not a number.");
            }
        }
        choice = choice-1;
        String kodeToModified  = "";
        try {
            kodeToModified = temp.get(choice).getKode();
        } catch (Exception _) {} //ignored (Error massage sudah tertera dari viewtable)
        int entry = searchEntry(kodeToModified);
        if (entry == -1){
            System.out.println("Error! Invalid Entry...");
        } else if(entry == -2){
            System.out.println("No Data to be deleted!");
        } else{
            Employee e = empList.get(entry);
            System.out.println("\n\n\n\nWARNING!");
            System.out.println("Data dengan kode " +  e.getKode() + " akan di delete!");
            String decision;
            System.out.printf("Setuju (Input %s to delete)? : ", e.getName());
            decision =  sc.nextLine();
            if (decision.equals(e.getName())) {
                empList.remove(entry);
                switch (e.getJabatan()){
                    case "Manager" -> ctManager--;
                    case "Supervisor" -> ctSupervisor--;
                    case "Admin" -> ctAdmin--;
                }
                System.out.println("Data berhasil dihapus...");
            } else{
                System.out.println("Canceled!");
            }
        }
        System.out.print("Press [Enter] to continue...");
        sc.nextLine();
    }
}

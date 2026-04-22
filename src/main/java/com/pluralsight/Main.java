package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {

        public static void main(String[] args) {

            //File name to read employee data

            String fileName = "employees.csv";

            //Try to open and read the file

            try {
                BufferedReader reader = new BufferedReader(new FileReader(fileName));

                String line;

                //Read file line by line
                // Each line = one employee record

                while ((line = reader.readLine()) != null) {

                    //Split line using "|"
                    // Example: 10|Dana Wyatt|52.5|12.50

                    String[] tokens = line.split("\\|");

                    //Convert data from String to correct types

                    int id = Integer.parseInt(tokens[0]);
                    String name = tokens[1];
                    double hoursWorked = Double.parseDouble(tokens[2]);
                    double payRate = Double.parseDouble(tokens[3]);

                    //Create Employee object

                    Employee emp = new Employee(id, name, hoursWorked, payRate);

                    //Display employee payroll info

                    System.out.printf(
                            "ID: %d | Name: %s | Gross Pay: $%.2f%n",
                            emp.getEmployeeId(),
                            emp.getName(),
                            emp.getGrossPay()
                    );
                }

                //Close file after reading
                reader.close();

            } catch (IOException e) {
                //If file is missing or cannot be read
                System.out.println("Error reading file: " + e.getMessage());
            }
        }
    }


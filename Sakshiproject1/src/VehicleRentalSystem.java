//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import javax.swing.*;
import java.util.ArrayList;

abstract class Vehicle {
    protected String id;
    protected String model;
    protected double price;
    Vehicle(String id, String model, double price) {
        this.id = id;
        this.model = model;
        this.price = price;
    }
    abstract String getDetails();
}

class Car extends Vehicle {
    Car(String id, String model, double price) {
        super(id, model, price);
    }
    String getDetails() {
        return "Car | ID: " + id + " | Model: " + model + " | Rent: " + price;
    }
}

class Bike extends Vehicle {
    Bike(String id, String model, double price) {
        super(id, model, price);
    }
    String getDetails() {
        return "Bike | ID: " + id + " | Model: " + model + " | Rent: " + price;
    }
}

class User {
    String name;
    String vehicleId;
    User(String name, String vehicleId) {
        this.name = name;
        this.vehicleId = vehicleId;
    }
}

public class VehicleRentalSystem extends JFrame {
    ArrayList<Vehicle> vehicles = new ArrayList<>();
    ArrayList<User> users = new ArrayList<>();

    JTextArea display;
    JTextField idField, modelField, priceField, userField, alterIdField;
    JComboBox<String> typeBox;

    VehicleRentalSystem() {
        setTitle("Vehicle Rental System");
        setSize(650, 500);
        setLayout(null);

        JLabel l1 = new JLabel("Vehicle Type:");
        l1.setBounds(20, 20, 100, 30);
        add(l1);

        typeBox = new JComboBox<>(new String[]{"Car", "Bike"});
        typeBox.setBounds(120, 20, 120, 30);
        add(typeBox);

        idField = new JTextField();
        idField.setBounds(20, 60, 120, 30);
        idField.setBorder(BorderFactory.createTitledBorder("ID"));
        add(idField);

        modelField = new JTextField();
        modelField.setBounds(150, 60, 150, 30);
        modelField.setBorder(BorderFactory.createTitledBorder("Model"));
        add(modelField);

        priceField = new JTextField();
        priceField.setBounds(310, 60, 120, 30);
        priceField.setBorder(BorderFactory.createTitledBorder("Rent/Day"));
        add(priceField);

        JButton add = new JButton("Add Vehicle");
        add.setBounds(450, 60, 140, 30);
        add(add);

        alterIdField = new JTextField();
        alterIdField.setBounds(20, 110, 150, 30);
        alterIdField.setBorder(BorderFactory.createTitledBorder("Vehicle ID"));
        add(alterIdField);

        JButton delete = new JButton("Delete");
        delete.setBounds(180, 110, 90, 30);
        add(delete);

        JButton alter = new JButton("Alter Model");
        alter.setBounds(280, 110, 120, 30);
        add(alter);

        JButton refresh = new JButton("Refresh");
        refresh.setBounds(410, 110, 85, 30);
        add(refresh);

        userField = new JTextField();
        userField.setBounds(20, 155, 180, 30);
        userField.setBorder(BorderFactory.createTitledBorder("User Name"));
        add(userField);

        JButton rent = new JButton("Rent Vehicle");
        rent.setBounds(210, 155, 150, 30);
        add(rent);

        display = new JTextArea();
        JScrollPane sp = new JScrollPane(display);
        sp.setBounds(20, 200, 570, 250);
        add(sp);

        add.addActionListener(e -> {
            try {
                String id = idField.getText();
                String model = modelField.getText();
                double price = Double.parseDouble(priceField.getText());
                Vehicle v = typeBox.getSelectedItem().equals("Car") ? new Car(id, model, price) : new Bike(id, model, price);
                vehicles.add(v);
                display.setText("Vehicle Added\n");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid Input");
            }
        });

        delete.addActionListener(e -> {
            String id = alterIdField.getText();
            vehicles.removeIf(v -> v.id.equals(id));
            display.setText("Vehicle Deleted\n");
        });

        alter.addActionListener(e -> {
            String id = alterIdField.getText();
            String newModel = JOptionPane.showInputDialog("Enter New Model");
            for (Vehicle v : vehicles) {
                if (v.id.equals(id)) v.model = newModel;
            }
            display.setText("Vehicle Updated\n");
        });

        rent.addActionListener(e -> {
            try {
                String user = userField.getText();
                String id = JOptionPane.showInputDialog("Enter Vehicle ID to Rent");
                boolean exists = vehicles.stream().anyMatch(v -> v.id.equals(id));
                if (!exists) throw new Exception();
                users.add(new User(user, id));
                display.setText("Vehicle Rented to " + user + "\n");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Vehicle Not Found");
            }
        });

        refresh.addActionListener(e -> {
            display.setText("");
            for (Vehicle v : vehicles) display.append(v.getDetails() + "\n");
            display.append("\nUsers Renting:\n");
            for (User u : users) display.append(u.name + " -> " + u.vehicleId + "\n");
        });

        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new VehicleRentalSystem();
    }
}
 import javax.swing.*;
 import javax.swing.table.DefaultTableModel;
 import java.awt.*;
 import java.awt.event.*;
 public class GradeTrackerGUI extends JFrame implements ActionListener{
    JLabel rollLabel, nameLabel,marksLabel;
    JTextField rollField, nameField, marksField;
    JButton  addButton,averageButton,highestButton,lowestButton;
    JTable table;
    DefaultTableModel model;
    public GradeTrackerGUI(){
        setTitle("Student Grade Tracker");
        setSize(700,500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        rollLabel = new JLabel("Roll Number");
        nameLabel = new JLabel("Student Name");
        marksLabel = new JLabel("Marks");

        rollField = new JTextField(10);
        nameField = new JTextField(10);
        marksField = new JTextField(10);

        addButton = new JButton("Add Student");
        averageButton = new JButton("Average");
        highestButton = new JButton("Highest");
        lowestButton = new JButton("Lowest");

       model = new DefaultTableModel();
       model.addColumn("Roll No");
       model.addColumn("Name");
       model.addColumn("Marks");

       table = new JTable(model);

        JScrollPane pane = new JScrollPane(table);
        pane.setPreferredSize(new Dimension(650,250));

        add(rollLabel);
        add(rollField);

        add(nameLabel);
        add(nameField);

        add(marksLabel);
        add(marksField);

        add(addButton);
        add(averageButton);
        add(highestButton);
        add(lowestButton);

        add(pane);

        addButton.addActionListener(this);
        averageButton.addActionListener(this);
        highestButton.addActionListener(this);
        lowestButton.addActionListener(this);
        setVisible(true);
    }
    @Override 
      public void actionPerformed(ActionEvent e){
        if(e.getSource()== addButton){
            String roll = rollField.getText();
            String name = nameField.getText();
            int marks = Integer.parseInt(marksField.getText());
            model.addRow(new Object[]{roll,name,marks});
            JOptionPane.showMessageDialog(this, "Student Added Successfully!");

            rollField.setText("");
            nameField.setText("");
            marksField.setText("");
        }
        if(e.getSource()==averageButton){
            int rows = model.getRowCount();
            double total = 0;
            for(int i=0; i<rows; i++){
                total += Double.parseDouble(model.getValueAt(i,2).toString());

            } double average = total/rows;
            JOptionPane.showMessageDialog(this,"Average Marks: " + average);

        }
        if(e.getSource()==highestButton){
            int rows = model.getRowCount();
             double highest = Double.MIN_VALUE;
             String studentName= "";
            for(int i=0; i<rows; i++){
                double marks= Double.parseDouble(model.getValueAt(i,2).toString());
                if(marks>highest){
                    highest=marks;
                    studentName = model.getValueAt(i,1).toString();
                }
            }  
            JOptionPane.showMessageDialog(this,"Highest Score: " + highest + "\nStudent:"+ studentName );

        } 
        if(e.getSource()==lowestButton){
            int rows = model.getRowCount();
             double lowest = Double.MAX_VALUE;
             String studentName= "";
            for(int i=0; i<rows; i++){
                double marks= Double.parseDouble(model.getValueAt(i,2).toString());
                if(marks<lowest){
                    lowest=marks;
                    studentName = model.getValueAt(i,1).toString();
                }
            }  
            JOptionPane.showMessageDialog(this,"Lowest Score: " + lowest + "\nStudent:"+ studentName );

        } 
    }
      public static void main(String[]args){
          new GradeTrackerGUI();
    }
     

 }
 

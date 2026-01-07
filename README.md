# Student Management System - Java Project

## Project Overview
A simple Student Management System that demonstrates the use of:
1. **Classes** - Multiple classes working together
2. **OOP** - Encapsulation, abstraction, and object-oriented design
3. **File I/O** - Reading and writing student data to files
4. **GUI** - Graphical User Interface using Java Swing

## Features
- Add new students with ID, Name, Age, and Course
- **Edit existing students** (NEW!)
- View all students in a table
- Delete selected students
- Save student data to a file (students.txt)
- Load student data from file on startup
- Input validation

## Files Included

### 1. Student.java
- Represents a Student object
- Demonstrates **OOP principles**:
  - Encapsulation (private fields with getters/setters)
  - Constructor for object creation
  - Methods for data manipulation

### 2. FileHandler.java
- Handles all **file operations**
- Methods:
  - `saveStudents()` - Writes student data to students.txt
  - `loadStudents()` - Reads student data from students.txt
- Uses BufferedWriter and BufferedReader for efficient I/O

### 3. StudentManagementGUI.java
- Main application with **GUI** using Java Swing
- Components:
  - Text fields for input
  - JTable to display students
  - Buttons for actions (Add, **Edit**, Delete, Clear, Save)
  - Dialog boxes for user feedback

## How to Run

### Compile:
```bash
javac Student.java FileHandler.java StudentManagementGUI.java
```

### Run:
```bash
java StudentManagementGUI
```

## How to Use

1. **Add Student**: 
   - Fill in all fields (ID, Name, Age, Course)
   - Click "Add Student" button
   
2. **Edit Student** (NEW!): 
   - Select a student row in the table (the fields will auto-populate)
   - Modify the fields as needed
   - Click "Edit Student" button
   - The student information will be updated
   - Note: You can change the student ID, but it must remain unique
   
3. **Delete Student**: 
   - Select a row in the table
   - Click "Delete Student" button
   
4. **Save Data**: 
   - Click "Save to File" button
   - Data is saved to students.txt
   
5. **Clear Fields**: 
   - Click "Clear Fields" to reset input fields

## Edit Button Features

The Edit button includes the following functionality:
- **Auto-population**: When you select a student from the table, their information automatically fills the input fields
- **Enabled/Disabled state**: The Edit button is only enabled when a student is selected
- **Validation**: All input validation rules apply (required fields, valid age, etc.)
- **Unique ID check**: If you change the student ID during editing, the system ensures the new ID doesn't conflict with existing students
- **Confirmation**: A success message appears after successful edit
- **Auto-clear**: After editing, the fields are cleared and the selection is reset

## OOP Concepts Demonstrated

1. **Encapsulation**: Private fields in Student class with public getters/setters
2. **Abstraction**: FileHandler hides file operation complexity
3. **Classes and Objects**: Student objects created from Student class
4. **Method Overriding**: toString() method in Student class
5. **Static Methods**: Utility methods in FileHandler
6. **Event Handling**: Button click events and table selection events

## File Format
Students are saved in CSV format in students.txt:
```
S001,John Doe,20,Computer Science
S002,Jane Smith,22,Engineering
```

## Requirements
- Java JDK 8 or higher
- Java Swing (included in JDK)

## Sample Data
Try adding these students:
- ID: S001, Name: John Doe, Age: 20, Course: Computer Science
- ID: S002, Name: Jane Smith, Age: 22, Course: Engineering
- ID: S003, Name: Bob Johnson, Age: 21, Course: Mathematics

## New Features in This Version

### Edit Student Functionality
The application now includes a fully functional Edit button that allows you to:
- Select any student from the table
- Modify their information
- Update their record in both the table and the internal list
- Maintain data integrity with validation checks

### Enhanced User Experience
- **Smart button states**: Edit button only activates when a student is selected
- **Auto-population**: Selected student data automatically fills the input fields
- **Clear feedback**: Success and error messages guide the user
- **Data preservation**: All changes persist when saved to file

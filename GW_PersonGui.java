// Gavin Wicker
// OCCC Spring 2026
// Advanced Java
// Final Project GUI

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import java.util.ArrayList;

public class GW_PersonGui extends JFrame implements ActionListener {
	
	// Menu Items
	
	JMenuItem fileMenu_new, fileMenu_open, fileMenu_save, fileMenu_saveAs, fileMenu_exit, helpMenu_help;
	
	// Controls
	
	private JButton btnBeginAdd, btnModify, btnCancel, btnSave, btnDelete;
	
	private JComboBox<String> cboPeople, cboType;
	
	private JTextField txtFirstName, txtLastName, txtGovID, txtStudentID, txtMonth, txtDay, txtYear;

	
	// Flags/Other
	
	private ArrayList<Person> people;
	private File currentFile;
	private boolean changed, jobsNotDone, addingPerson, modifyingPerson;
	
	private int modifyIndex = -1;
	
	public static void main(String[] args) {
		new GW_PersonGui();
	}
	
	public GW_PersonGui() {
		super("Person GUI");
		
		people = new ArrayList<Person>();
		currentFile = null;
		changed = false;
		jobsNotDone = false;
		addingPerson = false;
		modifyingPerson = false;
		
		setSize(900, 600);
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				exitGUI();
			}
		});
		
		buildMenu();
		buildGUI();
		
		refreshBox();
		updateFields();
		setWorkMode(false);
		
		setVisible(true);
	}
	
/////////////////// function to construct menu /////////////////// 
	
	private void buildMenu() {
		
		JMenuBar bar = new JMenuBar();
		JMenu fileMenu = new JMenu("File");
		JMenu helpMenu = new JMenu("Help");
		fileMenu.setMnemonic(KeyEvent.VK_F);
		
		fileMenu_new = new JMenuItem("New");
		fileMenu_new.addActionListener(this);
		fileMenu_new.setMnemonic(KeyEvent.VK_N);
		
		fileMenu_open = new JMenuItem("Open...");
		fileMenu_open.addActionListener(this);
		fileMenu_open.setMnemonic(KeyEvent.VK_O);
		
		fileMenu_save = new JMenuItem("Save");
		fileMenu_save.addActionListener(this);
		fileMenu_save.setMnemonic(KeyEvent.VK_V);
		
		fileMenu_saveAs = new JMenuItem("Save As...");
		fileMenu_saveAs.addActionListener(this);
		fileMenu_saveAs.setMnemonic(KeyEvent.VK_S);
		
		fileMenu_exit = new JMenuItem("Exit");
		fileMenu_exit.addActionListener(this);
		fileMenu_exit.setMnemonic(KeyEvent.VK_X);
		
		helpMenu_help = new JMenuItem("Help");
		helpMenu_help.addActionListener(this);
		helpMenu_help.setMnemonic(KeyEvent.VK_H);
		
		fileMenu.add(fileMenu_new);
		fileMenu.add(fileMenu_open);
		fileMenu.add(fileMenu_save);
		fileMenu.add(fileMenu_saveAs);
		fileMenu.add(fileMenu_exit);
		
		helpMenu.add(helpMenu_help);
		
		bar.add(fileMenu);
		bar.add(Box.createHorizontalGlue());
		bar.add(helpMenu);
		
		setJMenuBar(bar);
	}
		
/////////////////// function to construct everything else /////////////////// 
	
	private void buildGUI() {
		
		JPanel main = new JPanel(new BorderLayout(10, 10));
		

		main.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); 
		
		JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
		topPanel.add(new JLabel("Select Person:"));
		
		cboPeople = new JComboBox<String>();
		cboPeople.setPreferredSize(new Dimension(500, 25));
		cboPeople.addActionListener(this);
		topPanel.add(cboPeople);
		
		main.add(topPanel, BorderLayout.NORTH);
		
		// Making use of GridBagLayout & GridBagConstraints to make this look not awful
		// gbc variable, which contains x and y coordinates, is reused for each control
		// x and y coordinates altered appropriately before adding each new control
		
		JPanel centerPanel = new JPanel(new GridBagLayout());
		GridBagConstraints gbc = new GridBagConstraints();
		
		gbc.insets = new Insets(6, 6, 6, 6); // padding
		gbc.anchor = GridBagConstraints.WEST; // alignment
		gbc.fill = GridBagConstraints.HORIZONTAL; // expands horizontally
		
		gbc.gridx = 0;
		gbc.gridy = 0;
		
		centerPanel.add(new JLabel("Type:"), gbc);
		
		gbc.gridx = 1;
		cboType = new JComboBox<String>(new String[] {"Person", "RegisteredPerson", "OCCCPerson"});
		cboType.addActionListener(this);
		centerPanel.add(cboType, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 1;
		centerPanel.add(new JLabel("First Name:"), gbc);
		
		gbc.gridx = 1;
		txtFirstName = new JTextField(20);
		centerPanel.add(txtFirstName, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 2;
		centerPanel.add(new JLabel("Last Name:"), gbc);
		
		gbc.gridx = 1;
		txtLastName = new JTextField(20);
		centerPanel.add(txtLastName, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 3;
		centerPanel.add(new JLabel("Birth Month:"), gbc);
		
		gbc.gridx = 1;
		txtMonth = new JTextField(20);
		centerPanel.add(txtMonth, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 4;
		centerPanel.add(new JLabel("Birth Day:"), gbc);
		
		gbc.gridx = 1;
		txtDay = new JTextField(20);
		centerPanel.add(txtDay, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 5;
		centerPanel.add(new JLabel("Birth Year:"), gbc);
		
		gbc.gridx = 1;
		txtYear = new JTextField(20);
		centerPanel.add(txtYear, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 6;
		centerPanel.add(new JLabel("Government ID:"), gbc);
		
		gbc.gridx = 1;
		txtGovID = new JTextField(20);
		centerPanel.add(txtGovID, gbc);
		
		gbc.gridx = 0;
		gbc.gridy = 7;
		centerPanel.add(new JLabel("Student ID:"), gbc);
		
		gbc.gridx = 1;
		txtStudentID = new JTextField(20);
		centerPanel.add(txtStudentID, gbc);
		
		main.add(centerPanel, BorderLayout.CENTER);
		
		JPanel buttonPanel = new JPanel(new FlowLayout());
		
		btnBeginAdd = new JButton("Add");
		btnBeginAdd.addActionListener(this);
		
		btnSave = new JButton("Save");
		btnSave.addActionListener(this);
		
		btnCancel = new JButton("Cancel");
		btnCancel.addActionListener(this);
		
		btnModify = new JButton("Update Selected");
		btnModify.addActionListener(this);
		
		btnDelete = new JButton("Delete");
		btnDelete.addActionListener(this);
		
		buttonPanel.add(btnBeginAdd);
		buttonPanel.add(btnModify);
		buttonPanel.add(btnCancel);
		buttonPanel.add(btnSave);
		buttonPanel.add(btnDelete);
		
		main.add(buttonPanel, BorderLayout.SOUTH);
		
		add(main);
	}
	
/////////////////// functions to work with fields /////////////////// 
	
	private void refreshBox() {
		cboPeople.removeAllItems();
		
		// iterate through array and populate combobox
		for (int i = 0; i < people.size(); i ++) {
			Person p = people.get(i);
			cboPeople.addItem(p.getLastName() + ", " + p.getFirstName());
		}
		// if array isn't empty, select first item in combobox
		if (people.size() > 0) {
			cboPeople.setSelectedIndex(0);
		}
	}
	
	private void updateFields() {
		if (jobsNotDone) {
			return;
		}
		
		int index = cboPeople.getSelectedIndex();
		
		if (index < 0 || index >= people.size()) {
			clearFields();
			cboType.setSelectedIndex(0);
			setID();
			return;
		}
		
		Person p = people.get(index);
		
		txtFirstName.setText(p.getFirstName());
		txtLastName.setText(p.getLastName());
		
		OCCCDate dob = p.getDOB();
		txtMonth.setText("" + dob.getMonthNumber());
		txtDay.setText("" + dob.getDayOfMonth());
		txtYear.setText("" + dob.getYear());
		
		// start at the end of inheritance
		if (p.getClass().equals(OCCCPerson.class)) {
			OCCCPerson op = (OCCCPerson) p;
			cboType.setSelectedItem("OCCCPerson");
			txtGovID.setText(op.getGovernmentID());
			txtStudentID.setText(op.getStudentID());
		}
		else if (p.getClass().equals(RegisteredPerson.class)) {
			RegisteredPerson rp = (RegisteredPerson) p;
			cboType.setSelectedItem("RegisteredPerson");
			txtGovID.setText(rp.getGovernmentID());
			txtStudentID.setText("");
		}
		else {
			cboType.setSelectedItem("Person");
			txtGovID.setText("");
			txtStudentID.setText("");
		}
		
		setID();
	}
	
	private void clearFields() {
		txtFirstName.setText("");
		txtLastName.setText("");
		txtMonth.setText("");
		txtDay.setText("");
		txtYear.setText("");
		txtGovID.setText("");
		txtStudentID.setText("");
	}
	
	private void setID() {
		// enable or disable fields based on class
		String type = (String) cboType.getSelectedItem();
		
		if (type.equals("Person")) {
			txtGovID.setEnabled(false);
			txtGovID.setText("");
			txtStudentID.setEnabled(false);
			txtStudentID.setText("");
		}
		else if (type.equals("RegisteredPerson")) {
			txtGovID.setEnabled(true);
			txtStudentID.setEnabled(false);
			txtStudentID.setText("");
		}
		else {
			txtGovID.setEnabled(true);
			txtStudentID.setEnabled(true);
		}
	}
	
	private boolean checkFields() {
		// check for empty first and last name fields
		if (txtFirstName.getText().trim().length() == 0) {
			JOptionPane.showMessageDialog(this,  "First name required!");
			return false;
		}
		
		if (txtLastName.getText().trim().length() == 0) {
			JOptionPane.showMessageDialog(this,  "Last name required!");
			return false;
		}
		
		if (txtMonth.getText().trim().length() == 0 || txtDay.getText().trim().length() == 0 || txtYear.getText().trim().length() == 0) {
			JOptionPane.showMessageDialog(this,  "Date of birth required!");
			return false;
		}
		
        String type = (String) cboType.getSelectedItem();
        
        // check that child class objects have their required fields
        if (type.equals("RegisteredPerson") || type.equals("OCCCPerson")) {
            if (txtGovID.getText().trim().length() == 0) {
                JOptionPane.showMessageDialog(this, "Government ID required!");
                return false;
            }
        }

        if (type.equals("OCCCPerson")) {
            if (txtStudentID.getText().trim().length() == 0) {
                JOptionPane.showMessageDialog(this, "Student ID required!");
                txtStudentID.requestFocus();
                return false;
            }
        }

        return true;
	}
	
	private void setWorkMode(boolean working) {
		jobsNotDone = working;
		
		fileMenu_save.setEnabled(!working);
		fileMenu_saveAs.setEnabled(!working);
		
		// determine "enabled" states based on whether we are in the process of adding or modifying
		cboPeople.setEnabled(!working);
	    btnBeginAdd.setEnabled(!working);
	    btnModify.setEnabled(!working && people.size() > 0);
	    btnDelete.setEnabled(!working && people.size() > 0);

	    btnSave.setEnabled(working);
	    btnCancel.setEnabled(working);

	    setFields(working);

	}
	
	private void setFields(boolean enabled) {
		cboType.setEnabled(enabled);
		txtFirstName.setEnabled(enabled);
		txtLastName.setEnabled(enabled);;
		txtMonth.setEnabled(enabled);
		txtDay.setEnabled(enabled);
		txtYear.setEnabled(enabled);
		
		if (enabled) {
			setID();
		}
		else {
			txtGovID.setEnabled(false);
			txtStudentID.setEnabled(false);
		}
	}
/////////////////// Create and save people ///////////////////
	

	private Person makePerson() {
		String fName = txtFirstName.getText().trim();
		String lName = txtLastName.getText().trim();
		String govID = txtGovID.getText().trim();
		String studentID = txtStudentID.getText().trim();
		String type = (String) cboType.getSelectedItem();
		
		OCCCDate dob = makeDate();
		
		// null cases are created when the following makeDate function catches bad input
		if (dob == null) {
			return null;
		}
		if (type.equals("Person")) {
			return new Person(fName, lName, dob);
		}
		else if (type.equals("RegisteredPerson")) {
			return new RegisteredPerson(fName, lName, dob, govID);
		}
		else {
			return new OCCCPerson(new RegisteredPerson(fName, lName, dob, govID), studentID);
		}
	}
	
	private OCCCDate makeDate() {
		// convert text input to integers, create OCCC date, validate dates and numeric input
		try {
			int month = Integer.parseInt(txtMonth.getText().trim());
			int day = Integer.parseInt(txtDay.getText().trim());
			int year = Integer.parseInt(txtYear.getText().trim());
			
			return new OCCCDate(day, month, year);
		}
		catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(this, "Date is invalid!");
			clearDateFields();
			return null;
		}
		catch (InvalidOCCCDateException e) {
			JOptionPane.showMessageDialog(this,  "Date is invalid!");
			clearDateFields();
			return null;
		}
	}
	
	private void clearDateFields() {
		txtMonth.setText("");
		txtDay.setText("");
		txtYear.setText("");
		txtMonth.requestFocus();
	}
	
	
	private void beginAdd() {
		clearFields();
		addingPerson = true;
		modifyingPerson = false;
		modifyIndex = -1;
		
		cboType.setSelectedIndex(0);
		setWorkMode(true);
		setID();
		
		txtFirstName.requestFocus();
	}
	
	private void beginModify() {
		int index = cboPeople.getSelectedIndex();
		
		if (index < 0 || index >= people.size()) {
			JOptionPane.showMessageDialog(this,  "Please select a person!");
			return;
		}
		
		addingPerson = false;
		modifyingPerson = true;
		modifyIndex = index;
		
		setWorkMode(true);
		setID();
		
		txtFirstName.requestFocus();
	}
	
	// this function, along with the boolean flags, lets us use the save button for both modifications and adds
	private void savePerson() {
		if (!checkFields()) {
			return;
		}
		
		Person p = makePerson();
		
		if (p == null) {
			return;
		}
		
		if (addingPerson) {
			people.add(p);
			refreshBox();
			cboPeople.setSelectedIndex(people.size() - 1);
			JOptionPane.showMessageDialog(this, "Person Added!");
		}
		
		else if (modifyingPerson) {
			people.set(modifyIndex, p);
			refreshBox();
			cboPeople.setSelectedIndex(modifyIndex);
			JOptionPane.showMessageDialog(this, "Person Updated!");
		}
		
		changed = true;
		
		addingPerson = false;
		modifyingPerson = false;
		modifyIndex = -1;
		
		setWorkMode(false);
		updateFields();
	}
	
	private void cancel() {
		addingPerson = false;
		modifyingPerson = false;
		modifyIndex = -1;
		
		
		clearFields();
		setWorkMode(false);
		updateFields();
	}

	
	private void deletePerson() {
		// not worried about validation, still need to make sure someone is selected
		int index = cboPeople.getSelectedIndex();
		
		if (index < 0 || index >= people.size()) {
			JOptionPane.showMessageDialog(this, "No person selected!");
			return;
		}
		
		int result = JOptionPane.showConfirmDialog(this, "Delete this person?", "Confirm Deletion", JOptionPane.YES_NO_OPTION);
		
		if (result == JOptionPane.YES_OPTION) {
			people.remove(index);
			changed = true;
			refreshBox();
			updateFields();
			setWorkMode(false);
			
			JOptionPane.showMessageDialog(this, "Person Deleted!");
		}
	}
	
///////////////////  functions for menu buttons, with serialization /////////////////// 
	
	private void newFile() {
		if (jobsNotDone) {
			JOptionPane.showMessageDialog(this,  "You must first either complete or cancel current person");
			return;
		}
		
		if (!discardChanges()) { // make sure we're okay with losing anything unsaved
			return;
		}
		
		people.clear();
		currentFile = null;
		changed = false;
		refreshBox();
		clearFields();
		cboType.setSelectedIndex(0);
		setID();
		setWorkMode(false);
	}
	
	@SuppressWarnings("unchecked")
	private void openFile() {
		if (jobsNotDone) {
			JOptionPane.showMessageDialog(this, "You must first either complete or cancel current person");
			return;
		}
		
		if (!discardChanges()) { 
			return;
		}
		
		JFileChooser chooser = new JFileChooser();
		int result = chooser.showOpenDialog(this);
		
		if (result != JFileChooser.APPROVE_OPTION) {
			return;
		}
		
		File file = chooser.getSelectedFile();
		
		try {
			FileInputStream fin = new FileInputStream(file);
			ObjectInputStream oin = new ObjectInputStream(fin);
			
			Object o = oin.readObject();
			oin.close();
			
			people = (ArrayList<Person>) o;
			
			currentFile = file;
			changed = false;
			refreshBox();
			updateFields();
			setWorkMode(false);
			
			JOptionPane.showMessageDialog(this, "Opened file " + file.getName());
		}
		catch (ClassCastException e) {
			JOptionPane.showMessageDialog(this, "Invalid file format!");
		}
		catch (Exception e) {
			JOptionPane.showMessageDialog(this,  "Error opening file:\n" + e.toString());
		}
	}
	
	private boolean saveFile() {
		if (jobsNotDone) {
			JOptionPane.showMessageDialog(this, "You must first either complete or cancel current person");
			return false;
		}
		if (currentFile == null) {
			return saveFileAs(); // rerout to saveAs if we aren't updating something
		}
		else {
			return writePeople(currentFile);
		}
	}
	
	private boolean saveFileAs() {
		if (jobsNotDone) {
			JOptionPane.showMessageDialog(this, "You must first either complete or cancel current person");
			return false;
		}
		
		JFileChooser chooser = new JFileChooser();
		int result = chooser.showSaveDialog(this);
		
		if (result != JFileChooser.APPROVE_OPTION) {
			return false;
		}
		
		currentFile = chooser.getSelectedFile();
		return writePeople(currentFile);
	}
	
	private boolean writePeople(File file) {
		try {
			FileOutputStream fout = new FileOutputStream(file);
			ObjectOutputStream oout = new ObjectOutputStream(fout);
			
			oout.writeObject(people);
			oout.close();
			
			changed = false;
			JOptionPane.showMessageDialog(this, "Saved " + file.getName());
			return true;
		}
		catch (IOException e) {
			JOptionPane.showMessageDialog(this, "Error saving file:\n" + e.toString());
			return false;
		}
	}

///////////////////  help message /////////////////// 
	
	private void showHelp() {
		JOptionPane.showMessageDialog(
				this,
				"Click the Add New Button to begin adding a new person.\n" +
				"Once you have filled in the appropriate fields, click Save to store the information\n" +
				"If you have begun to add a person and wish to stop, click Cancel.\n\n" +
				"To edit or delete an existing person,\n" +
				"Select their name from the dropdown list.\n" +
				"To edit, click Update Selected, then make your desired changes before clicking Save.\n" +
				"If you have begun modifying and wish to stop, once again click Cancel.\n" +
				"To delete, simply click Delete once the person is selected.\n\n" +
				"Use Open within the File menu to navigate to a folder containing people.\n" +
				"You can also use Save or Save as within the File menu to save\n" +
				"any newly added people to a file",
				"Help",
				JOptionPane.INFORMATION_MESSAGE
				);
	}
	
///////////////////  functions to exit cleanly /////////////////// 
	
	public void exitGUI() {
		
		if (jobsNotDone) {
			JOptionPane.showMessageDialog(this, "You must first either complete or cancel current person");
			return;
		}
		
		if (!discardChanges()) {
			return;
		}
		
		dispose();
		System.exit(0);
	}
	
	private boolean discardChanges() {
		if (!changed) {
			return true;
		}
		// this dialog seems to work nicely here
		
		int result = JOptionPane.showConfirmDialog(this, "Save changes before proceeding?", "Unsaved Changes", JOptionPane.YES_NO_OPTION);
		
		if (result == JOptionPane.CANCEL_OPTION || result == JOptionPane.CLOSED_OPTION) { 
			return false;
		}
		else if (result == JOptionPane.YES_OPTION) {
			return saveFile();
		}
		else {
			return true;
		}
	}
	
///////////////////  handlers /////////////////// 
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == fileMenu_new) {
			newFile();
		}
		else if (e.getSource() == fileMenu_open) {
			openFile();
		}
		else if (e.getSource() == fileMenu_save) {
			saveFile();
		}
		else if (e.getSource() == fileMenu_saveAs) {
			saveFileAs();
		}
		else if (e.getSource() == fileMenu_exit) {
			exitGUI();
		}
		else if (e.getSource() == helpMenu_help) {
			showHelp();
		}
		else if (e.getSource() == cboPeople) {
			updateFields();
		}
		else if (e.getSource() == cboType) {
			setID();
		}
		else if (e.getSource() == btnBeginAdd) {
			beginAdd();
		}
		else if (e.getSource() == btnModify) {
			beginModify();
		}
		else if (e.getSource() == btnCancel) {
			cancel();
		}
		else if (e.getSource() == btnSave) {
			savePerson();
		}
		else if (e.getSource() == btnDelete) {
			deletePerson();
		}
		
	}
}

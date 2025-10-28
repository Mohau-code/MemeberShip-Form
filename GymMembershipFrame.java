package za.ac.tut.ul;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.LineBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.TitledBorder;
import za.ac.tut.memebership.Member;

/**
 *
 * @author MemaniV
 */
public class GymMembershipFrame extends JFrame {

//panels
private JPanel headingFn1;
private JPanel clientFn1;
private JPanel nameFn1;
private JPanel surnameFn1;
private JPanel idNoFn1;
private JPanel genderFn1;
private JPanel contractefn1;
private JPanel personalTrainerOptionFn1;
private JPanel membershipFn1;
private JPanel commensFn1;
private JPanel btnafn1;
private JPanel headingClientCombinedFn1;
private JPanel membershipCommentsCombinedFn1;
private JPanel mainFn1;

//labels
private JLabel headingLb1;
private JLabel nameLb1;
private JLabel surnameLb1;
private JLabel idNoLb1;
private JLabel genderLb1;
private JLabel personalTrainerLb1;
private JLabel contractTypeLb1;

//textField
private JTextField nameTxtFld;
private JTextField surnameTxtFld;
private JTextField idNoTxtFld;

//combobox
private JComboBox genderComboBox;

//radio buttons
private JRadioButton monthTokonthRadBtn;
private JRadioButton sinkMonthRadBtn;
private JRadioButton annualRadBtn;

//checkbox
private JCheckBox personalTrainerChkEx;

//buttongroup
private ButtonGroup btnGrp;

//textarea
private JTextArea commentaires;

//scrollpane
private JScrollPane scrollableTxtArea;

//buttons
private JButton registerBtn;
private JButton clearBtn;
private JButton exitBtn;
private JButton searchBtn;
private JButton removeBtn;
private JButton updateBtn;
private JButton displayBtn;

//list
private ArrayList<Member> members;

//construct the gui
public GymMembershipFrame(){
    //set the frame
    setTitle("Gym Membership");
    setSize(500, 550);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    JFrame.setDefaultLookAndFeelDecorated(true);

    //create a list for members
    members = new ArrayList<>();

    //create panels
    headingFn1 = new JPanel(new FlowLayout(FlowLayout.CENTER));

    clientFn1 = new JPanel(new GridLayout(6,1,1,1));
    clientFn1.setBorder(new TitledBorder(new LineBorder(Color.BLACK, 1), "Client details"));

    nameFn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    surnameFn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    idNoFn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    genderFn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));

    contractefn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    personalTrainerOptionFn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));

    membershipFn1 = new JPanel(new GridLayout(2,1,1,1));
    membershipFn1.setBorder(new TitledBorder(new LineBorder(Color.BLACK, 1), "Contract options"));

    commensFn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    btnafn1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
    headingClientCombinedFn1 = new JPanel(new BorderLayout());
    membershipCommentsCombinedFn1 = new JPanel(new BorderLayout());
    mainFn1 = new JPanel(new BorderLayout());

    //create labels
    headingLb1 = new JLabel("Membership Form");
    headingLb1.setFont(new Font(Font.SANS_SERIF, Font.ITALIC + Font.BOLD, 20));
    headingLb1.setForeground(Color.BLUE);
    headingLb1.setBorder(new SoftBevelBorder(SoftBevelBorder.RAISED));

    nameLb1 = new JLabel("Name: ");
    surnameLb1 = new JLabel("Surname: ");
    idNoLb1 = new JLabel("Id no: ");
    genderLb1 = new JLabel("Gender: ");
    contractTypeLb1 = new JLabel("Type of contract: ");
    personalTrainerLb1 = new JLabel("Select the checkbox if you need a personal trainer ");

    //create textfields
    nameTxtFld = new JTextField(10);
    surnameTxtFld = new JTextField(10);
    idNoTxtFld = new JTextField(10);

    //create comboBox
    genderComboBox = new JComboBox();
    genderComboBox.addItem("Male");
    genderComboBox.addItem("Female");

    //create radio buttons
    monthTokonthRadBtn = new JRadioButton("Month-to-month");
    sinkMonthRadBtn = new JRadioButton("Six months");
    annualRadBtn = new JRadioButton("Annual");

    //create check box
    personalTrainerChkEx = new JCheckBox();

    //create button group
    btnGrp = new ButtonGroup();
    btnGrp.add(monthTokonthRadBtn);
    btnGrp.add(sinkMonthRadBtn);
    btnGrp.add(annualRadBtn);

    //create text area
    commentaires = new JTextArea(15,50);
    commentaires.setEditable(false);
    commentaires.setBorder(new TitledBorder(new LineBorder(Color.BLACK, 1), "Member(s) details"));

    scrollableTxtArea = new JScrollPane(commentaires, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
    JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

    //create buttons
    registerBtn = new JButton("REGISTER");
    registerBtn.addActionListener(new RegisterBtnListener());
    searchBtn = new JButton("SEARCH");
    removeBtn = new JButton("REMOVE");
    updateBtn = new JButton("UPDATE");
    displayBtn = new JButton("DISPLAY ALL");
    clearBtn = new JButton("CLEAR");
    clearBtn.addActionListener(new ClearBtnListener());
    exitBtn = new JButton("EXIT");
    exitBtn.addActionListener(new ExitBtnListener());

    //add components to panels
    headingFn1.add(headingLb1); //--> first collective panel
    nameFn1.add(nameLb1);
    nameFn1.add(nameTxtFld);
    surnameFn1.add(surnameLb1);
    surnameFn1.add(surnameTxtFld);
    idNoFn1.add(idNoLb1);
    idNoFn1.add(idNoTxtFld);
    genderFn1.add(genderLb1);
    genderFn1.add(genderComboBox);

    clientFn1.add(nameFn1); //---> second collective panel
    clientFn1.add(surnameFn1);
    clientFn1.add(idNoFn1);
    clientFn1.add(genderFn1);

    headingClientCombinedFn1.add(headingFn1, BorderLayout.NORTH);
    headingClientCombinedFn1.add(clientFn1, BorderLayout.CENTER);

    contractefn1.add(contractTypeLb1);
    contractefn1.add(monthTokonthRadBtn); //---> third collective panel
    contractefn1.add(sinkMonthRadBtn);
    contractefn1.add(annualRadBtn);

    personalTrainerOptionFn1.add(personalTrainerLb1);
    personalTrainerOptionFn1.add(personalTrainerChkEx);

    membershipFn1.add(contractefn1);
    membershipFn1.add(personalTrainerOptionFn1);

    commensFn1.add(scrollableTxtArea); //---> fourth collective panel

    membershipCommentsCombinedFn1.add(membershipFn1, BorderLayout.NORTH);
    membershipCommentsCombinedFn1.add(commensFn1, BorderLayout.CENTER);

    btnafn1.add(registerBtn); //---> fifth collective panel
    btnafn1.add(searchBtn);
    btnafn1.add(updateBtn);
    btnafn1.add(removeBtn);
    btnafn1.add(displayBtn);
    btnafn1.add(clearBtn);
    btnafn1.add(exitBtn);

    mainFn1.add(headingClientCombinedFn1, BorderLayout.NORTH);
    mainFn1.add(membershipCommentsCombinedFn1, BorderLayout.CENTER);
    mainFn1.add(btnafn1, BorderLayout.SOUTH);

    add(mainFn1);

    pack();
    setResizable(false);
    setVisible(true);
}

private class RegisterBtnListener implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent e) {
        //read data
        String name = nameTxtFld.getText();
        String surname = surnameTxtFld.getText();
        String idNo = idNoTxtFld.getText();
        String gender = (String)genderComboBox.getSelectedItem();
        Boolean isPersonalTrainerSelected = personalTrainerChkEx.isSelected();
        String contractType = "Month-to-month";

        if(sinkMonthRadBtn.isSelected()) {
            contractType = "Six months";
        } else {
            if(annualRadBtn.isSelected()) {
                contractType = "Annual";
            }
        }

        //create a member
        Member member = new Member(name, surname, idNo, gender, contractType, isPersonalTrainerSelected);

        //add the member to the list
        members.add(member);

        //add a confirmation message to the text area
        commentaires.setText("The member has been successfully added");
    }
}

private class ClearBtnListener implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent e) {
        //clear the fields
        nameTxtFld.setText("");
        surnameTxtFld.setText("");
        idNoTxtFld.setText("");
        personalTrainerChkEx.setSelected(false);
        btnGrp.clearSelection();
        commentaires.setText("");
        
        //set focus back to the name text field
        nameTxtFld.requestFocus();
    }
}

private class ExitBtnListener implements ActionListener {

    @Override
    public void actionPerformed(ActionEvent e) {
        //exit
        System.exit(0);
    }
 }
}


package za.ac.tut.ui;

import java.awt.FlowLayout;
import static java.lang.Boolean.TRUE;
import javax.swing.JFrame;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 *
 * @author NGWANA
 */
public class CellPhoneFrame extends JFrame {
    
    // creating panels 
    
    private JPanel headingPnl;
    private JPanel enterInformationPnl;
    private JPanel headingEnterinformationCombinedPnl;
    private JPanel southAfricanCelllPhoneNumberPnl;
    private JPanel workTelePhonePnl;
    private JPanel homeTelephoneNumberPnl;
    private JPanel emailPnl;
    private JPanel verifyEmailPnl;
    
    private JPanel residenceInformationPnl;
    private JPanel selectingWeatherPnl;
    private JPanel residanceInfoWeatherCombinePnl;
    private JPanel residancePnl;
    
    private JLabel lastHeadPnl;
    private JPanel indicatingDissabilityPnl;
    private JPanel informationDisabilityCombine;
    private JPanel disabiltyOrImpaintPnl;
    private JPanel mainPnl;
    
    
    // labels 
    
    private JLabel headingLbl;
    private JLabel enterInformationLbl;
    private JLabel southAfricanCelllPhoneNumberLbl;
    private JLabel workTelePhoneLbl;
    private JLabel homeTelephoneNumberLbl;
    private JLabel emailLbl;
    private JLabel verifyEmailLbl;
    
    private JLabel residenceInformationLbl;
    private JLabel selectingWeatherLbl;
    private JLabel residanceLbl;
    
     private JLabel  lastHeadLbl;
     private JLabel indicatingDissabilityLbl;
    private JLabel disabiltyOrImpaintLbl;
   
    
    // text fields 
    
    private JTextField workTelePhoneTxtFld;
    private JTextField homeTelephoneNumberTxtFld;
    private JTextField emailTxtFld;
    private JTextField verifyEmailTxtFld;
    
     // combo box being created 
    
    private JComboBox residanceComboBox;
    private JComboBox southAfricanCelllPhoneNumberComboBox;
    
    // check box being created 
    
    private JCheckBox disabiltyOrImpaintChkBx;
    
    
    
    
    
    
    public CellPhoneFrame(){
    
    setTitle("contact information");
    setSize(550,550);
    
    headingPnl = new JPanel (new FlowLayout(FlowLayout.LEFT));
    enterInformationPnl = new JPanel (new FlowLayout(FlowLayout.LEFT));
    
    southAfricanCelllPhoneNumberPnl = new JPanel (new FlowLayout(FlowLayout.CENTER));
    workTelePhonePnl= new JPanel (new FlowLayout(FlowLayout.CENTER));
    homeTelephoneNumberPnl= new JPanel (new FlowLayout(FlowLayout.CENTER));
    emailPnl= new JPanel (new FlowLayout(FlowLayout.CENTER));
     emailPnl= new JPanel (new FlowLayout(FlowLayout.CENTER));
    verifyEmailPnl= new JPanel (new FlowLayout(FlowLayout.CENTER));
    
    residenceInformationPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
    selectingWeatherPnl = new JPanel (new FlowLayout(FlowLayout.LEFT));
    residancePnl = new JPanel  (new FlowLayout(FlowLayout.CENTER));
    
     
    indicatingDissabilityPnl = new JPanel(new FlowLayout(FlowLayout.LEFT));
    disabiltyOrImpaintPnl = new JPanel  (new FlowLayout(FlowLayout.CENTER));
    
    // create labels 
    
    headingLbl = new  JLabel("contact information ");
    enterInformationLbl = new JLabel ("please eneter your information:");
    southAfricanCelllPhoneNumberLbl = new JLabel("do you have a south african cell phone");
    workTelePhoneLbl = new JLabel ("work telephone  number :");
    homeTelephoneNumberLbl = new JLabel("home telephone number:");
    emailLbl = new JLabel("Email:");
    verifyEmailLbl = new JLabel(" Verify email:");
    
     lastHeadLbl = new JLabel("residence information ");
     selectingWeatherLbl = new JLabel("plase select weather you want to apply for residence ");
     disabiltyOrImpaintLbl = new JLabel("do you hsve a dissability or impaiment");
    
     // create check box 
     
     disabiltyOrImpaintChkBx = new JCheckBox();
    
    
    // create text fields 
    
    workTelePhoneTxtFld = new JTextField(20);
    homeTelephoneNumberTxtFld= new JTextField(20);
    emailTxtFld = new JTextField(20);
    verifyEmailTxtFld = new JTextField(20);
    
    
    // create combo box 
    southAfricanCelllPhoneNumberComboBox = new JComboBox();
    southAfricanCelllPhoneNumberComboBox.addItem("yes");
     southAfricanCelllPhoneNumberComboBox.addItem("no");
     
    residanceComboBox = new JComboBox();
    residanceComboBox.addItem("yes");
    residanceComboBox.addItem("yes");
    
    // adding components to pannel  linking the pnl and label 
    
   headingPnl.add(headingLbl);
   enterInformationPnl.add(enterInformationLbl);
   
   southAfricanCelllPhoneNumberPnl.add(southAfricanCelllPhoneNumberLbl);
   southAfricanCelllPhoneNumberPnl.add(southAfricanCelllPhoneNumberComboBox);
   
   workTelePhonePnl.add(workTelePhoneLbl);
   homeTelephoneNumberPnl.add(homeTelephoneNumberLbl);
   emailPnl.add(emailLbl);
   verifyEmailPnl.add(verifyEmailLbl);
   
   residenceInformationPnl.add(residenceInformationLbl);
   selectingWeatherPnl.add(selectingWeatherLbl);
    
   residancePnl.add(residanceLbl);
   residancePnl.add(residanceComboBox);
   
   lastHeadPnl.add(lastHeadLbl);
   indicatingDissabilityPnl.add(indicatingDissabilityLbl);
   
   disabiltyOrImpaintPnl.add(disabiltyOrImpaintLbl);
   disabiltyOrImpaintPnl.add(disabiltyOrImpaintChkBx);
   
   pack();
   setVisible(TRUE);
   
    
    }
    
}

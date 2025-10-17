// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package com.fitsmart.main;

import com.fitsmart.ui.BMICalculatorPanel;
import com.fitsmart.ui.DietPlanPanel;
import com.fitsmart.ui.GymAccessoriesPanel;
import com.fitsmart.ui.HomePanel;
import com.fitsmart.ui.LoginPanel;
import com.fitsmart.ui.SignupPanel;
import com.fitsmart.ui.WorkoutPlannerPanel;
import java.awt.CardLayout;
import java.awt.Component;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class FitSmartApp extends JFrame {
   public CardLayout cardLayout;
   public JPanel mainPanel;

   public FitSmartApp() {
      this.setTitle("FitSmart Gym App \ud83c\udfcb️\u200d♂️");
      this.setSize(1200, 800);
      this.setDefaultCloseOperation(3);
      this.setLocationRelativeTo((Component)null);
      this.setResizable(true);
      this.cardLayout = new CardLayout();
      this.mainPanel = new JPanel(this.cardLayout);
      LoginPanel var1 = new LoginPanel(this.mainPanel, this.cardLayout);
      SignupPanel var2 = new SignupPanel(this.mainPanel, this.cardLayout);
      HomePanel var3 = new HomePanel(this.mainPanel, this.cardLayout);
      WorkoutPlannerPanel var4 = new WorkoutPlannerPanel(this.mainPanel, this.cardLayout);
      DietPlanPanel var5 = new DietPlanPanel(this.mainPanel, this.cardLayout);
      GymAccessoriesPanel var6 = new GymAccessoriesPanel(this.mainPanel, this.cardLayout);
      BMICalculatorPanel var7 = new BMICalculatorPanel(this.mainPanel, this.cardLayout);
      this.mainPanel.add(var1, "login");
      this.mainPanel.add(var2, "signup");
      this.mainPanel.add(var3, "home");
      this.mainPanel.add(var4, "workout");
      this.mainPanel.add(var5, "diet");
      this.mainPanel.add(var6, "accessories");
      this.mainPanel.add(var7, "bmi");
      this.add(this.mainPanel);
      this.setVisible(true);
   }

   public static void main(String[] var0) {
      SwingUtilities.invokeLater(FitSmartApp::new);
   }
}

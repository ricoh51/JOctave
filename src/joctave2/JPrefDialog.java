/* * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * *
 Copyright (C) 2008-2013  Marchand Eric <ricoh51@free.fr>
    
 This file is part of JOctave2.

 Freegressi is free software: you can redistribute it and/or modify
 it under the terms of the GNU General Public License as published by
 the Free Software Foundation, either version 3 of the License, or
 (at your option) any later version.

 Freegressi is distributed in the hope that it will be useful,
 but WITHOUT ANY WARRANTY; without even the implied warranty of
 MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 GNU General Public License for more details.

 You should have received a copy of the GNU General Public License
 along with Freegressi.  If not, see <http://www.gnu.org/licenses/>.

 * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * * */
package joctave2;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class JPrefDialog extends javax.swing.JDialog implements ActionListener{
  private boolean ok = false;
  private Preferences pref = new Preferences(false);
  private final Preferences defaults = new Preferences(true);
  private JPanelOctavePref jpop;
  private JPanelEditorPref jpep;

  public JPrefDialog(java.awt.Frame parent, Preferences pref) {
    super(parent, true);
    initComponents();
    setTitle("Configure all");
    setDefaultCloseOperation(javax.swing.WindowConstants.HIDE_ON_CLOSE);
    setLocationRelativeTo(null);
    pref.cloneInto(this.pref);   
    init();
  }

  private void init(){
    jbOk.setIcon(new javax.swing.ImageIcon(getClass().getResource(
            "/img/Crystal_Clear_app_clean-24.png")));
    jbOk.addActionListener(this);
    jbCancel.setIcon(new javax.swing.ImageIcon(getClass().getResource(
            "/img/Crystal_Clear_action_button_cancel-24.png")));
    jbCancel.addActionListener(this); 
    jpop = new JPanelOctavePref();
    jTabbedPane1.addTab("Octave", jpop);
    jpep = new JPanelEditorPref();
    jTabbedPane1.addTab("Editor", jpep);
    setControls(pref);
  }
  private void setControls(Preferences p){
    jpop.setControls(p);
    jpep.setControls(p);
  }
  
  public Preferences getPreferences(){
    //Preferences p = new Preferences(ok);
    jpop.fillPref(pref);
    jpep.fillPref(pref);
    return pref;
  }
  /**
   *
   * @return true si le dialog s'est terminé avec Ok false sinon
   */
  public boolean isOk() {
    return ok;
  }    
    
  @Override
  public void actionPerformed(ActionEvent e) {
    if (e.getSource().equals(jbOk)) {
      ok = true;
    }
    setVisible(false);    
  }
  

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jbOk = new javax.swing.JButton();
        jbCancel = new javax.swing.JButton();
        bRestore = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jbOk.setText("Ok");

        jbCancel.setText("Cancel");

        bRestore.setText("Restore defaults");
        bRestore.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bRestoreActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 425, Short.MAX_VALUE)
                        .addComponent(jbCancel, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jbOk, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(bRestore, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(bRestore)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbOk)
                    .addComponent(jbCancel))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 456, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

  private void bRestoreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bRestoreActionPerformed
    setControls(defaults);
  }//GEN-LAST:event_bRestoreActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bRestore;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JButton jbCancel;
    private javax.swing.JButton jbOk;
    // End of variables declaration//GEN-END:variables

}

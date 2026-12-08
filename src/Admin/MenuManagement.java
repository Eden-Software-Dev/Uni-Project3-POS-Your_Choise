//Save Button completed
package Admin;

import Connection_model.MySQL;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Vector;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Data_Model.Ingredient;

/**
 *
 * @author SHANGZ
 */
public class MenuManagement extends javax.swing.JPanel {

    private HashMap<String, String> categoryMap = new HashMap<>();
    private HashMap<String, Ingredient> ingredientMap = new HashMap<>();

    private String menuItemId = null;
    private String itemId;
    private String price;
    private String units;

    public MenuManagement() {
        initComponents();
        close();
        loadCategory();
        loadItem();
    }

    public void load() {
        loadCategory();
    }

    private void start() {
        jButton5.setEnabled(true);
        jFormattedTextField3.setEnabled(true);
        jFormattedTextField3.setEditable(false);
        jFormattedTextField2.setEnabled(true);
        jButton3.setEnabled(true);
        jButton6.setEnabled(true);
        jButton7.setEnabled(true);
        jButton8.setEnabled(true);
        jTable2.setEnabled(true);
    }

    private void close() {
        jTextField2.setEditable(false);
        jButton5.setEnabled(false);
        jFormattedTextField3.setEnabled(false);
        jFormattedTextField2.setEnabled(false);
        jButton3.setEnabled(false);
        jButton6.setEnabled(false);
        jButton7.setEnabled(false);
        jButton8.setEnabled(false);
        jTable2.setEnabled(false);
        jTable2.clearSelection();
    }

    public void setIngredient(String name, String Id, String price, String units) {
        this.jTextField2.setText(name);
        this.itemId = Id;
        this.price = price;
        this.units = units;
    }

    public void loadCategory() {

        try {
            ResultSet resultSet = MySQL.execute("SELECT * FROM `category`");

            Vector<String> vector = new Vector<>();
            vector.add("Select");

            while (resultSet.next()) {
                vector.add(resultSet.getString("category_name"));
                categoryMap.put(resultSet.getString("category_name"), resultSet.getString("category_id"));
            }

            DefaultComboBoxModel model = new DefaultComboBoxModel(vector);
            jComboBox1.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadItem() {

        try {

            ResultSet resultSet = MySQL.execute("SELECT * FROM `menu` INNER JOIN `category` ON "
                    + "`menu`.`category_id`=`category`.`category_id`");
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);
            while (resultSet.next()) {
                Vector<String> vector = new Vector<>();
                vector.add(resultSet.getString("id"));
                vector.add(resultSet.getString("item_name"));
                vector.add(resultSet.getString("category_name"));
                model.addRow(vector);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Not in use
    private void loadIngredients(String itemId) {

        try {

            ResultSet resultSet = MySQL.execute("SELECT * FROM `ingredient` INNER JOIN `menu` ON "
                    + "`ingredient`.`menu_id`=`menu`.`id` INNER JOIN `stock` ON "
                    + "`ingredient`.`stock_id`=`stock`.`stock_id` INNER JOIN `stock` ON  WHERE `menu_id`='" + itemId + "' ");
            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);
            while (resultSet.next()) {
                Vector<String> vector = new Vector<>();
                vector.add(resultSet.getString("ingredient"));
                vector.add(resultSet.getString("units"));
                vector.add(resultSet.getString("price"));
                model.addRow(vector);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jComboBox1 = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jTextField2 = new javax.swing.JTextField();
        jFormattedTextField2 = new javax.swing.JFormattedTextField();
        jFormattedTextField3 = new javax.swing.JFormattedTextField();
        jButton3 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jButton8 = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jButton7 = new javax.swing.JButton();

        setMinimumSize(new java.awt.Dimension(1079, 637));

        jPanel1.setPreferredSize(new java.awt.Dimension(1067, 615));

        jLabel2.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel2.setText("Name");

        jLabel4.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel4.setText("Add Item");

        jLabel5.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel5.setText("Add Ingredients");

        jTextField1.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jTextField1.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jComboBox1.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel6.setText("Category");

        jLabel7.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel7.setText("Ingredient");

        jLabel8.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel8.setText("Units");

        jLabel9.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jLabel9.setText("Price");

        jTextField2.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jTextField2.setHorizontalAlignment(javax.swing.JTextField.CENTER);

        jFormattedTextField2.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0.00"))));
        jFormattedTextField2.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jFormattedTextField2.setText("0");
        jFormattedTextField2.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jFormattedTextField2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                jFormattedTextField2KeyReleased(evt);
            }
        });

        jFormattedTextField3.setFormatterFactory(new javax.swing.text.DefaultFormatterFactory(new javax.swing.text.NumberFormatter(new java.text.DecimalFormat("#0.00"))));
        jFormattedTextField3.setHorizontalAlignment(javax.swing.JTextField.RIGHT);
        jFormattedTextField3.setText("0");
        jFormattedTextField3.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N

        jButton3.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jButton3.setText("Add");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton5.setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N
        jButton5.setText("Select");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jButton6.setText("Update");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jButton2.setText("Update");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jButton4.setText("Clear");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton10.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jButton10.setText("+");
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jButton1.setText("Add");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Poppins", 3, 24)); // NOI18N
        jLabel3.setText("Menu Management");

        jButton8.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jButton8.setText("Cancel");
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });

        jLabel10.setFont(new java.awt.Font("Poppins", 1, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 102, 0));
        jLabel10.setText("......");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel10)
                        .addGap(253, 253, 253))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, 157, Short.MAX_VALUE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel6)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jComboBox1, 0, 139, Short.MAX_VALUE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jButton10)))
                                .addGap(96, 96, 96))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton4)
                                .addGap(73, 73, 73)))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton8))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel7)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jTextField2)
                                                .addGap(1, 1, 1))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jFormattedTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 155, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(0, 0, Short.MAX_VALUE)))
                                        .addGap(247, 247, 247))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                        .addGap(164, 164, 164)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jButton3)
                                                .addGap(32, 32, 32)
                                                .addComponent(jButton6))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jButton5)
                                                .addGap(18, 18, 18)
                                                .addComponent(jLabel9)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jFormattedTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)))))))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jLabel10))
                .addGap(19, 19, 19)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jButton8))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel9)
                    .addComponent(jFormattedTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton10)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton5))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jFormattedTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton6)
                    .addComponent(jButton3)
                    .addComponent(jButton2)
                    .addComponent(jButton1)
                    .addComponent(jButton4))
                .addContainerGap())
        );

        jTable1.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Item", "Category"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable1.getTableHeader().setReorderingAllowed(false);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        jTable2.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Ingredient", "Units", "Price"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTable2.getTableHeader().setReorderingAllowed(false);
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTable2MouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(jTable2);

        jButton7.setFont(new java.awt.Font("Poppins", 1, 14)); // NOI18N
        jButton7.setText("Save");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 508, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 509, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton7, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(125, 125, 125))))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                        .addGap(28, 28, 28)
                        .addComponent(jButton7))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 418, Short.MAX_VALUE))
                .addGap(21, 21, 21))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 1079, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (!jTextField2.getText().isBlank()) {
            if (ingredientMap == null) {
                ingredientMap = new HashMap();
            }
            if (menuItemId == null) {
                JOptionPane.showMessageDialog(this, "Please Select Menu Item", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {
                String name = jTextField2.getText();
                String price = jFormattedTextField3.getText();
                String units = jFormattedTextField2.getText();

                if (ingredientMap.get(itemId) == null) {

                    Ingredient ingredient = new Ingredient();
                    ingredient.setIngredientId(itemId);
                    ingredient.setIngredientName(name);
                    ingredient.setPrice(price);
                    ingredient.setUnits(units);
                    ingredient.setwPrice(this.price);
                    ingredient.setwUnits(this.units);

                    ingredientMap.put(itemId, ingredient);

                    DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
                    model.setRowCount(0);
                    for (Ingredient ingredient2 : ingredientMap.values()) {
                        Vector<String> vector = new Vector<>();
                        vector.add(ingredient2.getIngredientId());
                        vector.add(ingredient2.getIngredientName());
                        vector.add(ingredient2.getUnits());
                        vector.add(ingredient2.getPrice());

                        model.addRow(vector);
                    }
                    JOptionPane.showMessageDialog(this, "Ingredient Added", "Info", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "This Ingredient already Added", "Warning", JOptionPane.WARNING_MESSAGE);
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select Ingredient to Add", "Warning", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        int row = jTable1.getSelectedRow();
        if (jTable1.getSelectedRowCount() == 1) {
            if (jTable1.getValueAt(row, 0) == menuItemId) {
                JOptionPane.showMessageDialog(this, "Can't Update Item while Adding Ingredients!", "Warning", JOptionPane.WARNING_MESSAGE);
            } else {
                start();
                String itemName = jTextField1.getText();
                String category = String.valueOf(jComboBox1.getSelectedItem());

                if (itemName.isBlank()) {
                    JOptionPane.showMessageDialog(this, "Please Enter Item Name", "Warning", JOptionPane.WARNING_MESSAGE);
                } else if (category.equals("Select")) {
                    JOptionPane.showMessageDialog(this, "Please Select a Category", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    try {

                        ResultSet resultSet = MySQL.execute("SELECT * FROM `menu` INNER JOIN `category` ON"
                                + " `menu`.`category_id`=`category`.`category_id` WHERE `item_name`='" + itemName + "'");
                        Boolean canUpdate = false;

                        if (resultSet.next()) {
                            if (resultSet.getString("item_name").equals(itemName) && resultSet.getString("category.category_name").equals(category)) {

                                JOptionPane.showMessageDialog(this, "This Item already in the Menu", "Warning", JOptionPane.WARNING_MESSAGE);

                            } else if (resultSet.getString("item_name").equals(itemName) && !resultSet.getString("category.category_name").equals(category)) {

                                JOptionPane.showMessageDialog(this, "This Item already in the Menu", "Warning", JOptionPane.WARNING_MESSAGE);
                            } else {
                                canUpdate = true;
                            }
                        } else {
                            canUpdate = true;
                        }

                        if (canUpdate) {
                            System.out.println(categoryMap.get(category));
                            MySQL.execute("UPDATE `menu` SET `item_name`='" + itemName + "', `category_id`='" + categoryMap.get(category) + "' "
                                    + "WHERE `id`='" + String.valueOf(jTable1.getValueAt(row, 0)) + "' ");

                            loadItem();
                            reset();
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please Select a Item to Update", "Warning", JOptionPane.WARNING_MESSAGE);
        }

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        reset();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        new Category_Management(this).setVisible(true);
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String itemName = jTextField1.getText();
        String category = String.valueOf(jComboBox1.getSelectedItem());

        if (itemName.isBlank()) {
            JOptionPane.showMessageDialog(this, "Please Enter Item Name", "Warning", JOptionPane.WARNING_MESSAGE);
        } else if (category.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please Select a Category", "Warning", JOptionPane.WARNING_MESSAGE);
        } else {
            try {

                ResultSet resultSet = MySQL.execute("SELECT * FROM `menu` WHERE `item_name`='" + itemName + "'");

                if (resultSet.next()) {
                    JOptionPane.showMessageDialog(this, "This Item already in the Menu", "Warning", JOptionPane.WARNING_MESSAGE);
                } else {
                    System.out.println(categoryMap.get(category));
                    MySQL.execute("INSERT INTO `menu` (`item_name`,`price`,`status_id`,`category_id`) VALUES ('" + itemName + "','0','1','" + categoryMap.get(category) + "')");

                    loadItem();
                    reset();
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jTable1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseClicked
        int row = jTable1.getSelectedRow();
        if (evt.getClickCount() == 1) {
            jTextField1.setText(String.valueOf(jTable1.getValueAt(row, 1)));
            jComboBox1.setSelectedItem(String.valueOf(jTable1.getValueAt(row, 2)));
            jButton1.setEnabled(false);

        } else if (evt.getClickCount() == 2) {
            if (ingredientMap != null) {

                if (ingredientMap.size() != 0) {
                    if (JOptionPane.showConfirmDialog(null, "All Unsaved Ingredients will be Discard!", "WARNING", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                        ingredientClear();
                        menuItemId = String.valueOf(jTable1.getValueAt(row, 0));
                        jLabel10.setText(String.valueOf(jTable1.getValueAt(row, 1)));
                        start();
                    }
                } else {
                    menuItemId = String.valueOf(jTable1.getValueAt(row, 0));
                    jLabel10.setText(String.valueOf(jTable1.getValueAt(row, 1)));
                    start();
                    jButton5.grabFocus();
                }

            } else {
                menuItemId = String.valueOf(jTable1.getValueAt(row, 0));
                jLabel10.setText(String.valueOf(jTable1.getValueAt(row, 1)));
                start();
                jButton5.grabFocus();
            }
            try {
                ResultSet resultSet = MySQL.execute("SELECT * FROM `ingredient` INNER JOIN `stock` ON "
                        + "`ingredient`.`stock_id`=`stock`.`stock_id` INNER JOIN `product` ON "
                        + "`stock`.`product_id`=`product`.`id` "
                        + "WHERE `ingredient`.`menu_id`='" + String.valueOf(jTable1.getValueAt(row, 0)) + "'");
                if (ingredientMap == null) {
                    ingredientMap = new HashMap<>();
                }

                DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
                model.setRowCount(0);
                while (resultSet.next()) {

                    String id = resultSet.getString("ingredient.stock_id");
                    Ingredient ingredient = new Ingredient();
                    ingredient.setIngredientId(id);
                    ingredient.setTableId(resultSet.getString("ingredient.id"));
                    ingredient.setIngredientName(resultSet.getString("product.product_name"));
                    ingredient.setPrice(resultSet.getString("ingredient.price"));
                    ingredient.setUnits(resultSet.getString("ingredient.units"));
                    ingredient.setwPrice(resultSet.getString("stock.selling_price"));
                    ingredient.setwUnits(resultSet.getString("stock.units"));
                    ingredient.setIsUpdated(true);
                    ingredientMap.put(id, ingredient);

                    Vector<String> vector = new Vector<>();
                    vector.add(id);
                    vector.add(resultSet.getString("product.product_name"));
                    vector.add(resultSet.getString("ingredient.units"));
                    vector.add(resultSet.getString("ingredient.price"));
                    model.addRow(vector);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_jTable1MouseClicked

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        new IngredientView(this).setVisible(true);
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jFormattedTextField2KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jFormattedTextField2KeyReleased
        if (!jTextField2.getText().isEmpty()) {
            Double unitPrice = (Double.parseDouble(price) / Double.parseDouble(units)) * Double.parseDouble(jFormattedTextField2.getText());
            jFormattedTextField3.setText(String.valueOf(unitPrice));
        }
    }//GEN-LAST:event_jFormattedTextField2KeyReleased

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        if (ingredientMap.size() != 0 && ingredientMap != null) {
            try {
                double price = 0;
                for (Ingredient ingredient : ingredientMap.values()) {
                    if (ingredient.isUpdated()) {
                        MySQL.execute("UPDATE `ingredient` SET `ingredient`.`stock_id`='" + ingredient.getIngredientId()+ "',`units`='" + ingredient.getUnits() + "',"
                                + "`price`='" + ingredient.getPrice() + "' "
                                + "WHERE `id`='" + ingredient.getTableId()+ "' ");
                        price += Double.parseDouble(ingredient.getPrice());
                    } else {
                        MySQL.execute("INSERT INTO `ingredient` (`id`,`stock_id`,`units`,`price`) "
                                + "VALUES ('" + ingredient.getIngredientId() + "','" + ingredient.getIngredientId() + "','" + ingredient.getUnits() + "','" + ingredient.getPrice() + "')");
                        price += Double.parseDouble(ingredient.getPrice());
                    }
                }

                MySQL.execute("UPDATE `menu` SET `price`='" + price + "' WHERE `id`='" + menuItemId + "' ");
                JOptionPane.showMessageDialog(this, "Ingredients saved.", "Confirmation", JOptionPane.INFORMATION_MESSAGE);
                ingredientClear();
                close();
            } catch (Exception ex) {
                ex.printStackTrace();
            }

        }
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        if (JOptionPane.showConfirmDialog(null, "All Unsaved Ingredients will be Discard!", "WARNING", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            ingredientMap = null;
            close();
            ingredientClear();
        }
    }//GEN-LAST:event_jButton8ActionPerformed

    //Change || Remove Ingredient
    private void jTable2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable2MouseClicked
        int row = jTable2.getSelectedRow();
        if (evt.getClickCount() == 1) {
            this.itemId = String.valueOf(jTable2.getValueAt(row, 0));
            jTextField2.setText(String.valueOf(jTable2.getValueAt(row, 1)));
            jFormattedTextField2.setText(String.valueOf(jTable2.getValueAt(row, 2)));
            jFormattedTextField3.setText(String.valueOf(jTable2.getValueAt(row, 3)));
            this.units = ingredientMap.get(this.itemId).getUnits();
            this.price = ingredientMap.get(this.itemId).getPrice();
            jButton3.setEnabled(false);
        }
    }//GEN-LAST:event_jTable2MouseClicked

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        if (itemId != null) {
            if (ingredientMap.get(this.itemId) != null) {

                String name = jTextField2.getText();
                String price = jFormattedTextField3.getText();
                String units = jFormattedTextField2.getText();

                Ingredient ingredient = new Ingredient();
                ingredient.setIngredientId(itemId);
                ingredient.setwPrice(this.price);
                ingredient.setPrice(price);
                ingredient.setwUnits(this.units);
                ingredient.setUnits(units);
                if (!ingredient.isUpdated()) {
                    ingredient.setIsUpdated(true);
                }

                ingredientMap.put(this.itemId, ingredient);

                DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
                model.setRowCount(0);
                for (Ingredient ingredient2 : ingredientMap.values()) {
                    Vector<String> vector = new Vector<>();
                    vector.add(ingredient2.getIngredientId());
                    vector.add(ingredient2.getIngredientName());
                    vector.add(ingredient2.getUnits());
                    vector.add(ingredient2.getPrice());

                    model.addRow(vector);
                }
                jTextField2.setText("");
                jFormattedTextField2.setText("0");
                jFormattedTextField3.setText("0");
                itemId = null;

                JOptionPane.showMessageDialog(this, "Ingredient Updated", "Info", JOptionPane.INFORMATION_MESSAGE);
                jButton3.setEnabled(true);
                jTable2.clearSelection();
            } else {
                JOptionPane.showMessageDialog(this, "Can't Update, This Ingredient didn't added", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Select Ingredient to Update", "Warning", JOptionPane.WARNING_MESSAGE);
        }

    }//GEN-LAST:event_jButton6ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JFormattedTextField jFormattedTextField2;
    private javax.swing.JFormattedTextField jFormattedTextField3;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    // End of variables declaration//GEN-END:variables

    private void reset() {
        jTextField1.setText("");
        jComboBox1.setSelectedIndex(0);
        jButton1.setEnabled(true);

    }

    private void ingredientClear() {
        jTextField2.setText("");
        jFormattedTextField2.setText("0");
        jFormattedTextField3.setText("0");
        jLabel10.setText("......");
        menuItemId = null;
        ingredientMap = null;
        DefaultTableModel model = (DefaultTableModel) jTable2.getModel();
        model.setRowCount(0);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Latihan;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author ejuna
 */
public class Latihan2 extends JFrame {

    private JDesktopPane desktopPane;

    private JInternalFrame frmBarang;
    private JInternalFrame frmCustomer;
    private JInternalFrame frmUserAccount;

    private JPanel pnlBarang;

    private JMenuBar menuBar = new JMenuBar();
    private JMenu menuMaster = new JMenu("Master Data");
    private JMenu menuTransaksi = new JMenu("Transaksi");

    private JMenuItem menuBarang = new JMenuItem("Barang");
    private JMenuItem menuCustomer = new JMenuItem("Customer");
    private JMenuItem menuUserAccount = new JMenuItem("User Account");
    private JMenuItem menuPenjualan = new JMenuItem("Penjualan");
    private JMenuItem menuPembelian = new JMenuItem("Pembelian");
    private JMenuItem menuExit = new JMenuItem("Exit");

    private JLabel lblKode = new JLabel("Kode Barang");
    private JTextField txtKode = new JTextField();

    private JLabel lblNama = new JLabel("Nama Barang");
    private JTextField txtNama = new JTextField();

    private JLabel lblHarga = new JLabel("Harga Barang");
    private JTextField txtHarga = new JTextField();

    private JButton btnSave = new JButton("Save");
    private JButton btnCancel = new JButton("Cancel");

    public Latihan2() {
        setTitle("Aplikasi Toko");
        setSize(650, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Desktop Pane
        desktopPane = new JDesktopPane();
        desktopPane.setLayout(null);
        setContentPane(desktopPane);

        // Menu
        menuMaster.add(menuBarang);
        menuMaster.add(menuCustomer);
        menuMaster.addSeparator();
        menuMaster.add(menuUserAccount);

        menuTransaksi.add(menuPenjualan);
        menuTransaksi.add(menuPembelian);

        menuBar.add(menuMaster);
        menuBar.add(menuTransaksi);
        menuBar.add(menuExit);

        setJMenuBar(menuBar);

        // Event Menu
        MenuHandler handler = new MenuHandler();
        menuBarang.addActionListener(handler);
        menuCustomer.addActionListener(handler);
        menuUserAccount.addActionListener(handler);
        menuExit.addActionListener(handler);

        // Form Barang
        frmBarang = new JInternalFrame("Master Data Barang", true, true, true, true);
        frmBarang.setLayout(null);

        pnlBarang = new JPanel(null);

        lblKode.setBounds(30, 20, 100, 25);
        txtKode.setBounds(140, 20, 120, 25);

        lblNama.setBounds(30, 60, 100, 25);
        txtNama.setBounds(140, 60, 180, 25);

        lblHarga.setBounds(30, 100, 100, 25);
        txtHarga.setBounds(140, 100, 120, 25);

        btnSave.setBounds(80, 150, 80, 25);
        btnCancel.setBounds(180, 150, 80, 25);

        pnlBarang.add(lblKode);
        pnlBarang.add(txtKode);
        pnlBarang.add(lblNama);
        pnlBarang.add(txtNama);
        pnlBarang.add(lblHarga);
        pnlBarang.add(txtHarga);
        pnlBarang.add(btnSave);
        pnlBarang.add(btnCancel);

        frmBarang.add(pnlBarang);
        frmBarang.setBounds(10, 10, 400, 250);

        // Internal Frame lain
        frmCustomer = new JInternalFrame("Master Data Customer", true, true, true, true);
        frmCustomer.setBounds(30, 30, 400, 250);

        frmUserAccount = new JInternalFrame("Master Data User Account", true, true, true, true);
        frmUserAccount.setBounds(50, 50, 400, 250);

        desktopPane.add(frmBarang);
        desktopPane.add(frmCustomer);
        desktopPane.add(frmUserAccount);

        // Event tombol
        btnSave.addActionListener(new TombolHandler());
        btnCancel.addActionListener(new TombolHandler());

        setVisible(true);
    }

    // Handler Menu
    private class MenuHandler implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            Object src = e.getSource();

            if (src == menuBarang) {
                frmBarang.setVisible(true);
            } else if (src == menuCustomer) {
                frmCustomer.setVisible(true);
            } else if (src == menuUserAccount) {
                frmUserAccount.setVisible(true);
            } else if (src == menuExit) {
                dispose();
            }
        }
    }

    // Handler Tombol
    private class TombolHandler implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            Object src = e.getSource();

            if (src == btnSave) {
                JOptionPane.showMessageDialog(null, "Data disimpan!");
                frmBarang.setVisible(false);
            } else if (src == btnCancel) {
                JOptionPane.showMessageDialog(null, "Dibatalkan!");
                frmBarang.setVisible(false);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Latihan2());
    }
}


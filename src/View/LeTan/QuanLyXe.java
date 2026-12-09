package View.LeTan;

import DAO.Xe_DAO;
import Entity.Xe;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class QuanLyXe extends JFrame {

    private JTextField txtTimKiem;
    private JLabel lblTongSoXe;
    private JTable tblXe;
    private DefaultTableModel modelXe;
    private JButton btnLamMoi;
    private JButton btnQuayLai;

    private final Xe_DAO xeDAO = new Xe_DAO();

    public QuanLyXe() {
        setTitle("QUẢN LÝ DANH SÁCH XE");
        setSize(950, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        buildUI();
        taiDuLieu("");
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 245));

        JPanel pNorth = new JPanel(new BorderLayout(10, 10));
        pNorth.setBackground(new Color(245, 245, 245));
        pNorth.setBorder(new EmptyBorder(15, 20, 5, 20));

        JLabel lblTieuDe = new JLabel("QUẢN LÝ DANH SÁCH XE TRONG HỆ THỐNG", SwingConstants.CENTER);
        lblTieuDe.setFont(new Font("Arial", Font.BOLD, 20));
        lblTieuDe.setForeground(new Color(44, 62, 80));

        JPanel pCongCu = new JPanel(new BorderLayout(10, 0));
        pCongCu.setBackground(new Color(245, 245, 245));

        JPanel pTim = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        pTim.setBackground(new Color(245, 245, 245));
        pTim.add(new JLabel("Tìm kiếm (Biển số / Hãng / Dòng / Chủ xe / SĐT):"));
        txtTimKiem = new JTextField(22);
        txtTimKiem.setPreferredSize(new Dimension(240, 30));
        pTim.add(txtTimKiem);

        lblTongSoXe = new JLabel("Tổng số xe hiện có: 0 xe");
        lblTongSoXe.setFont(new Font("Arial", Font.BOLD, 14));
        lblTongSoXe.setForeground(new Color(41, 128, 185));

        pCongCu.add(pTim, BorderLayout.WEST);
        pCongCu.add(lblTongSoXe, BorderLayout.EAST);

        pNorth.add(lblTieuDe, BorderLayout.NORTH);
        pNorth.add(pCongCu, BorderLayout.SOUTH);
        add(pNorth, BorderLayout.NORTH);

        String[] cols = {"Biển Số Xe", "Hãng Xe", "Dòng Xe", "Năm SX", "Mã KH", "Tên Chủ Xe", "Số Điện Thoại"};
        modelXe = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblXe = new JTable(modelXe);
        tblXe.setRowHeight(26);
        tblXe.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        tblXe.getTableHeader().setBackground(new Color(52, 152, 219));
        tblXe.getTableHeader().setForeground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(tblXe);
        JPanel pCenter = new JPanel(new BorderLayout());
        pCenter.setBackground(new Color(245, 245, 245));
        pCenter.setBorder(new EmptyBorder(0, 20, 0, 20));
        pCenter.add(scroll, BorderLayout.CENTER);
        add(pCenter, BorderLayout.CENTER);

        JPanel pSouth = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 12));
        pSouth.setBackground(new Color(245, 245, 245));
        pSouth.setBorder(new EmptyBorder(0, 20, 5, 15));

        btnLamMoi = new JButton("Làm Mới");
        btnLamMoi.setPreferredSize(new Dimension(110, 34));
        btnLamMoi.setBackground(new Color(52, 152, 219));
        btnLamMoi.setForeground(Color.WHITE);
        btnLamMoi.setFocusPainted(false);

        btnQuayLai = new JButton("Quay Lại");
        btnQuayLai.setPreferredSize(new Dimension(110, 34));
        btnQuayLai.setBackground(new Color(149, 165, 166));
        btnQuayLai.setForeground(Color.WHITE);
        btnQuayLai.setFocusPainted(false);

        pSouth.add(btnLamMoi);
        pSouth.add(btnQuayLai);
        add(pSouth, BorderLayout.SOUTH);

        txtTimKiem.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                taiDuLieu(txtTimKiem.getText());
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                taiDuLieu(txtTimKiem.getText());
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                taiDuLieu(txtTimKiem.getText());
            }
        });

        btnLamMoi.addActionListener(e -> {
            txtTimKiem.setText("");
            taiDuLieu("");
        });

        btnQuayLai.addActionListener(e -> dispose());
    }

    private void taiDuLieu(String tuKhoa) {
        try {
            List<Xe> ds = (tuKhoa == null || tuKhoa.trim().isEmpty())
                    ? xeDAO.getAllXe()
                    : xeDAO.timKiemXe(tuKhoa);

            modelXe.setRowCount(0);
            for (Xe xe : ds) {
                String tenDong = (xe.getDongXe() != null) ? xe.getDongXe().getTenDongXe() : "";
                String tenHang = (xe.getDongXe() != null && xe.getDongXe().getHangXe() != null)
                        ? xe.getDongXe().getHangXe().getTenHangXe() : "";
                String maKH = (xe.getKhachHang() != null) ? xe.getKhachHang().getMaKhachHang() : "";
                String tenKH = (xe.getKhachHang() != null && xe.getKhachHang().getHoTen() != null)
                        ? xe.getKhachHang().getHoTen() : "";
                String sdt = (xe.getKhachHang() != null && xe.getKhachHang().getSoDienThoai() != null)
                        ? xe.getKhachHang().getSoDienThoai() : "";

                modelXe.addRow(new Object[]{
                        xe.getBienSo(),
                        tenHang,
                        tenDong,
                        xe.getNamSanXuat(),
                        maKH,
                        tenKH,
                        sdt
                });
            }
            lblTongSoXe.setText("Tổng số xe hiện có: " + ds.size() + " xe");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Lỗi tải danh sách xe: " + e.getMessage(),
                    "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuanLyXe().setVisible(true));
    }
}
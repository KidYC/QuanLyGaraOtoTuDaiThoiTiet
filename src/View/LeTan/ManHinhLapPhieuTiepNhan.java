package View.LeTan;

import DAO.PhieuTiepNhan_DAO;
import Entity.LeTan;
import Entity.PhieuTiepNhan;

import javax.swing.*;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ManHinhLapPhieuTiepNhan extends JFrame implements ActionListener {

    private JLabel lblTitle;

    private JTextField txtMaPhieu;
    private JTextField txtNgayTiepNhan;
    private JTextField txtBienSo;
    private JTextField txtTrangThai;
    private JTextArea txtTinhTrangXe;
    private JTextArea txtYeuCauKhach;

    private JButton btnLuuPhieu;
    private JButton btnQuayLai;
    private JButton btnLamMoi;

    private final String maNhanVien;

    public ManHinhLapPhieuTiepNhan() {
        this(null);
    }

    public ManHinhLapPhieuTiepNhan(String maNhanVien) {
        this(maNhanVien, "", "", "", "");
    }

    public ManHinhLapPhieuTiepNhan(String tenKH, String sdt, String bienSo, String loaiXe) {
        this(null, tenKH, sdt, bienSo, loaiXe);
    }

    public ManHinhLapPhieuTiepNhan(String maNhanVien, String tenKH, String sdt, String bienSo, String loaiXe) {
        this.maNhanVien = (maNhanVien != null && !maNhanVien.trim().isEmpty()
                && !maNhanVien.trim().equalsIgnoreCase("admin"))
                ? maNhanVien.trim() : null;

        setTitle("LẬP PHIẾU TIẾP NHẬN XE");
        setSize(850, 600);
        setLocationRelativeTo(null);
        setResizable(false);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        buildUI();

        if (bienSo != null && !bienSo.trim().isEmpty()) {
            txtBienSo.setText(bienSo.trim());
        }
    }

    private void buildUI() {
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(245, 245, 245));

        lblTitle = new JLabel("LẬP PHIẾU TIẾP NHẬN XE");
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitle.setForeground(new Color(44, 62, 80));
        lblTitle.setBorder(new EmptyBorder(15, 0, 10, 0));
        add(lblTitle, BorderLayout.NORTH);

        JPanel pCenter = new JPanel(new GridBagLayout());
        pCenter.setBackground(Color.WHITE);
        pCenter.setBorder(new CompoundBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199)),
                "Thông Tin Phiếu Tiếp Nhận",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 13), new Color(44, 62, 80)),
                new EmptyBorder(10, 15, 10, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        // Hàng 1
        gbc.gridy = 0; gbc.gridx = 0;
        pCenter.add(new JLabel("Mã Phiếu:"), gbc);
        gbc.gridx = 1;
        PhieuTiepNhan_DAO ptnDao = new PhieuTiepNhan_DAO();
        txtMaPhieu = new JTextField(ptnDao.getMaPhieuTiepNhanTuDong(), 15);
        txtMaPhieu.setEditable(false);
        txtMaPhieu.setBackground(new Color(236, 240, 241));
        pCenter.add(txtMaPhieu, gbc);

        gbc.gridx = 2;
        pCenter.add(new JLabel("Ngày Tiếp Nhận:"), gbc);
        gbc.gridx = 3;
        String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        txtNgayTiepNhan = new JTextField(now, 15);
        txtNgayTiepNhan.setEditable(false);
        txtNgayTiepNhan.setBackground(new Color(236, 240, 241));
        pCenter.add(txtNgayTiepNhan, gbc);

        // Hàng 2
        gbc.gridy = 1; gbc.gridx = 0;
        pCenter.add(new JLabel("Biển Số Xe:"), gbc);
        gbc.gridx = 1;
        txtBienSo = new JTextField(15);
        pCenter.add(txtBienSo, gbc);

        gbc.gridx = 2;
        pCenter.add(new JLabel("Trạng Thái:"), gbc);
        gbc.gridx = 3;
        txtTrangThai = new JTextField("Đang xử lý", 15);
        txtTrangThai.setEditable(false);
        txtTrangThai.setBackground(new Color(236, 240, 241));
        pCenter.add(txtTrangThai, gbc);

        // Hàng 3
        gbc.gridy = 2; gbc.gridx = 0;
        pCenter.add(new JLabel("Tình Trạng Xe:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        txtTinhTrangXe = new JTextArea(3, 40);
        txtTinhTrangXe.setLineWrap(true);
        txtTinhTrangXe.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));
        pCenter.add(new JScrollPane(txtTinhTrangXe), gbc);

        // Hàng 4
        gbc.gridy = 3; gbc.gridx = 0;
        gbc.gridwidth = 1;
        pCenter.add(new JLabel("Yêu Cầu KH:"), gbc);
        gbc.gridx = 1;
        gbc.gridwidth = 3;
        txtYeuCauKhach = new JTextArea(3, 40);
        txtYeuCauKhach.setLineWrap(true);
        txtYeuCauKhach.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199)));
        pCenter.add(new JScrollPane(txtYeuCauKhach), gbc);

        JPanel pCenterWrapper = new JPanel(new BorderLayout());
        pCenterWrapper.setBorder(new EmptyBorder(0, 20, 0, 20));
        pCenterWrapper.add(pCenter, BorderLayout.NORTH);
        add(pCenterWrapper, BorderLayout.CENTER);

        JPanel pSouth = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 12));
        pSouth.setBackground(new Color(245, 245, 245));

        btnQuayLai = new JButton("Quay Lại");
        btnQuayLai.setPreferredSize(new Dimension(110, 35));
        btnQuayLai.setBackground(new Color(149, 165, 166));
        btnQuayLai.setForeground(Color.WHITE);
        btnQuayLai.setFocusPainted(false);

        btnLamMoi = new JButton("Làm Mới");
        btnLamMoi.setPreferredSize(new Dimension(110, 35));
        btnLamMoi.setBackground(new Color(52, 152, 219));
        btnLamMoi.setForeground(Color.WHITE);
        btnLamMoi.setFocusPainted(false);

        btnLuuPhieu = new JButton("Lưu Phiếu");
        btnLuuPhieu.setPreferredSize(new Dimension(120, 35));
        btnLuuPhieu.setBackground(new Color(46, 204, 113));
        btnLuuPhieu.setForeground(Color.WHITE);
        btnLuuPhieu.setFont(new Font("Arial", Font.BOLD, 12));
        btnLuuPhieu.setFocusPainted(false);

        pSouth.add(btnQuayLai);
        pSouth.add(btnLamMoi);
        pSouth.add(btnLuuPhieu);
        add(pSouth, BorderLayout.SOUTH);

        initListener();
    }

    private void initListener() {
        btnLuuPhieu.addActionListener(this);
        btnQuayLai.addActionListener(this);
        btnLamMoi.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == btnLuuPhieu) {
            xuLyLuuPhieu();
        } else if (source == btnQuayLai) {
            xuLyQuayLai();
        } else if (source == btnLamMoi) {
            xuLyLamMoi();
        }
    }

    private void xuLyLuuPhieu() {
        String bienSoStr = txtBienSo.getText().trim().toUpperCase();
        String tinhTrang = txtTinhTrangXe.getText().trim();
        String yeuCau = txtYeuCauKhach.getText().trim();
        String trangThai = txtTrangThai.getText().trim();
        String maPhieu = txtMaPhieu.getText();

        if (bienSoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Vui lòng nhập Biển số xe!",
                    "Cảnh báo", JOptionPane.WARNING_MESSAGE);
            return;
        }

        java.sql.Date ngayTiepNhan = new java.sql.Date(System.currentTimeMillis());

        Entity.Xe xe = new Entity.Xe();
        xe.setBienSo(bienSoStr);

        LeTan leTan = null;
        if (maNhanVien != null) {
            leTan = new LeTan();
            leTan.setMaNhanVien(maNhanVien);
        }

        PhieuTiepNhan ptn = new PhieuTiepNhan(
                maPhieu,
                ngayTiepNhan,
                tinhTrang,
                yeuCau,
                trangThai,
                xe,
                leTan
        );

        PhieuTiepNhan_DAO dao = new PhieuTiepNhan_DAO();
        try {
            boolean success = dao.themPhieuTiepNhan(ptn);
            if (success) {
                JOptionPane.showMessageDialog(this,
                        "Lập phiếu tiếp nhận " + maPhieu + " thành công!",
                        "Thông báo", JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Không thể lưu phiếu tiếp nhận!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this,
                    "Lỗi khi lưu vào CSDL (Kiểm tra lại Biển số xe có trong bảng XE chưa):\n" + ex.getMessage(),
                    "Lỗi CSDL", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void xuLyQuayLai() {
        this.dispose();
    }

    private void xuLyLamMoi() {
        txtBienSo.setText("");
        txtTrangThai.setText("Đang xử lý");
        txtTinhTrangXe.setText("");
        txtYeuCauKhach.setText("");
    }

    public static void main(String[] args) {
        ManHinhLapPhieuTiepNhan form = new ManHinhLapPhieuTiepNhan();
        form.setVisible(true);
    }
}
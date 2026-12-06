
package vn.edu.vhu.ltdd.a13crud;

import android.content.Context;

import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.junit.Assert.*;

@RunWith(AndroidJUnit4.class)
public class SinhVienDaoTest {

    private SinhVienDao dao;

    @Before
    public void setUp() {
        Context context = InstrumentationRegistry
                .getInstrumentation()
                .getTargetContext();

        dao = new SinhVienDao(context);
    }

    @After
    public void tearDown() {
        if (dao != null) {
            dao.dong();
        }
    }

    @Test
    public void maSinhVienRong_khongHopLe() {
        SinhVien sv = new SinhVien("", "Nguyen Van An",
                "CNTT K22", 8.5, null);

        assertEquals("Mã sinh viên không được để trống.",
                dao.kiemTraDuLieu(sv));
    }

    @Test
    public void hoTenRong_khongHopLe() {
        SinhVien sv = new SinhVien("A13001", "",
                "CNTT K22", 8.5, null);

        assertEquals("Họ tên không được để trống.",
                dao.kiemTraDuLieu(sv));
    }

    @Test
    public void diemAm_khongHopLe() {
        SinhVien sv = new SinhVien("A13001", "Nguyen Van An",
                "CNTT K22", -1, null);

        assertEquals("Điểm phải nằm trong khoảng từ 0 đến 10.",
                dao.kiemTraDuLieu(sv));
    }

    @Test
    public void diemVuot10_khongHopLe() {
        SinhVien sv = new SinhVien("A13001", "Nguyen Van An",
                "CNTT K22", 11, null);

        assertEquals("Điểm phải nằm trong khoảng từ 0 đến 10.",
                dao.kiemTraDuLieu(sv));
    }

    @Test
    public void diemNaN_khongHopLe() {
        SinhVien sv = new SinhVien("A13001", "Nguyen Van An",
                "CNTT K22", Double.NaN, null);

        assertEquals("Điểm phải nằm trong khoảng từ 0 đến 10.",
                dao.kiemTraDuLieu(sv));
    }

    @Test
    public void diemVoCuc_khongHopLe() {
        SinhVien sv = new SinhVien("A13001", "Nguyen Van An",
                "CNTT K22", Double.POSITIVE_INFINITY, null);

        assertEquals("Điểm phải nằm trong khoảng từ 0 đến 10.",
                dao.kiemTraDuLieu(sv));
    }

    @Test
    public void duLieuHopLe_traVeNull() {
        SinhVien sv = new SinhVien("A13001", "Nguyen Van An",
                "CNTT K22", 8.5, "an@gmail.com");

        assertNull(dao.kiemTraDuLieu(sv));
    }

    @Test
    public void doiTuongNull_khongHopLe() {
        assertEquals("Dữ liệu sinh viên không hợp lệ.",
                dao.kiemTraDuLieu(null));
    }


    @Test
    public void themMoi_duLieuKhongHopLe_traVeAmMot() {
        SinhVien sv = new SinhVien("", "Nguyen Van An",
                "CNTT K22", 8.5, null);

        long ketQua = dao.themMoi(sv);

        assertEquals(-1, ketQua);
    }

    @Test
    public void capNhat_duLieuKhongHopLe_traVeAmMot() {
        SinhVien sv = new SinhVien(1, "", "Nguyen Van An",
                "CNTT K22", 8.5, null);

        int ketQua = dao.capNhat(sv);

        assertEquals(-1, ketQua);
    }

}
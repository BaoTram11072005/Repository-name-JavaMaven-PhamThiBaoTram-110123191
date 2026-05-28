package com.example;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class AppTest {

    @Test
    public void testPhuongTrinhCoMotNghiem() {
        String ketQua = App.giaiPhuongTrinhBacNhat(2, 4);
        assertEquals("Phuong trinh co nghiem x = -2.0", ketQua);
    }

    @Test
    public void testPhuongTrinhVoNghiem() {
        String ketQua = App.giaiPhuongTrinhBacNhat(0, 5);
        assertEquals("Phuong trinh vo nghiem", ketQua);
    }

    @Test
    public void testPhuongTrinhVoSoNghiem() {
        String ketQua = App.giaiPhuongTrinhBacNhat(0, 0);
        assertEquals("Phuong trinh vo so nghiem", ketQua);
    }
}
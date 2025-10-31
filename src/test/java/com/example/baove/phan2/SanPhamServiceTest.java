package com.example.baove.phan2;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {

    private SanPhamService sanPhamService;
    private SanPham sanPham;
    @BeforeEach
    void setUp() {
        sanPhamService = new SanPhamService();
        sanPham = new SanPham();
    }

    @Test
    public void testAddTuongDuong_HopLe20(){
        sanPhamService.addSP(new SanPham("1", "Ten", 2024, 30f, 20, "the loai"));
        assertEquals(1,sanPhamService.getAllList().size());
    }

    @Test
    public void testAddTuongDuong_HopLe5(){
        sanPhamService.addSP(new SanPham("1", "Ten", 2024, 30f, 5, "the loai"));
        assertEquals(1,sanPhamService.getAllList().size());
    }

    @Test
    public void testAddTuongDuong_HopLe73(){
        sanPhamService.addSP(new SanPham("1", "Ten", 2024, 30f, 73, "the loai"));
        assertEquals(1,sanPhamService.getAllList().size());
    }

    @Test
    public void testAddTuongDuong_HopLe6(){
        sanPhamService.addSP(new SanPham("1", "Ten", 2024, 30f, 6, "the loai"));
        assertEquals(1,sanPhamService.getAllList().size());
    }


    @Test
    public void testAddTuongDuong_HopLe10(){
        sanPhamService.addSP(new SanPham("1", "Ten", 2024, 30f, 10, "the loai"));
        assertEquals(1,sanPhamService.getAllList().size());
    }



    @AfterEach
    void tearDown() {
        sanPham = null;
        sanPhamService = null;
    }
}
package com.example.baove.phan1;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongTest {

    TinhTong tinhTong;
    @BeforeEach
    void setUp() {
        tinhTong = new TinhTong();
    }

    @Test
    void tinhTongSoLe_10(){
        assertEquals(tinhTong.tinhTongSoLe(10), 25);
    }

    @Test
    void tinhTongSoLe_6(){
        assertEquals(tinhTong.tinhTongSoLe(6), 9);
    }

    @Test
    void tinhTongSoLe_12(){
        assertEquals(tinhTong.tinhTongSoLe(12), 36);
    }

    @Test
    void tinhTongSoLe_14(){
        assertEquals(tinhTong.tinhTongSoLe(14), 49);
    }

    @Test
    void tinhTongSoLe_18(){
        assertEquals(tinhTong.tinhTongSoLe(18), 81);
    }

    @AfterEach
    void tearDown() {
        tinhTong = null;
    }
}
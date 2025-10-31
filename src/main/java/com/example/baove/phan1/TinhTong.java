package com.example.baove.phan1;

public class TinhTong {
    public Integer tinhTongSoLe(int n){
        int tongSoLe = 0;
        for (int i=0;i<=n;i++){
            if(i%2!=0){
                tongSoLe+=i;
            }
        }
        return tongSoLe;
    }
}

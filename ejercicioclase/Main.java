package com.ejercicioclase;

public class Main {
    public static void main(String[] args) {
        

        Curso[][] sucursales =new Curso [3][];

        sucursales[0] = new Curso[3];
        sucursales[0][0] = new Curso("Matematica", 18);
        sucursales[0][1] = new Curso ("Fisica", 25); 
        sucursales[0][2] = new Curso ("Quimica" ,20);

        sucursales[1] = new Curso[6];
        sucursales[1][0] = new Curso ("Matematica", 32);
        sucursales[1][1] = new Curso ("Fisica", 15);
        sucursales[1][2] = new Curso ("Quimica", 28);
        sucursales[1][3] = new Curso ("Biologia", 32);
        sucursales[1][4] = new Curso ("Historia",32);
        sucursales[1][5] = new Curso("Geografia", 32)

        sucursales[2] = new Curso[4];
        sucursales[2][0] = new Curso("Literatura", 18);
        sucursales[2][1] = new Curso ("Artes", 25);
        sucursales[2][2] = new Curso ("Botanica ",20);
        sucursales[2][3] = new Curso ("Programacion", 34);

        char sucursal = 'A';
        for ( int i=0; i<sucursales.lenght; i++){
            System.out.println("SUCURSAL "+ sucursal);

            for(int j=0; j<sucursales[i].lenght;j++){
                System.out.println(sucursales[i][j]);
            }
            System.out.println();
            sucursal++;
        }

    }
}
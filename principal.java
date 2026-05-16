import java.util.Scanner;
import java.io.*;
import java.util.Arrays;

public class principal{
  public static String C[],D[],Nombre="Ferreteria El Chele",Codigo="E267098Y",Numero="+505 7893-5024",Tipo="Privada",Sector="Comercial";
  public static int opc,A[],B[],Precio[],can[],PrecioB[][],E,F,O,Cant,TotalA,TotalP,Util,i,u,inv,Mon,TotalPag,Anos=6,cantidad,d=0,Subf;
  public static BalanS Bal=new BalanS();
  public static double Tfact,Cambio,CambioC,Pago,Dinero,PagoS;
  public static String Inv[],Pos[];
  public static void main(String args[]){
    BufferedWriter bw = null;
        FileWriter fw = null;

    Scanner s=new Scanner(System.in);

   Inv=new String[15];
   Pos=new String[15];
   Precio=new int[15];
   PrecioB=new int[15][2];
   can=new int[15];
   Operaciones Calc = new Calculadora();
   Bal.setNombreE(Nombre);
   Bal.setCodigoE(Codigo);
   Bal.setNumeroE(Numero);
   Bal.setTipoE(Tipo);
   Bal.setSectorE(Sector);
   Bal.setAnosE(Anos);

   Inv[0]= "Mangueras";
   Inv[1]="Alicate";
   Inv[2]="Martillo";
   Inv[3]="Pinturas";
   Inv[4]="Tornillos";
   Inv[5]="Cerraduras";
   Inv[6]="Cemento";
   Inv[7]="Desarmador";
   Inv[8]="Ceramica";
   Inv[9]="Brochas";
   Inv[10]="Palas";
   Inv[11]="Lampara";
   Inv[12]="Espatula";
   Inv[13]="Candados";
   Inv[14]="Tuberia PVC";


   Precio[0]=1225;
   Precio[1]=350;
   Precio[2]=245;
   Precio[3]=1330;
   Precio[4]=66;
   Precio[5]=1050;
   Precio[6]=385;
   Precio[7]=140;
   Precio[8]=490;
   Precio[9]=105;
   Precio[10]=280;
   Precio[11]=385;
   Precio[12]=315;
   Precio[13]=210;
   Precio[14]=70;

    do{
      //Dar a elegir al usuario la opción a usar
      System.out.println(" ");
      System.out.println("                  Digite que opcion desea realizar                     ");
      System.out.println(" ");
      System.out.println("1.-Registrar balance contable de la empresa    2.-Registrar una factura");
        while(!s.hasNextInt()){s.next();System.out.println("Vuelve a seleccionar su opcion");}
        opc=s.nextInt();
      }while(opc<=0 || opc>2);

    try{
   try{
      String infa0= "__________________________________________________";
      String info1= "              **DATOS DE LA EMPRESA**             ";
      String infa1= "                                                  ";
      String info2= "  Nombre de la Empresa ---🢂 Ferretería El Chele  ";
      String info3= "       Código de la Empresa ---🢂 E267098Y        ";
      String info4= "    Número de la Empresa ---🢂 +505 7893-5024     ";
      String info5= "          Tipo de Empresa ---🢂 Privada           ";
      String info6= "       Sector de la empresa---🢂 Comercial        ";
      String infa2= "__________________________________________________";


      File file=new File("Datos_Empresa.txt");

      // Si el archivo no existe lo creamos
      if(!file.exists()){
        file.createNewFile();
      }

      // flag true, indica adjuntar la información que va a ser guardada al archivo
      fw=new FileWriter(file.getAbsoluteFile(), true);
      bw=new BufferedWriter(fw);

      bw.write(infa0);
      bw.newLine();
      bw.write(info1);
      bw.newLine();
      bw.write(infa1);
      bw.newLine();
      bw.write(info2);
      bw.newLine();
      bw.write(info3);
      bw.newLine();
      bw.write(info4);
      bw.newLine();
      bw.write(info5);
      bw.newLine();
      bw.write(info6);
      bw.newLine();
      bw.write(infa2);
      bw.newLine();

      System.out.println(" ");
      System.out.println("\t << Datos de la Empresa Almacenados >>");
      }catch(IOException e){
       e.printStackTrace();
      }finally{
      try{
         //Cerramos las instancias de FileWriter y BufferedWriter
         if(bw != null)
            bw.close();

         if(fw != null)
            fw.close();
           }catch(IOException ex){
               ex.printStackTrace();
          }
        }

     switch(opc){
       case 1:{
         //Comenzando el Registro Contable
         System.out.println(" ");
         System.out.println("Procediendo a registrar el estado financiero de la empresa...");
         System.out.println(" ");

         //Registrando los montos de los activos de la empresa que tuvo durante el ciclo contable
         do{
           System.out.println(" ");
           System.out.println("Digite cuantos activos obtuvo la empresa en el periodo registrado");
           while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar activos de la empresa");}
           E=s.nextInt();
           }while(E<=0 || E>10);

         A=new int[E];
         C=new String[E];

         for(i=0;i<E;i++){
           for(i=0;i<E;i++){
             System.out.println("\t Registre la cuenta de ingreso ");
             C[i]=s.next();
             System.out.println(" ");

           do{
             System.out.println("\t Digite los ingresos del activo numero: "+(i+1));
             while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar el monto de su activo");}
             A[i]=s.nextInt();
             System.out.println(" ");
             }while(A[i]<=0 || A[i]>100000);
           }
         }

         for(i=0;i<E;i++){
           TotalA=TotalA+A[i];
         }

         //Registrando los montos de los pasivos de la empresa que tuvo durante el ciclo contable
         do{
           System.out.println(" ");
           System.out.println("Digite cuantos pasivos obtuvo la empresa en el periodo registrado");
           while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar pasivos de la empresa");}
           F=s.nextInt();
           }while(F<=0 || F>10);

         B=new int[F];
         D=new String[F];

         for(i=0;i<F;i++){
           for(i=0;i<F;i++){
             System.out.println("\t Registre la cuenta de egreso ");
             D[i]=s.next();
             System.out.println(" ");
           do{
             System.out.println("\t Digite los egresos del pasivo numero: "+(i+1));
             while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar el monto de su pasivo");}
             B[i]=s.nextInt();
             System.out.println(" ");
             }while(B[i]<=0 || B[i]>100000);
           }
         }

         for(i=0;i<F;i++){
           TotalP=TotalP+B[i];
         }

         Util=TotalA-TotalP;

         //Reflejando las cuentas activas y pasivas de la empresa, junto con la utilidad o perdida neta de la empresa
         System.out.println(" ");
         System.out.println("\t       <<Datos de la Empresa>>      ");
         System.out.println(" ");
         Bal.MostrarD();

         System.out.println(" ");
         System.out.println("\t **ACTIVOS** ");
         for(i=0;i<E;i++){
           for(i=0;i<E;i++){
             System.out.println("\t "+C[i]+"\t "+A[i]);
                       }
                     }

         System.out.println(" ");

         System.out.println("\t **PASIVOS** ");
         for(i=0;i<F;i++){
           for(i=0;i<F;i++){
             System.out.println("\t "+D[i]+"\t "+B[i]);
                       }
                     }

         System.out.println(" ");

         System.out.println("\t Total de los activos registrados durante el periodo: "+TotalA+" C$");
         System.out.println("\t Total de los pasivos registrados durante el periodo: "+TotalP+" C$");

         if(Util>0)
           System.out.println("\t Utilidad Bruta de la empresa en el periodo registrado: "+Util+" C$");
         else
           System.out.println("\t Perdida Bruta de la empresa en el periodo registrado: "+Util+" C$");

         break;
        }

      case 2:{
        //Mostrando el inventario al usuario

   try{
      String dato0= "----------------------------------------";
      String dato1= "|          INVENTARIO         |  COSTO |";
      String dato2= "|-----------------------------|--------|";
      String data1= "|0.      <<Mangueras>>        | C$1225 |";
      String data2= "|1.       <<Alicate>>         | C$350  |";
      String data3= "|2.       <<Martillo>>        | C$245  |";
      String data4= "|3.       <<Pinturas>>        | C$1330 |";
      String data5= "|4.       <<Tornillos>>       | C$66   |";
      String data6= "|5.      <<Cerraduras>>       | C$1050 |";
      String data7= "|6.     <<Cemento Cemex>>     | C$385  |";
      String data8= "|7.    <<Destornillador>>     | C$140  |";
      String data9= "|8.       <<Ceramica>>        | C$490  |";
      String data10="|9.      <<Brochas>>          | C$105  |";
      String data11="|10.       <<Pala>>           | C$280  |";
      String data12="|11.     <<Lamparas>>         | C$385  |";
      String data13="|12.     <<Espátula>>         | C$315  |";
      String data14="|13.     <<Candados>>         | C$210  |";
      String data15="|14.    <<Tubería PVC>>       | C$70   |";
      String dato3= "----------------------------------------";

      File file=new File("Inventario_Empresa.txt");

      // Si el archivo no existe lo creamos
      if(!file.exists()){
        file.createNewFile();
      }

      // flag true, indica adjuntar la información que va a ser guardada al archivo.
      fw=new FileWriter(file.getAbsoluteFile(), true);
      bw=new BufferedWriter(fw);

      bw.write(dato0);
      bw.newLine();
      bw.write(dato1);
      bw.newLine();
      bw.write(dato2);
      bw.newLine();
      bw.write(data1);
      bw.newLine();
      bw.write(data2);
      bw.newLine();
      bw.write(data3);
      bw.newLine();
      bw.write(data4);
      bw.newLine();
      bw.write(data5);
      bw.newLine();
      bw.write(data6);
      bw.newLine();
      bw.write(data7);
      bw.newLine();
      bw.write(data8);
      bw.newLine();
      bw.write(data9);
      bw.newLine();
      bw.write(data10);
      bw.newLine();
      bw.write(data11);
      bw.newLine();
      bw.write(data12);
      bw.newLine();
      bw.write(data13);
      bw.newLine();
      bw.write(data14);
      bw.newLine();
      bw.write(data15);
      bw.newLine();
      bw.write(dato3);
      bw.newLine();

      System.out.println(" ");
      System.out.println("\t << Inventario de la Empresa Almacenado >>");
      }catch(IOException e){
       e.printStackTrace();
      }finally{
      try{
         //Cerramos las instancias de FileWriter y BufferedWriter
         if(bw != null)
            bw.close();

         if(fw != null)
            fw.close();
           }catch(IOException ex){
               ex.printStackTrace();
          }
        }

        System.out.println(" ");
        System.out.println("\t Procediendo a mostrar el inventario...");
        System.out.println(" ");
        Bal.MostrarI();
        System.out.println(" ");
         
         //Registrando las compras que vaya a realizar el usuario
          do{
           System.out.println(" ");
           System.out.println("Digite cuantos tipos de productos diferentes va comprar");
           while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar la cantidad de productos");}
           cantidad=s.nextInt();
           }while(cantidad<1 || cantidad>50);
          for(int c=0;c<cantidad;c++){
        do{
          System.out.println("Digite el producto que desea comprar");
          while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar su opcion a comprar");}
          O=s.nextInt();
          }while(O<0 || 0>15);
           Pos[d]=Inv[O];
           
        do{
          System.out.println("Digite cuantos productos desea comprar");
          while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar cuantos desea comprar");}
          Cant=s.nextInt();
          
          }while(Cant<=0 || Cant>=10);
          PrecioB[d][1]=Precio[O]*Cant;
          Subf=Subf+PrecioB[d][1];
          Bal.setsub(Double.valueOf(Subf));
          PrecioB[d][0]=Cant;
          d++;
         }
             Tfact=Bal.Iva()+Subf;

            System.out.println("El total a pagar es de:"+" "+Tfact+" ");
            System.out.println();

         //Dando a elegir al usuario la moneda con la que va a pagar su compra
          do{
          System.out.println("Digite la moneda con la que va a pagar");
          System.out.println("\t 1.- Dolares   2.-Cordobas");
          while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar su metodo a pagar");}
          Mon=s.nextInt();
          }while(Mon<=0 || Mon>2);
           switch(Mon){

        //Imprimiendo la factura de las compras totales
             case 1:{
                    Pago=Tfact/35;
                    System.out.println("El pago en dolares es:" +" "+Pago+" "+"$");
                    System.out.println();
                     do{
                     System.out.println("Digite el pago");
                     while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar su monto para pagar");}
                     Dinero=s.nextInt();
                     }while(Dinero<Pago);
                      
                     Cambio=Dinero-Pago;
                     CambioC=Cambio*35;
                     System.out.println();
                     System.out.println("El cambio en dolares es:" +" "+Cambio+" "+"$");
                     System.out.println();
                     System.out.println("El cambio en cordobas es:"+" "+CambioC+" "+"C$");
                     System.out.println();
                     System.out.println("\t Imprimiendo factura...");
                     System.out.println();
                     System.out.println(" "+"****************************************");
                     System.out.println(" "+"*       FERRETERRIA EL CHELE           *");
                     System.out.println(" "+"****************************************");
                     System.out.println(" "+"*  Producto"+"        "+"Cantidad"+"            *");
                     System.out.println(" "+"*                                      *");
                     for(int w=0;w<cantidad;w++){
 
                     System.out.print(" *  "+Pos[w]+"\t");
             
                    for(int j=0;j<2;j++){
                     System.out.print("\t"+PrecioB[w][j]+"     *");
                   }
     
                     System.out.println();
      
                  }   
                     System.out.println(" "+"****************************************");
                        System.out.println(" * Subtotal: "+Subf+" C$                     ");
                      System.out.println(" * Iva:"+Bal.Iva()+" C$               ");
                     System.out.println(" * Total: "+Tfact+" C$                      ");
                     System.out.println(" * Cambio: "+CambioC+" C$                      ");
                     System.out.println(" *****************************************");

                    break;
                    }

             case 2:{
                    Pago=Tfact;
                   
                     do{
                     System.out.println("Digite el pago");
                     while(!s.hasNextInt()){s.next();System.out.println("Vuelve a digitar su monto para pagar");}
                     Dinero=s.nextInt();
                     }while(Dinero<Pago);
                      Cambio=Dinero-Pago;
                      System.out.println();
                      System.out.println("El cambio es de"+Cambio+"  C$");
                      System.out.println();
                      System.out.println("Imprimiendo factura...");
                      System.out.println();
                     System.out.println(" "+"****************************************");
                     System.out.println(" "+"*       FERRETERRIA EL CHELE           *");
                     System.out.println(" "+"****************************************");
                     System.out.println(" "+"*  Producto"+"        "+"Cantidad"+"            *");
                     System.out.println(" "+"*                                      *");
                     for(int w=0;w<cantidad;w++){
 
                    System.out.print(" *  "+Pos[w]+"\t");
             
                    for(int j=0;j<2;j++){
                    System.out.print("\t"+PrecioB[w][j]+"     *");
            }
     
                   System.out.println();
      
       }   
                    System.out.println(" "+"****************************************");
                     System.out.println(" * Subtotal: "+Subf+"                     ");
                     System.out.println(" * Iva:"+Bal.Iva()+" C$                ");
                   System.out.println(" * Total: "+Tfact+" C$                      ");
                    System.out.println(" * Cambio: "+Cambio+" C$                     ");
                   System.out.println(" *****************************************");

                    break;
                    }
                      }

           }
          
         break;
         }
             
    }catch(Exception ex){System.out.println(ex.getMessage());}
  }
}
           


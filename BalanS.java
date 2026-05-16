public class BalanS{
  String NombreE;
  String CodigoE;
  String NumeroE;
  int AnosE;
  String TipoE;
  String SectorE;
  double sub;
  public BalanS(){}

  public BalanS(String NombreE, String CodigoE, String NumeroE, int AnosE, String TipoE, String SectorE,double sub){
   this.NombreE=NombreE;
   this.CodigoE=CodigoE;
   this.NumeroE=NumeroE;
   this.AnosE=AnosE;
   this.TipoE=TipoE;
   this.SectorE=SectorE; 
   this.sub=sub;

 }

  public void setNombreE(String NombreE){this.NombreE=NombreE;}
  public String getNombreE(){return NombreE;}

  public void setCodigoE(String CodigoE){this.CodigoE=CodigoE;}
  public String getCodigoE(){return CodigoE;}

  public void setNumeroE(String NumeroE){this.NumeroE=NumeroE;}
  public String getNumeroE(){return NumeroE;}

  public void setAnosE(int AnosE){this.AnosE=AnosE;}
  public int getAnosE(){return AnosE;}

  public void setTipoE(String TipoE){this.TipoE=TipoE;}
  public String getTipoE(){return TipoE;}

  public void setSectorE(String SectorE){this.SectorE=SectorE;}
  public String getSectorE(){return SectorE;}

  public void setsub(double sub){this.sub=sub;}
  public double getsub(){return sub;}



  public void MostrarD(){
    System.out.println("\t "+"\t "+getNombreE());
    System.out.println("\t 1-Codigo de la empresa: "+getCodigoE());
    System.out.println("\t 2-Numero de la empresa: "+getNumeroE());
    System.out.println("\t 3-Años de la empresa: "+getAnosE());
    System.out.println("\t 4-Tipo de la empresa: "+getTipoE());
    System.out.println("\t 5-Sector de la empresa: "+getSectorE());
  }

  public void MostrarI(){
    System.out.println("\t---------------------------------------- ");
    System.out.println("\t|          INVENTARIO         |  COSTO | ");
    System.out.println("\t|-----------------------------|--------| ");
    System.out.println("\t|0.      <<Mangueras>>        | C$1225 | ");
    System.out.println("\t|1.       <<Alicate>>         | C$350  | ");
    System.out.println("\t|2.       <<Martillo>>        | C$245  | ");
    System.out.println("\t|3.       <<Pinturas>>        | C$1330 | ");
    System.out.println("\t|4.       <<Tornillos>>       | C$66   | ");
    System.out.println("\t|5.      <<Cerraduras>>       | C$1050 | ");
    System.out.println("\t|6.     <<Cemento Cemex>>     | C$385  | ");
    System.out.println("\t|7.    <<Destornillador>>     | C$140  | ");
    System.out.println("\t|8.       <<Ceramica>>        | C$490  | ");
    System.out.println("\t|9.      <<Brochas>>          | C$105  | ");
    System.out.println("\t|10.       <<Pala>>           | C$280  | ");
    System.out.println("\t|11.     <<Lamparas>>         | C$385  | ");
    System.out.println("\t|12.     <<Espatula>>         | C$315  | ");
    System.out.println("\t|13.     <<Candados>>         | C$210  | ");
    System.out.println("\t|14.    <<Tuberia PVC>>       | C$70   | ");
    System.out.println("\t----------------------------------------");
  }

  public double Iva(){
   
    return getsub()*0.15;
 }
}













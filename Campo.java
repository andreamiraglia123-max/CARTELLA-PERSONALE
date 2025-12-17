package classietest;

public class Campo{

	String tipologia;
	int idCampo;
	double prezzoAPersona;
	boolean stato;
	
	public Campo(String tipologia,int idCampo,double prezzoAPersona,boolean stato) {
		this.tipologia=tipologia;
		this.idCampo=idCampo;
		this.prezzoAPersona=prezzoAPersona;
		this.stato=stato;
	}
	
	@Override
		public String toString() {
			return "campo:"+tipologia;
		}
	
}

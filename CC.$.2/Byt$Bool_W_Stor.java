package CC.$;

//import CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Rap.Clas_Rap;
//import static CC.Encycloped.Abs.Org.Comput.Soft.Ling.Java.Stat_Notif.*;

import CC.Math.Num2$Bool;
import CC.$.Q$Q.Byt$Bool;

public class Byt$Bool_W_Stor 
	extends Num2$Bool.Num2_To_Bool_Havr_Abs.Num2_To_Bool_Havr implements Byt$Bool
{
//	public static final Clas_Rap Class=Init_StRt(Byt$Bool_W_Stor.class
//		,Clas_Rap.class
//	);/*Dep ?done*/

	public byte A;

	@Override
	public boolean Byt$Bool(byte Byt)
	{return Num2_To_Bool.Byt2$Bool(A,Byt);}

	public Byt$Bool_W_Stor(Num2$Bool Num2_To_Bool,byte A)
	{
		super(Num2_To_Bool);
		this.A=A;
	}
	public Byt$Bool_W_Stor()
	{}

//	static{Init_Nd(Byt$Bool_W_Stor.class);}
}
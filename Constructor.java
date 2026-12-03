class Constructor
{
	public static void main(String args[])
	{
      Ctor ct=new Ctor(1,"Ansh",20000);
      Ctor ct1=new Ctor(ct);
      //System.out.println(ct.id+""+ct.name+""+ct.sal);
       ct.Meth1();
       ct1.Meth1();
	}
}
class Ctor
{
	int id;
	String name;
	int sal;
	public Ctor (int id,String name,int sal)
	{
		this.id=id;
		this.name=name;
		this.sal=sal;
	}
	public Ctor(Ctor c)
	{
      this.id=c.id;
      this.name=c.name;
      this.sal=c.sal;
	}

	public void Meth1()
	{
		System.out.println(id+""+name+""+sal);
	}
}
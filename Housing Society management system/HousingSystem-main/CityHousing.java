public class CityHousing{

	HousingSociety societies[] = new HousingSociety[2];
	String name;
	String societyName[] = {"LDA 1", "LDA 2"};
	
	private int societyCount; //For Manual Growth
	
	CityHousing(){
		this.name = "======Lahore======";
		for(int i = 0; i < societies.length; i++){
			societies[i] = new HousingSociety(societyName[i]);
		}
			this.societyCount = societies.length;

		
	}
	
	public void addSociety(HousingSociety newSociety){
		if(societyCount == societies.length){
			int newCapacity = societies.length + 1;
			HousingSociety[] newSocieties = new HousingSociety[newCapacity];
			
			for(int i = 0; i < societies.length; i++){
				newSocieties[i] = societies[i];
			}
			societies = newSocieties;
			System.out.println("Capacity increased for "+ name + " societies array to " + newCapacity);
		}
		societies[societyCount] = newSociety;
		societyCount++;
		System.out.println("Society added successfully. Total Societies: "+ societyCount);
	}
	
	public void booking(int c, int b, int s, int p){
		if(societies[c].booking(b, s, p)){
			System.out.println("Plot Booked Successfully At: "+societies[c].getName()+ societies[c].getName(b,s,p));
		} else {
			System.out.println("Plot Already Booked");
			
		}
	}
	
	public void cancelling(int c, int b, int s, int p){
		if(societies[c].cancelling(b, s, p)){
			System.out.println("Plot Booking Cancelled Successfully At: "+societies[c].getName()+ societies[c].getName(b,s,p));
		} else{
			System.out.println("Plot Already Not Booked");
		}
	}
	
	public String getName(){
		return name;
	}
	
	//This Check Only For First Available Which Is Chained
	public String findFirstAvailable(){
		for(int i = 0; i < societies.length; i++){
			String address = societies[i].findFirstAvailable();
			if(address != null){
				return societies[i].getName() + " > " + address;
			}
		}
		return "Cannot Find Any Available Plot";
	}
	
	//And this for Corner Plot
	public String findFirstCornerPlot(String name){
		for(int i = 0; i < societies.length; i++){
			if(societies[i].getName().equals(name)){
				String address = societies[i].findFirstCornerPlot();
				if(address != null){
					return societies[i].getName() + " > " + address;
				}
			}
		}
		return "Cannot Find Any Corner Plot";
	}
	
	//This is for finding first comm_Shop
	public String findFirstCommShop(String name){
		for(int i = 0; i < societies.length; i++){
			if(societies[i].getName().equals(name)){
				String address = societies[i].findFirstCommShop();
				if(address != null){
					return societies[i].getName() + " > " + address;
				}
			}
		}
		return "Cannot Find Any Shop";
		
	}
	
	//=======================DISCARDED=======================
	/*public String findFirstCornerPlot(String name){
		HousingSociety targetSociety = getSocietyByName(name);
		String address = targetSociety.findFirstCornerPlot();
		return targetSociety.getName() + " > " + address; 
	}

	//Getting Society By Its Name
	public HousingSociety getSocietyByName(String name){
		for(int i = 0; i < societies.length; i++){
			if(societies[i].getName().equals(name)){
				return societies[i];
			}
		}
		return null;
	}========================================================= */
	
	@Override
	public String toString(){
		StringBuilder str = new StringBuilder();
		str.append(name+ "\n");
		
		for(int i = 0; i < societies.length; i++){
			str.append(societies[i]+"\n");
		}
		return str.toString();
		
	}


}
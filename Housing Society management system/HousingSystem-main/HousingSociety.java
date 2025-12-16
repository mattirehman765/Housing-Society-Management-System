public class HousingSociety{
	Block blocks[] = new Block[3];
	String name;
	String block_name[] = {"----Block A----", "----Block B----", "----Block C----"};
	
	private int blockCount; //For Manual Growth
	
	HousingSociety(String name){
		this.name = name;
		for(int i = 0; i < blocks.length; i++){
			blocks[i] = new Block(block_name[i]);
		}
		this.blockCount = blocks.length;
	}
	
	//New For Adding A new Block
	public void addBlock(Block newBlock){
		if(blockCount == blocks.length){
			int newCapacity = blocks.length + 1;
			Block[] newBlocks = new Block[newCapacity];
			
			//Now Copy All elements to the new array
			for(int i = 0; i < blocks.length; i++){
				newBlocks[i] = blocks[i];
			}
			blocks = newBlocks;
			System.out.println("Capacity increased for " + name + " blocks array to "+ newCapacity);
			
		}
		blocks[blockCount] = newBlock;
		blockCount++;
		System.out.println("Block Added successfully. Total blocks: "+blockCount);
	}
	
	public boolean booking(int b, int s, int p){
		if(blocks[b].booking(s, p)){
			return true;
		} else{
			return false;
		}
	}
	
	public boolean cancelling(int b, int s, int p){
		if(blocks[b].cancelling(s, p)){
			return true;
		} else{
			return false;
		}
	}
	
	public String getName(){
		return name;
	}
	
	public String getName(int b, int s, int p){
		return blocks[b].getName(s,p);
	}	
	
	//This Check Only For First Available Which Is Chained
	public String findFirstAvailable(){
		for(int i = 0; i < blocks.length; i++){
			String address = blocks[i].findFirstAvailable();
			if(address != null){
				return blocks[i].getName() + " > "+ address;
			}
		}
		return null;	
	}
	
	//This For CornerPlot
	public String findFirstCornerPlot(){
		for(int i = 0; i < blocks.length; i++){
			String address = blocks[i].findFirstCornerPlot();
			if(address != null){
				return blocks[i].getName() + " > "+ address;
			}
		}
		return null;	
	}
	
	//This is for finding first comm shop
	public String findFirstCommShop(){
		for(int i = 0; i < blocks.length; i++){
			String address = blocks[i].findFirstCommShop();
			if(address != null){
				return blocks[i].getName() + " > " + address;
			}
		}
		return null;
	}

	
	@Override
	public String toString(){
	
		StringBuilder str = new StringBuilder();
		str.append(name+ "\n");
		for(int i = 0; i < blocks.length; i++){
			str.append(blocks[i]+ "\n");
			
		}
		return str.toString();
	}
}
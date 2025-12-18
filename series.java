public class series {
	String name;
	ArrayDeque<String> episodes= new ArrayDeque<>();
	
	series(String name){
		this.name=name;
	}
	
	void addEpisode(String value) {
		episodes.add(value);
	}
	
	String seeEpisode() {
		return episodes.remove();
	}
	
	@Override
	public String toString() {
		return name;
	}
}

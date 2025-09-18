import java.util.ArrayList;


public class ForestUniverse implements Universe, Graph {

	private boolean complete = false;	
	private DisplayableSprite player1 = null;
	private CaveEntrance cave = null;
	public ArrayList<DisplayableSprite> enemies = null;
	private ArrayList<DisplayableSprite> sprites = new ArrayList<DisplayableSprite>();
	private ArrayList<Background> backgrounds = new ArrayList<Background>();
	private ArrayList<DisplayableSprite> disposalList = new ArrayList<DisplayableSprite>();
	private Node goalNode = null;
	private ArrayList<Node> graph;

	public ForestUniverse () {

		this.setXCenter(0);
		this.setYCenter(0);
		player1 = new Player(-100,100);

		ForestBackground background = new ForestBackground();
		cave = background.getCave();

		backgrounds.add(background);
		sprites.addAll(background.getBarriers());
		sprites.addAll(background.getSpawn());
		sprites.add(cave);

		player1 = new Player(background.getSpawn().get(0).getCenterX(), background.getSpawn().get(0).getCenterY());
//		BagItemSprite item = new BagItemSprite(background.getSpawn().get(0).getCenterX(), background.getSpawn().get(0).getCenterY() - 100);
		sprites.add(player1);
//		sprites.add(item);
		
		addNodes();
		
		enemies = background.getSpider(graph, this);
		sprites.addAll(enemies);
	}
	
	private void addNodes() {
		//Each tile (center) is 50 away from each other
		graph = new ArrayList<Node>();
		
		Node a = new Node("a", 1, 375, 1525);
		graph.add(a);
		
		Node b = new Node("b", 1, 375, 1325);
		graph.add(b);
		
		Node b1 = new Node("b1", 1, 475, 1325);
		graph.add(b1);
		
		Node c = new Node("c", 1, 575, 1325);
		graph.add(c);
		
		Node c1 = new Node("c1", 1, 575, 1275);
		graph.add(c1);
		
		Node c2 = new Node("c2", 1, 675, 1275);
		graph.add(c2);
		
		Node d = new Node("d", 1, 575, 1075);
		graph.add(d);
		
		Node d1 = new Node("d1", 1, 675, 1075);
		graph.add(d1);
		
		Node e = new Node("e", 1, 575, 925);
		graph.add(e);
		
		Node e1 = new Node("e1", 1, 625, 925);
		graph.add(e1);
		
		Node e2 = new Node("e2", 1, 625, 825);
		graph.add(e2);
		
		Node f = new Node("f", 1, 375, 1125);
		graph.add(f);
		
		Node g = new Node("g", 1, 225, 1125);
		graph.add(g);
		
		Node h = new Node("h", 1, 175, 1125);
		graph.add(h);
		
		Node i = new Node("i", 1, 175, 1275);
		graph.add(i);
		
		Node j = new Node("j", 1, 375, 675);
		graph.add(j);
		
		Node k = new Node("k", 1, 225, 675);
		graph.add(k);
		
		Node k2 = new Node("k2", 1, 225, 875);
		graph.add(k2);
		
		Node k3 = new Node("k3", 1, 125, 875);
		graph.add(k3);
		
		Node l = new Node("l", 1, 375, 475);
		graph.add(l);
		
		Node l2 = new Node("l2", 1, 175, 475);
		graph.add(l2);
		
		Node l3 = new Node("l3", 1, 175, 275);
		graph.add(l3);
		
		Node m = new Node("m", 1, 375, 425);
		graph.add(m);
		
		Node n = new Node("n", 1, 525, 425);
		graph.add(n);

		Node o = new Node("o", 1, 525, 325);
		graph.add(o);
		
		Node p = new Node("p", 1, 625, 325);
		graph.add(p);
		
		Node q = new Node("q", 1, 625, 175);
		graph.add(q);
		
		Node r = new Node("r", 1, 625, 575);
		graph.add(r);
		
		Node s = new Node("s", 1, 475, 575);
		graph.add(s);
		
		Node t = new Node("t", 1, 475, 925);
		graph.add(t);
		
		a.neighbourNodes.add(b);
		a.neighbourDistances.add(1.0);
		
		b.neighbourNodes.add(b1);
		b.neighbourNodes.add(f);
		b.neighbourNodes.add(a);
		b.neighbourDistances.add(1.0);
		
		b1.neighbourNodes.add(b);
		b1.neighbourNodes.add(c);
		b1.neighbourDistances.add(1.0);
		
		c.neighbourNodes.add(b1);
		c.neighbourNodes.add(c1);
		c.neighbourDistances.add(1.0);
		
		c1.neighbourNodes.add(c);
		c1.neighbourNodes.add(c2);
		c1.neighbourNodes.add(d);
		c1.neighbourDistances.add(1.0);
		
		c2.neighbourNodes.add(c1);
		c2.neighbourNodes.add(d1);
		c2.neighbourDistances.add(1.0);
		
		d.neighbourNodes.add(c1);
		d.neighbourNodes.add(d1);
		d.neighbourNodes.add(e);
		d.neighbourDistances.add(1.0);
		
		d1.neighbourNodes.add(c2);
		d1.neighbourNodes.add(d);
		d1.neighbourDistances.add(1.0);
		
		e.neighbourNodes.add(d);
		e.neighbourNodes.add(e1);
		e.neighbourDistances.add(1.0);
		
		e1.neighbourNodes.add(e);
		e1.neighbourNodes.add(e2);
		e1.neighbourDistances.add(1.0);
		
		e2.neighbourNodes.add(e1);
		e2.neighbourDistances.add(1.0);
		
		f.neighbourNodes.add(g);
		f.neighbourNodes.add(b);
		f.neighbourNodes.add(j);
		f.neighbourDistances.add(1.0);
		
		g.neighbourNodes.add(f);
		g.neighbourNodes.add(h);
		g.neighbourDistances.add(1.0);
		
		h.neighbourNodes.add(g);
		h.neighbourNodes.add(i);
		h.neighbourDistances.add(1.0);
		
		i.neighbourNodes.add(h);
		i.neighbourDistances.add(1.0);
		
		j.neighbourNodes.add(f);
		j.neighbourNodes.add(k);
		j.neighbourNodes.add(l);
		j.neighbourDistances.add(1.0);
		
		k.neighbourNodes.add(j);
		k.neighbourNodes.add(k2);
		k.neighbourDistances.add(1.0);
		
		k2.neighbourNodes.add(k);
		k2.neighbourNodes.add(k3);
		k2.neighbourDistances.add(1.0);
		
		k3.neighbourNodes.add(k2);
		k3.neighbourDistances.add(1.0);
		
		l.neighbourNodes.add(j);
		l.neighbourNodes.add(m);
		l.neighbourNodes.add(l2);
		l.neighbourDistances.add(1.0);
		
		l2.neighbourNodes.add(l3);
		l2.neighbourNodes.add(l);
		l2.neighbourDistances.add(1.0);
		
		l3.neighbourNodes.add(l2);
		l3.neighbourDistances.add(1.0);
		
		m.neighbourNodes.add(l);
		m.neighbourNodes.add(n);
		m.neighbourDistances.add(1.0);
		
		n.neighbourNodes.add(m);
		n.neighbourNodes.add(o);
		n.neighbourDistances.add(1.0);
		
		o.neighbourNodes.add(n);
		o.neighbourNodes.add(p);
		o.neighbourDistances.add(1.0);
		
		p.neighbourNodes.add(o);
		p.neighbourNodes.add(q);
		p.neighbourNodes.add(r);
		p.neighbourDistances.add(1.0);
		
		q.neighbourNodes.add(p);
		q.neighbourDistances.add(1.0);
		
		r.neighbourNodes.add(p);
		r.neighbourNodes.add(s);
		r.neighbourDistances.add(1.0);
		
		s.neighbourNodes.add(r);
		s.neighbourNodes.add(t);
		s.neighbourDistances.add(1.0);
		
		t.neighbourNodes.add(s);
		t.neighbourDistances.add(1.0);
	}
	
	public double getScale() {
		return 3.5;
	}

	public double getXCenter() {
		return player1.getCenterX(); //change when player enters combat
	}

	public double getYCenter() {
		return player1.getCenterY();
	}

	public void setXCenter(double xCenter) {
	}

	public void setYCenter(double yCenter) {
	}

	public boolean isComplete() {
		return complete;
	}

	public void setComplete(boolean complete) {
		complete = true;
	}

	public ArrayList<Background> getBackgrounds() {
		return backgrounds;
	}	

	public ArrayList<DisplayableSprite> getSprites() {
		return sprites;
	}

	public DisplayableSprite getPlayer() {
		return player1;
	}		

	public void update(Animation animation, long actual_delta_time) {

		for (int i = 0; i < sprites.size(); i++) {
			DisplayableSprite sprite = sprites.get(i);
			sprite.update(this, actual_delta_time);
    	} 

    	if (CollisionDetection.inside(player1, cave)) {
    		animation.switchUniverse("SwitchToThird"); //SwitchToThird //SwitchToBoss
    	}
    	
    	for (DisplayableSprite enemy : enemies) {
        	if (CollisionDetection.pixelBasedOverlaps(player1, enemy)) {
        		((ShellAnimation) animation).addEnemiesToDisplay(enemy);
        		animation.switchUniverse("SwitchToBattle");
        	}
    	}
    	
		for (Node node : graph) {
			if ((Math.abs(node.getCenterX() - player1.getCenterX()) < 25) //HALF_COL_WIDTH
					&& (Math.abs(node.getCenterY() - player1.getCenterY()) < 25)) { //HALF_ROW_HEIGHT
				goalNode = node;
			}
		}		
		
		disposeSprites();
		
	}
	
    protected void disposeSprites() {
        
    	//collect a list of sprites to dispose
    	//this is done in a temporary list to avoid a concurrent modification exception
		for (int i = 0; i < sprites.size(); i++) {
			DisplayableSprite sprite = sprites.get(i);
    		if (sprite.getDispose() == true) {
    			disposalList.add(sprite);
    		}
    	}
		
		//go through the list of sprites to dispose
		//note that the sprites are being removed from the original list
		for (int i = 0; i < disposalList.size(); i++) {
			DisplayableSprite sprite = disposalList.get(i);
			sprites.remove(sprite);
    	}
		
		//clear disposal list if necessary
    	if (disposalList.size() > 0) {
    		disposalList.clear();
    	}
    }

	public Node getGoalNode() {
		// TODO Auto-generated method stub
		return goalNode;
	}

	@Override
	public ArrayList<Node> getNodes() {
		// TODO Auto-generated method stub
		return graph;
	}

	@Override
	public void setNodes(ArrayList<Node> nodes) {
		// TODO Auto-generated method stub
		
	}
}

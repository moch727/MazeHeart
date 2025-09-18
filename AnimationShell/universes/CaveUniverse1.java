import java.util.ArrayList;

public class CaveUniverse1 implements Universe, Graph {

	private boolean complete = false;	
	private DisplayableSprite player1 = null;
	private EyeSprite eye = null;
	private ArrayList<DisplayableSprite> sprites = new ArrayList<DisplayableSprite>();
	public ArrayList<DisplayableSprite> enemies = null;
	public ArrayList<DisplayableSprite> slimes = null;
	private ArrayList<Background> backgrounds = new ArrayList<Background>();
	private ArrayList<DisplayableSprite> disposalList = new ArrayList<DisplayableSprite>();
	private Node goalNode = null;
	private ArrayList<Node> graph;

	public CaveUniverse1 () {

		this.setXCenter(0);
		this.setYCenter(0);
		player1 = new Player(-100,100);
		CaveBackground background = new CaveBackground();

		backgrounds.add(background);
		eye = background.getEye();
		sprites.add(eye);
		sprites.add(new BagItemSprite(-1000, -1000));
		sprites.addAll(background.getBarriers());
		sprites.addAll(background.getSpawn());
		sprites.addAll(background.getHint());

		

		player1 = new Player(background.getSpawn().get(0).getCenterX(), background.getSpawn().get(0).getCenterY());
		sprites.add(player1);

		graph = new ArrayList<Node>();

		Node a = new Node("a", 1, 75, 75);
		graph.add(a);
		
		Node b = new Node("b", 1, 125, 75);
		graph.add(b);
		
		Node c = new Node("c", 1, 125, 125);
		graph.add(c);
		
		Node d = new Node("d", 1, 275, 125);
		graph.add(d);
		
		Node e = new Node("e", 1, 275, 225);
		graph.add(e);
		
		Node e1 = new Node("e1", 1, 175, 225);
		graph.add(e1);
		
		Node e2 = new Node("e2", 1, 225, 225);
		graph.add(e2);
		
		Node e3 = new Node("e3", 1, 175, 325);
		graph.add(e3);
		
		Node e4 = new Node("e4", 1, 75, 325);
		graph.add(e4);
		
		Node f = new Node("f", 1, 475, 125);
		graph.add(f);
		
		Node g = new Node("g", 1, 475, 275);
		graph.add(g);
		
		Node h = new Node("h", 1, 425, 275);
		graph.add(h);
		
		Node i = new Node("i", 1, 425, 375);
		graph.add(i);
		
		Node i1 = new Node("i1", 1, 425, 475);
		graph.add(i1);
		
		Node i2 = new Node("i2", 1, 175, 475);
		graph.add(i2);
		
		Node j = new Node("j", 1, 575, 375);
		graph.add(j);
		
		Node k = new Node("k", 1, 575, 275);
		graph.add(k);
		
		Node k1 = new Node("k1", 1, 575, 125);
		graph.add(k1);
		
		Node k2 = new Node("k2", 1, 725, 275);
		graph.add(k2);
		
		Node k3 = new Node("k3", 1, 825, 125);
		graph.add(k3);
		
		Node k4 = new Node("k4", 1, 875, 275);
		graph.add(k4);

		Node l = new Node("l", 1, 725, 675);
		graph.add(l);
		
		Node l1 = new Node("l1", 1, 575, 675);
		graph.add(l1);
		
		Node l2 = new Node("l2", 1, 575, 575);
		graph.add(l2);
		
		Node l3 = new Node("l3", 1, 475, 575);
		graph.add(l3);
		
		Node m = new Node("m", 1, 475, 675);
		graph.add(m);
		
		Node m1 = new Node("m1", 1, 275, 675);
		graph.add(m1);
		
		Node m2 = new Node("m2", 1, 275, 775);
		graph.add(m2);
	
		Node m3 = new Node("m3", 1, 125, 775);
		graph.add(m3);
		
		Node m4 = new Node("m4", 1, 125, 675);
		graph.add(m4);
		
		Node m5 = new Node("m5", 1, 425, 775);
		graph.add(m5);
		
		Node m6 = new Node("m6", 1, 125, 1175);
		graph.add(m6);
		
		Node n = new Node("n", 1, 275, 925);
		graph.add(n);
		
		Node n1 = new Node("n1", 1, 325, 925);
		graph.add(n1);
		
		Node n2 = new Node("n2", 1, 325, 925);
		graph.add(n2);
		
		Node n21 = new Node("n21", 1, 325, 1025);
		graph.add(n21);
	
		Node n3 = new Node("n3", 1, 375, 1025);
		graph.add(n3);
		
		Node n4 = new Node("n4", 1, 375, 1125);
		graph.add(n4);

		Node o = new Node("o", 1, 475, 1125);
		graph.add(o);
		
		Node o1 = new Node("o1", 1, 475, 1075);
		graph.add(o1);
		
		Node p = new Node("p", 1, 625, 1075);
		graph.add(p);
		
		Node p1 = new Node("p1", 1, 675, 1075);
		graph.add(p1);
		
		Node q = new Node("q", 1, 625, 875);
		graph.add(q);
		
		Node r = new Node("r", 1, 675, 1175);
		graph.add(r);
		
		Node s = new Node("s", 1, 525, 1175);
		graph.add(s);
		
		Node s1 = new Node("s1", 1, 525, 1225);
		graph.add(s1);
		
		Node t = new Node("t", 1, 325, 1225);
		graph.add(t);
		
		a.neighbourNodes.add(b);
		a.neighbourDistances.add(1.0);
		
		b.neighbourNodes.add(c);
		b.neighbourNodes.add(a);
		b.neighbourDistances.add(1.0);
		
		c.neighbourNodes.add(b);
		c.neighbourNodes.add(d);
		c.neighbourDistances.add(1.0);
		
		d.neighbourNodes.add(c);
		d.neighbourNodes.add(f);
		d.neighbourNodes.add(e);
		d.neighbourDistances.add(1.0);
		
		e.neighbourNodes.add(d);
		e.neighbourNodes.add(e1);
		e.neighbourNodes.add(e2);
		e.neighbourDistances.add(1.0);
		
		e1.neighbourNodes.add(e);
		e1.neighbourNodes.add(e3);
		e1.neighbourDistances.add(1.0);
		
		e2.neighbourNodes.add(e);
		e2.neighbourDistances.add(1.0);
		
		e3.neighbourNodes.add(e4);
		e3.neighbourNodes.add(e1);
		e3.neighbourDistances.add(1.0);
		
		f.neighbourNodes.add(g);
		f.neighbourNodes.add(d);
		f.neighbourDistances.add(1.0);
		
		g.neighbourNodes.add(f);
		g.neighbourNodes.add(h);
		g.neighbourDistances.add(1.0);
		
		h.neighbourNodes.add(g);
		h.neighbourNodes.add(i);
		h.neighbourDistances.add(1.0);
		
		i.neighbourNodes.add(h);
		i.neighbourNodes.add(j);
		i.neighbourNodes.add(i1);
		i.neighbourDistances.add(1.0);
		
		i1.neighbourNodes.add(i);
		i1.neighbourNodes.add(i2);
		i1.neighbourDistances.add(1.0);
		
		i2.neighbourNodes.add(i1);
		i2.neighbourDistances.add(1.0);
		
		j.neighbourNodes.add(k);
		j.neighbourNodes.add(i);
		j.neighbourDistances.add(1.0);
		
		k.neighbourNodes.add(j);
		k.neighbourNodes.add(k2);
		k.neighbourNodes.add(k1);
		k.neighbourDistances.add(1.0);
		
		k1.neighbourNodes.add(k);
		k1.neighbourNodes.add(k3);
		k1.neighbourDistances.add(1.0);
		
		k2.neighbourNodes.add(l);
		k2.neighbourNodes.add(k);
		k2.neighbourNodes.add(k4);
		k2.neighbourDistances.add(1.0);
		
		k3.neighbourNodes.add(k1);
		k3.neighbourDistances.add(1.0);
		
		k4.neighbourNodes.add(k2);
		k4.neighbourDistances.add(1.0);

		l.neighbourNodes.add(k2);
		l.neighbourNodes.add(l1);
		l.neighbourDistances.add(1.0);
		
		l1.neighbourNodes.add(l);
		l1.neighbourNodes.add(l2);
		l1.neighbourDistances.add(1.0);
		
		l2.neighbourNodes.add(l3);
		l2.neighbourNodes.add(l1);
		l2.neighbourDistances.add(1.0);
		
		l3.neighbourNodes.add(l2);
		l3.neighbourNodes.add(m);
		l3.neighbourDistances.add(1.0);
		
		m.neighbourNodes.add(l3);
		m.neighbourNodes.add(m1);
		m.neighbourDistances.add(1.0);
		
		m1.neighbourNodes.add(m);
		m1.neighbourNodes.add(m2);
		m1.neighbourDistances.add(1.0);
		
		m2.neighbourNodes.add(m3);
		m2.neighbourNodes.add(n);
		m2.neighbourNodes.add(m5);
		m2.neighbourNodes.add(m1);
		m2.neighbourDistances.add(1.0);
		
		m3.neighbourNodes.add(m4);
		m3.neighbourNodes.add(m6);
		m3.neighbourDistances.add(1.0);
		
		m4.neighbourNodes.add(m3);
		m4.neighbourDistances.add(1.0);
		
		m5.neighbourNodes.add(m2);
		m5.neighbourDistances.add(1.0);
		
		m6.neighbourNodes.add(m3);
		m6.neighbourDistances.add(1.0);
		
		n.neighbourNodes.add(m2);
		n.neighbourNodes.add(n1);
		n.neighbourDistances.add(1.0);
		
		n1.neighbourNodes.add(n);
		n1.neighbourNodes.add(n2);
		n1.neighbourDistances.add(1.0);
		
		n2.neighbourNodes.add(n1);
		n2.neighbourNodes.add(n21);
		n2.neighbourDistances.add(1.0);
		
		n21.neighbourNodes.add(n3);
		n21.neighbourNodes.add(n2);
		n21.neighbourDistances.add(1.0);
		
		n3.neighbourNodes.add(n4);
		n3.neighbourNodes.add(n21);
		n3.neighbourDistances.add(1.0);
		
		n4.neighbourNodes.add(n3);
		n4.neighbourNodes.add(o);
		n4.neighbourDistances.add(1.0);
		
		o.neighbourNodes.add(n4);
		o.neighbourNodes.add(o1);
		o.neighbourDistances.add(1.0);
		
		o1.neighbourNodes.add(p);
		o1.neighbourNodes.add(o);
		o1.neighbourDistances.add(1.0);
		
		p.neighbourNodes.add(o1);
		p.neighbourNodes.add(q);
		p.neighbourNodes.add(p1);
		p.neighbourDistances.add(1.0);
		
		p1.neighbourNodes.add(p);
		p1.neighbourNodes.add(r);
		p1.neighbourDistances.add(1.0);
		
		q.neighbourNodes.add(p);
		q.neighbourDistances.add(1.0);
		
		r.neighbourNodes.add(p1);
		r.neighbourNodes.add(s);
		r.neighbourDistances.add(1.0);
		
		s.neighbourNodes.add(r);
		s.neighbourNodes.add(s1);
		s.neighbourDistances.add(1.0);
		
		s1.neighbourNodes.add(s);
		s1.neighbourNodes.add(t);
		s1.neighbourDistances.add(1.0);
		
		t.neighbourNodes.add(s1);
		t.neighbourDistances.add(1.0);
		
		enemies = background.getBat(graph, this);
		slimes = background.getElecSlime(graph, this);
		sprites.addAll(enemies);
		sprites.addAll(slimes);
//		sprites.addAll(background.getBat(graph, this));
//		sprites.addAll(background.getElecSlime(graph, this));
	}

	public double getScale() {
		return 4;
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

		if (CollisionDetection.inside(player1, eye)) {
			animation.switchUniverse("SwitchToBoss");
		}
		for (DisplayableSprite enemy : enemies) {
			if (CollisionDetection.pixelBasedOverlaps(player1, enemy)) {
				((ShellAnimation) animation).addEnemiesToDisplay(enemy);
				animation.switchUniverse("SwitchToCaveBattle");
			}
		}

		for (DisplayableSprite slime : slimes) {
		    if (CollisionDetection.pixelBasedOverlaps(player1, slime)) {
		        ((ShellAnimation) animation).addEnemiesToDisplay(slime);
		        animation.switchUniverse("SwitchToCaveBattle");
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
	public ArrayList<Node> getNodes() {
		// TODO Auto-generated method stub
		return graph;
	}

	@Override
	public void setNodes(ArrayList<Node> nodes) {
		// TODO Auto-generated method stub
		
	}
}

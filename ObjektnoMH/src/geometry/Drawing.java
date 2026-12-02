package geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Drawing extends JPanel {
	public static void main(String[] args) {
		Drawing drawing = new Drawing();
		
		JFrame frame = new JFrame();
		frame.setSize(800,500);
		frame.setLocationRelativeTo(null);
		frame.setContentPane(drawing);
		frame.setVisible(true);
	}
	
	public void paint(Graphics g) {
		ArrayList<Shake> shapes = new ArrayList<Shake>();
		
		Point p = new Point(300,300);
		Line l = new Line(new Point(400,300), new Point(500,200));
		Rectangle r = new Rectangle(new Point(100,100), 100, 100);
		Circle c = new Circle(new Point(150,150), 50);
		Donut d = new Donut(new Point(450,150), 50, 25);
		shapes.add(p);
		shapes.add(l);
		shapes.add(r);
		shapes.add(c);
		shapes.add(d);
		shapes.remove(l);
		
		
		for(Shake s: shapes) {
			s.draw(g);
		}
		
	 Iterator<Shake> it = shapes.iterator();
		g.setColor(Color.red);
		while(it.hasNext()) {
			Shake selectedE1 = it.next();
			selectedE1.moveBy(10, 10);
			selectedE1.draw(g); 
		}
	}
}

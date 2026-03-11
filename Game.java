// Dilan Patel
// 2-24-2026
// Assignment 3 - View (camera follow + draws model)
import javax.swing.JFrame;
import java.awt.Toolkit;
import java.io.File;

public class Game extends JFrame
{
	private boolean keepGoing;
	private Controller controller;	
	private Model model;
	private View view;

	public static final int VIEW_WIDTH = 500;
	public static final int VIEW_HEIGHT = 500;
	
	// World Height 
	public static final int WORLD_HEIGHT = 3000;

	public Game()
	{
		keepGoing = true;


		model = new Model();
	    controller = new Controller(model);
		view = new View(controller, model);
		controller.setView(view);

		this.setTitle("A3 - MsPacman");
		this.setSize(VIEW_WIDTH, VIEW_HEIGHT);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		
		// Add the view to the JFrame
		this.getContentPane().add(view);

		
		this.setVisible(true);

		//Input Listeners
		view.addMouseListener(controller);
		view.addKeyListener(controller);

		view.setFocusable(true);
		view.requestFocusInWindow();
	}

	public void run()
	{
	    while(controller.update())
	{
		model.update();
		view.repaint(); // This will indirectly call View.paintComponent
		Toolkit.getDefaultToolkit().sync(); // Updates screen

		// Go to sleep for 50 milliseconds
		try
		{
			Thread.sleep(25);
		} catch(Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
		
	}
	
	// change the following line to a goodbye message of some kind
	System.out.println("Woo-hoo! Turtles are cool!"); 
	System.exit(0);
}

	public static void main(String[] args)
	{
		Game g = new Game();
		g.run();
	}
}
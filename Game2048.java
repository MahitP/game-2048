import javax.swing.*; //panels and frames and buttons and menus
import java.awt.*;	//colors and shapes and fonts
import java.awt.event.*; //listen to devices and buttons and menus
import java.io.*;

public class Game2048 extends JPanel implements KeyListener
{
	int[][] grid;
	JFrame frame;
	Font font=new Font("Lucida Console",Font.PLAIN,40);
	int score;

	boolean gameOn;
	int[] topTenScores = new int[10];
	String[] topTenNames = new String[10];

	boolean[][] merged;

	Color[] colors;

	boolean cheatOn=false;


	public Game2048()
	{
		frame=new JFrame("2048 - The Game! Check out all it's majesty!");
		frame.add(this); //add the panel to the frame...add canvas to frame
		frame.setSize(1200,600);

		frame.addKeyListener(this);//make sure game is listening for keyboard input

		setup();

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //memory cleanup when closed
		frame.setVisible(true);
	}
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g); //think of this like a giant eraser. clear on reset.

		g.setColor(new Color(255,150,40));
		g.fillRect(0,0,this.getWidth(),this.getHeight());
		if(gameOn)
		{

			//draw the grid
			for(int r=0;r<grid.length;r++)//loop for number of rows. grid.length=number of rows
			{
				for(int c=0;c<grid[r].length;c++)//grid[?].length=number of columns
				{
					if(grid[r][c]>0)
					{
						int num=(int)(Math.log(grid[r][c])/Math.log(2))-1;
						g.setColor(colors[Math.min(num, colors.length - 1)]);
					}
					else
					{
						g.setColor(new Color(255,150,40));
					}
					g.fillRect(400+100*c,100+100*r,100,100);


					g.setColor(Color.BLACK);
					g.drawRect(400+100*c,100+100*r,100,100);
				}
			}

			//draw the numbers
			g.setFont(font);
			for(int r=0;r<grid.length;r++)
			{
				for(int c=0;c<grid[r].length;c++)
				{
					if(grid[r][c]!=0)
					{
						if(grid[r][c]<10)
							g.drawString(""+grid[r][c],400+100*c+38,100+100*r+68);
						else if(grid[r][c]<100)
							g.drawString(""+grid[r][c],400+100*c+26,100+100*r+68);
						else if(grid[r][c]<1000)
							g.drawString(""+grid[r][c],400+100*c+16,100+100*r+68);
						else if(grid[r][c]<10000)
							g.drawString(""+grid[r][c],400+100*c+2,100+100*r+68);
						else
							g.drawString(""+grid[r][c],400+100*c-6,100+100*r+68);
					}
				}
			}

			//draw the scoreboard!!
			g.setColor(Color.BLACK);
			g.drawString("Score: "+score,50,150);
		}
		else
		{
			//draw the top ten scores
			g.setFont(font);
			g.setColor(Color.CYAN);
			g.drawString("Game Over!", 50, 150);
			g.drawString("Press N to start a new game", 50, 200);

			for(int x=0; x<10;x++)
			{
				g.setColor(Color.BLACK);
				g.drawString((x+1) + ": " + topTenNames[x], 650, 50+x*50);
				g.drawString("" + topTenScores[x], 900, 50+x*50);
			}

		}


	}
	public void setup()
	{
		grid=new int[4][4];
		merged=new boolean[4][4];
		gameOn = true;

		colors=new Color[16];
		colors[0]=Color.YELLOW;
		colors[1]=Color.WHITE;
		colors[2]=Color.CYAN;
		colors[3]=new Color(100,200,250);
		colors[4]=Color.ORANGE;
		colors[5]=Color.RED;
		colors[6]=Color.PINK;
		colors[7]=Color.GREEN;
		colors[8]=Color.LIGHT_GRAY;
		colors[9]=Color.MAGENTA;
		colors[10]=Color.BLUE;
		colors[11]=new Color(80,200,150);
		colors[12]=new Color(150,120,200);
		colors[13]=new Color(40,150,155);
		colors[14]=new Color(90,30,125);
		colors[15]=new Color(165,25,205);


		add2();
		add2();
		score=0;
	}
	public boolean isFull()
	{
		for(int r=0;r<grid.length;r++)
		{
			for(int c=0;c<grid[r].length;c++)
			{
				if(grid[r][c]==0)
					return false;
			}
		}
		return true;
	}



	public void add2()
	{
		//randomize two numbers - row and column
		int row;
		int col;
		do
		{
			row=(int)(Math.random()*4);
			col=(int)(Math.random()*4);

		}while(grid[row][col]!=0);


		grid[row][col]=2;
	}

	public boolean canMove()
	{
		if(!isFull())
			return true;

		//horizontal check for two equal adjacent squares
		for(int r=0;r<grid.length;r++)
		{
			for(int c=0;c<grid[0].length-1;c++)
			{
				if(grid[r][c]==grid[r][c+1])
					return true;
			}
		}

		//vertical check for two equal adjacent squares
		for(int c=0;c<grid[0].length;c++)
		{
			for(int r=0;r<grid.length-1;r++)
			{
				if(grid[r][c]==grid[r+1][c])
					return true;
			}
		}


		gameOn = false;
		highScores();
		return false;
	}

	public void highScores()
	{
		try
		{
			File file = new File("TopTen.txt");
			BufferedReader reader = new BufferedReader(new FileReader(file)); //reads the file line by line
			String text;
			int index=0;
			boolean notPlaced = true; //boolean if name is placed
			while( (text = reader.readLine()) !=null )
			{
				String[] pieces = text.split(" ");
				String oldName = pieces[0];

				int oldScore = Integer.parseInt(pieces[1]); //casts from string to integer (can't cast normally)
				if(notPlaced && score>oldScore)
				{
					topTenScores[index]=score;

					String name;
					do
					{
						name = JOptionPane.showInputDialog("Congratulations! You earned a high score! Enter a 3-character name:");
						if(name==null)
							return;
						if(name.length() !=3)
								JOptionPane.showMessageDialog(null, "Please enter exactly 3 characters.", "Invalid Input", JOptionPane.WARNING_MESSAGE);

					}while(name.length() !=3); //makes sure the name entered is 3 charecters

					//places the name on the high score list
					topTenNames[index] = name;
					notPlaced = false;
					index++;

				}
				if(index<10)
				{
					topTenScores[index]=oldScore;
					topTenNames[index]=oldName;
					index++;

				}

			}
			reader.close(); //it stops the text file from being read (To like save memory)

			String output = "";

			for(int x=0;x<10;x++)
			{
				output+=topTenNames[x] + " " + topTenScores[x];
				if(x<9)
					output+="\n";

		}

		BufferedWriter writer = new BufferedWriter(new FileWriter(file));
		writer.write(output);
		writer.close();

	}


		catch(IOException e)
		{
			e.printStackTrace();
		}
	}

	public void keyPressed(KeyEvent e)
	{
		//System.out.println(e.getKeyCode());
		//left-37, up-38, right-39, down-40
		// N is 78

		if(gameOn && e.getKeyCode()==KeyEvent.VK_E)
			cheatOn = !cheatOn;


		if(!gameOn && e.getKeyCode() == KeyEvent.VK_N) //if you press N
			setup(); //restarts the game again

		if(gameOn && canMove())
		{

		if( cheatOn || (e.getKeyCode()>=KeyEvent.VK_LEFT && e.getKeyCode()<=KeyEvent.VK_DOWN))
		{
			// Save grid state to detect if move changed anything
			int[][] gridCopy = new int[4][4];
			for (int r = 0; r < 4; r++)
				for (int c = 0; c < 4; c++)
					gridCopy[r][c] = grid[r][c];
			switch(e.getKeyCode())
			{
				case KeyEvent.VK_LEFT://left
					for(int r=0;r<grid.length;r++)
					{
						for(int c=1;c<grid[r].length;c++)
						{
							int x=c;
							while(x>0 && grid[r][x-1]==0)
							{
								grid[r][x-1]=grid[r][x];
								grid[r][x]=0;
								x--;
							}
							if(x>0 && !merged[r][x-1] && grid[r][x-1]==grid[r][x])
							{
								grid[r][x-1]+=grid[r][x];
								merged[r][x-1]=true;
								grid[r][x]=0;
								score+=grid[r][x-1];
							}
						}
					}
					break;
				case KeyEvent.VK_UP://up
					for(int c=0;c<grid[0].length;c++)
					{
							for(int r=1;r<grid.length;r++)
							{
								int x=r;
								while(x>0 && grid[x-1][c]==0)
								{
									grid[x-1][c]=grid[x][c];
									grid[x][c]=0;
									x--;
								}
								if(x>0 && !merged[x-1][c] && grid[x-1][c]==grid[x][c])
								{
									grid[x-1][c]*=2;
									merged[x-1][c]=true;
									grid[x][c]=0;
									score+=grid[x-1][c];
								}
							}
						}

					break;
					case KeyEvent.VK_RIGHT://right
						for(int r=0;r<grid.length;r++)
						{
							for(int c=2;c>=0;c--)
							{
								int x=c;
								while(x<3 && grid[r][x+1]==0)
								{
									grid[r][x+1]=grid[r][x];
									grid[r][x]=0;
									x++;
								}
								if(x<3 && !merged[r][x+1] && grid[r][x+1]==grid[r][x])
								{
									grid[r][x+1]+=grid[r][x];
									merged[r][x+1]=true;
									grid[r][x]=0;
									score+=grid[r][x+1];
								}


							}
						}


						break;
					case KeyEvent.VK_DOWN://down
						for(int c=0;c<grid[0].length;c++)
						{
							for(int r=2;r>=0;r--)
							{
								int x=r;
								while(x<3 && grid[x+1][c]==0)
								{
									grid[x+1][c]=grid[x][c];
									grid[x][c]=0;
									x++;
								}
								if(x<3 && !merged[x+1][c] && grid[x+1][c]==grid[x][c])
								{
									grid[x+1][c]*=2;
									merged[x+1][c]=true;
									grid[x][c]=0;
									score+=grid[x+1][c];
								}
							}
						}



						break;
				}

				merged=new boolean[4][4];
				// Only spawn new tile if the grid actually changed
				boolean changed = false;
				for (int r = 0; r < 4 && !changed; r++)
					for (int c = 0; c < 4 && !changed; c++)
						if (grid[r][c] != gridCopy[r][c])
							changed = true;
				if(changed && !isFull())
					add2();
			}
			repaint();
		}
	}


	public void keyReleased(KeyEvent e)
	{

	}

	public void keyTyped(KeyEvent e)
	{

	}
	public static void main(String[] args)
	{
		Game2048 app=new Game2048();
	}

}

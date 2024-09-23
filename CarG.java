import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.IOException;
import java.util.Random;
import java.util.concurrent.TimeUnit;


public class CarG extends JFrame implements KeyListener, ActionListener {

    private int num1 = 400;
    private int roadmove = 0;
    private int xpos = 250;
    private int ypos = 700;
    private ImageIcon car, car1;
    private int tree1ypos = 400, tree2ypos = -200, tree3ypos = -500, tree4ypos = 100;

    Random r = new Random();

    private int x=r.nextInt(6);
    private int y=r.nextInt(5);
    private int c=x+y;
    private int carxpos[] = { 100, 250 };// set of x pos
    private int carypos[] = { -240, -240};// set of y pos
    private int cxpos1 = r.nextInt(2); // x pos of my car
    private int cypos1 = r.nextInt(2);

    
    

    int x1pos = carxpos[cxpos1];
   
    int y1pos = carypos[cypos1];
   

    int score = 0;
    int delay = 200;
    int speed = 40;

    private ImageIcon tree1, tree2;
    private boolean gameover = false, paint = false;

    public CarG(String title) {
        super(title);
        setBounds(300, 10, 500, 700);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setFocusable(true);
        setResizable(false);
        addKeyListener(this);
    }

    public void paint(Graphics g) {
        g.setColor(Color.green);
        g.fillRect(0, 0, 500, 700);
        g.setColor(Color.gray);
        g.fillRect(100, 0, 300, 700);

        // roadlines
        if (roadmove == 0) {
            for (int i = 0; i <= 700; i += 100) {
                g.setColor(Color.white);
                g.fillRect(250, i, 10, 70);
            }
            roadmove = 1;
        }
        // road lines for the next frame
        else if (roadmove == 1) {
            for (int i = 50; i <= 700; i += 100) {
                g.setColor(Color.white);
                g.fillRect(250, i, 10, 70);
            }
            roadmove = 0;

        }
        try {
            tree1 = new ImageIcon(ImageIO.read(getClass().getResource("tree.png")));
            tree2 = new ImageIcon(ImageIO.read(getClass().getResource("tree.png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
        tree1.paintIcon(this, g, 0, tree1ypos);
        num1 = r.nextInt(500);
        tree1ypos += 50;
        tree2.paintIcon(this, g, 0, tree2ypos);
        num1 = r.nextInt(500);
        tree2ypos += 50;
        tree1.paintIcon(this, g, 400, tree3ypos);
        tree3ypos += 50;
        tree2.paintIcon(this, g, 600, tree4ypos);
        tree4ypos += 50;

        if (tree1ypos > 700) {
            num1 = r.nextInt(500);
            tree1ypos = -num1; // reset the pos for tree
        }
        if (tree2ypos > 700) {
            num1 = r.nextInt(500);
            tree2ypos = -num1; 
        }
        if (tree3ypos > 700) {
            num1 = r.nextInt(500);
            tree3ypos = -num1; 
        }
        if (tree4ypos > 700) {
            num1 = r.nextInt(500);
            tree4ypos = -num1; 
        }

        try {
            car = new ImageIcon(ImageIO.read(getClass().getResource("gamecar1.png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
        car.paintIcon(this, g, xpos, ypos);
        ypos = -40;
        if (ypos < 500)
            ypos = 500;

        try {
            car1 = new ImageIcon(ImageIO.read(getClass().getResource("slate-removebg-preview (1).png")));
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        car1.paintIcon(this, g, x1pos, y1pos);

        g.setFont(new Font("New Times Roman", Font.BOLD, 25));
        g.drawString( x+ " + " +y, x1pos+40, y1pos+75);
        

        y1pos += 5;
        

        if (y1pos > 700) {
            cxpos1++;

            if (cxpos1 > 2) {
                cxpos1 = 0;
            }

           if(cxpos1==0)
           {
            x1pos=carxpos[cxpos1];
            cypos1=0;
            y1pos=carypos[cypos1] ;

            x=r.nextInt(6);
            y=r.nextInt(5);
            c=x+y;
           }
           if(cxpos1==1)
            {

                x1pos=carxpos[cxpos1];
                cypos1=0;
                y1pos=carypos[cypos1] ;

                x=r.nextInt(6);
                y=r.nextInt(5);
                c=x+y;

            }
        }

        

        
       

        if (y1pos < ypos && y1pos + 175 > ypos && x1pos == xpos) {
            gameover = true;
        }
        
        if (gameover) {
            g.setColor(Color.green);
            g.fillRect(100, 210, 300, 200);
            g.setColor(Color.darkGray);
            g.setFont(new Font("New Times Roman", Font.BOLD, 50));
            g.drawString("Game Over !", 130, 270);
            g.setColor(Color.white);
            g.setFont(new Font("New Times Roman", Font.BOLD, 30));
            g.drawString("Press Enter to Restart", 110, 340);
            if (!paint) {
                repaint();
                paint = true;
            }
        } else {
            repaint();
        }
        
        try {
            TimeUnit.MICROSECONDS.sleep(delay);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        c=x+y;
        

    }
    

    @Override
    public void actionPerformed(ActionEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'actionPerformed'");
    }

    @Override
    public void keyTyped(KeyEvent e) {
        char ans = e.getKeyChar();

        int fans = Integer.parseInt(String.valueOf(ans));
        
        
            if(fans == c && !gameover)
            {
              xpos+=150;
            if(xpos>250)
            {
                xpos=100;
            }
             }
        }
    
    


    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT && !gameover) {
            xpos -= 150;
            if (xpos < 100) {
                xpos = 100;
            }
        }
        if (e.getKeyCode() == KeyEvent.VK_RIGHT && !gameover) {
            xpos += 150;
            if (xpos > 250) {
                xpos = 250;
            }
        }
        
        if (e.getKeyCode() == KeyEvent.VK_ENTER && gameover) {
            gameover = false;
            paint = false;
            x=r.nextInt(6);
            y=r.nextInt(5);
            c=x+y;
            cxpos1 = r.nextInt(2);
            cxpos1 = r.nextInt(2);
            x1pos=carxpos[cxpos1];
            cypos1=r.nextInt(2);
            y1pos = carypos[cypos1];
            x1pos = carxpos[cxpos1];
            speed = 90;
            score = 0;
            delay = 100;
            xpos = 250;
            ypos = 700;
            repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'keyReleased'");
    }

}

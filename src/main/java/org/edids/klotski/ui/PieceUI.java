package org.edids.klotski.ui;

import org.edids.klotski.Board;
import org.edids.klotski.Piece;
import org.edids.klotski.MovedPieceListener;
import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;

public class PieceUI extends JButton implements MouseListener, MovedPieceListener
{
    public Piece piece;
    public static final int cellSize=100;
	@SuppressWarnings("javadoc")
    private int startX, startY; //used for drag drop

    private int imageX, imageY; //used for image paint

    /**
     * Crea una nuova istanza di PieceUI utilizzando un oggetto Piece specificato.
     *
     * @param p il pezzo da rappresentare graficamente
     */
    public PieceUI(Piece p)
    {
        super();
        this.piece = p;
        updateBounds();
        addMouseListener(this);
        piece.addMovedPieceListener(this);
    }

    /**
     * Aggiorna i limiti del componente grafico corrispondenti alle dimensioni e posizioni del pezzo.
     */
    private void updateBounds()
    {
        setBounds(piece.getX() * cellSize,piece.getY() *cellSize,piece.getWidth() * cellSize,piece.getHeight() * cellSize);
        setBackground(backgroundColor.get(piece.getType()));
        setForeground(foregroundColor.get(piece.getType()));
        if (imageX == 0 && woodTexture != null)
        {
            imageX = -(int)(Math.random() * (woodTexture.getWidth() - getWidth()));
            imageY = -(int)(Math.random() * (woodTexture.getHeight() - getHeight()));
        }
    }
    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mousePressed(MouseEvent e)
    {
        startX = e.getX();
        startY = e.getY();
    }

    @Override
    public void mouseReleased(MouseEvent e)
    {
        int deltaX = e.getX() - startX;
        int deltaY = e.getY() - startY;
        //scelgo solo il movimento maggiore fra verticale ed orrizzontale
        if (Math.abs(deltaX) >= Math.abs(deltaY))
        {
            if (deltaX != 0)
            {
                deltaX = deltaX / Math.abs(deltaX);
                deltaY = 0;
            }
        }
        else
        {
            if (deltaY != 0)
                deltaY = deltaY / Math.abs(deltaY);
            deltaX = 0;
        }

        if (((BoardUI)getParent()).canMove(piece ,deltaX, deltaY ))     //mancava
            ((BoardUI)getParent()).getBoard().movePiece(piece,new Board.Coord(deltaX, deltaY));
    }

    @Override
    public boolean equals(Object o)
    {
        return this.piece.equals(o);
    }

    /**
     * Esegue lo spostamento del pulsante in maniera fluida per rendere l'animazione più gradevole.
     *
     * @param duration la durata dell'animazione in millisecondi
     */
    private void  moveButtonSmoothly (int duration)
    {
        startX = getX();
        startY = getY();
        final int steps = duration / 10,
                destX = piece.getX()*cellSize,
                destY = piece.getY()*cellSize,
                destW = piece.getWidth()*cellSize,
                destH = piece.getHeight() * cellSize,
                startW = getWidth(),
                startH = getHeight();
        Timer timer = new Timer(10, new ActionListener()
        {
            private int count = 0;
            @Override
            public void actionPerformed(ActionEvent e)
            {
                if (count < steps)
                {
                    int deltaX = getX() + (destX - getX() )/2;
                    int deltaY = getY() + (destY - getY() )/2;
                    setBounds(startX + ((destX- startX) * count)/steps,
                            startY + ((destY- startY) * count)/steps,
                            startW + ((destW- startW) * count)/steps,
                            startH + ((destH- startH) * count)/steps
                            );
                    count++;
                }
                else
                {
                    setLocation(destX, destY);
                    ((Timer) e.getSource()).stop(); // Stop the timer when the button reaches the target position
                    updateBounds();
                }
            }
        });
        timer.start();
    }

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    @Override
    public void pieceMoved()
    {
        moveButtonSmoothly(100);
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        g.drawImage(woodTexture, imageX, imageY,this);
    }

    static BufferedImage woodTexture = null;
    static
    {
		try {
			woodTexture = ImageIO.read(new File("res/wood.png"));
		}catch (IOException e)
		{
			e.printStackTrace();
		}
        try
        {
	        if (woodTexture == null)
				woodTexture = ImageIO.read(new URL("https://github.com/DanishDevPD/edids_depository/blob/main/wood.png?raw=true"));
        }
        catch (IOException e)
        {
	        System.out.println("Caricamento da github fallito");
	        e.printStackTrace();
        }
    }

    private static final HashMap<Character,Color> backgroundColor = new HashMap<Character, Color>();
    private static final HashMap<Character,Color> foregroundColor = new HashMap<Character, Color>();
    static
    {
        backgroundColor.put('.',Color.green);
        foregroundColor.put('.',Color.green.darker());

        backgroundColor.put('-',Color.yellow);
        foregroundColor.put('-',Color.yellow.darker());

        backgroundColor.put('|',Color.blue);
        foregroundColor.put('|',Color.blue.darker());

        backgroundColor.put('#',Color.red);
        foregroundColor.put('#',Color.red.darker());

    }
}

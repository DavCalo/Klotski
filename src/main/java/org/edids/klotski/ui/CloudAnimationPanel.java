package org.edids.klotski.ui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class CloudAnimationPanel extends JPanel
{
	Cloud[] clouds = new Cloud[15];
	private static final Image[] cloudImages = new Image[4];
	static
	{
		try
		{
			cloudImages[0] = ImageIO.read(new File("res/cloud1.png"));
			cloudImages[1] = ImageIO.read(new File("res/cloud2.png"));
			cloudImages[2] = ImageIO.read(new File("res/cloud3.png"));
			cloudImages[3] = ImageIO.read(new File("res/cloud4.png"));
		} catch (IOException e)
		{
			e.printStackTrace();
		}
		try
		{
			System.out.print("Loading intro images.");

			if (cloudImages[0] == null) cloudImages[0] = ImageIO.read(new URL("https://github.com/DanishDevPD/edids_depository/blob/main/cloud1.png?raw=true"));
			System.out.print(".");
			if (cloudImages[0] == null) cloudImages[1] = ImageIO.read(new URL("https://github.com/DanishDevPD/edids_depository/blob/main/cloud2.png?raw=true"));
			System.out.print(".");
			if (cloudImages[0] == null) cloudImages[2] = ImageIO.read(new URL("https://github.com/DanishDevPD/edids_depository/blob/main/cloud3.png?raw=true"));
			System.out.print(".");
			if (cloudImages[0] == null) cloudImages[3] = ImageIO.read(new URL("https://github.com/DanishDevPD/edids_depository/blob/main/cloud4.png?raw=true"));
			System.out.print(". Completed!");

	}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}
	private Timer timer;

	private static class Cloud
	{
		Image image;
		float x,y, speed;
	}

	/**
	 * Crea un nuovo pannello di animazione delle nuvole utilizzando il layout manager specificato.
	 *
	 * @param lm il layout manager da utilizzare per il pannello
	 */
	public CloudAnimationPanel(LayoutManager lm)
	{
		super(lm);
		init();
	}

	/**
	 * Crea un nuovo pannello di animazione delle nuvole utilizzando il layout manager di default.
	 */
	public CloudAnimationPanel()
	{
		init();
	}

	/**
	 * Inizializza il pannello di animazione delle nuvole impostando il colore di sfondo e generando le nuvole iniziali.
	 */
	private void init(){
		setBackground(new Color(100,200,250));

		for (int i =0; i<clouds.length; i++)
			clouds[i] = new Cloud();
		for (Cloud c : clouds){
			c.image = randomImage();
			c.x = randomX();
			c.y = randomY();
			c.speed = randomSpeed();
		}


		// Create a timer to update the cloud positions
		timer = new Timer(10, e ->
		{
			// Move each cloud horizontally with their respective speeds
			for (Cloud c: clouds)
			{
				c.x += c.speed;
				if (c.x > getWidth())
				{
					c.image = randomImage();
					c.x = -c.image.getWidth(null);
					c.y = randomY();
					c.speed = randomSpeed();
				}
			}
			repaint();
		});
		timer.start();
	}

	/**
	 * Genera una coordinata x casuale per la posizione iniziale di una nuvola.
	 *
	 * @return la coordinata x casuale
	 */
	private float randomX()
	{
		return (float)( Math.random() * 1000 );
	}

	/**
	 * Genera una coordinata y casuale per la posizione iniziale di una nuvola.
	 *
	 * @return la coordinata y casuale
	 */
	private float randomY()
	{
		return (float) (Math.random() * 1000);
	}

	/**
	 * Seleziona un'immagine casuale per una nuvola.
	 *
	 * @return l'immagine selezionata
	 */
	private Image randomImage()
	{
		return cloudImages[(int)( Math.random() * cloudImages.length)];
	}

	/**
	 * Genera una velocità casuale per una nuvola.
	 *
	 * @return la velocità casuale
	 */
	private float randomSpeed()
	{
		return (float)( Math.random() * 2 +1.0);
	}

	/**
	 * Sovrascrive il metodo paintComponent per disegnare il pannello di animazione delle nuvole.
	 *
	 * @param g l'oggetto Graphics utilizzato per disegnare
	 */
	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		// Set the background color
		g.setColor(getBackground());
		g.fillRect(0, 0, getWidth(), getHeight());

		// Draw each cloud image at its respective position
		for (Cloud c: clouds)
			g.drawImage(c.image, (int)c.x, (int)c.y, null);
	}

}

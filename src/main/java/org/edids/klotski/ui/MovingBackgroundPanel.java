package org.edids.klotski.ui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class MovingBackgroundPanel extends JPanel
{
	private int backgroundX;
	private int backgroundY;

	/**
	 * Crea una nuova istanza di un pannello con sfondo in movimento.
	 *
	 * @param lm il layout manager da utilizzare nel pannello
	 */
	public MovingBackgroundPanel(LayoutManager lm)
	{
		super(lm);
		this.backgroundX = 0;
		this.backgroundY = 0;
	}

	/**
	 * Sovrascrive il metodo paintComponent per disegnare il pannello con lo sfondo in movimento.
	 *
	 * @param g il contesto grafico
	 */
	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);

		// Clear the panel
		g.clearRect(0, 0, getWidth(), getHeight());

		// Draw the background image
		g.drawImage(cloudsTexture, backgroundX, backgroundY, null);

		// Draw the background image again to the right
		g.drawImage(cloudsTexture, backgroundX + cloudsTexture.getWidth(), backgroundY, null);
		g.drawImage(cloudsTexture, backgroundX + 2*cloudsTexture.getWidth(), backgroundY, null);

		try
		{
			// Pause for 10 milliseconds
			Thread.sleep(10);
		}
		catch (InterruptedException e)
		{
			e.printStackTrace();
		}

		// Move the background
		backgroundX--;

		// Reset the background position if it goes off-screen
		if (backgroundX <= -getWidth())
		{
			backgroundX = 0;
		}

		// Schedule a repaint
		repaint();
	}

	// Carica l'immagine di sfondo
	private static BufferedImage cloudsTexture = null;
	static
	{
		try
		{
			cloudsTexture = ImageIO.read(new java.io.File("res/clouds.png"));
		}
		catch (IOException e)
		{
			e.printStackTrace();
		}
	}
}

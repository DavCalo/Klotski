package org.edids.klotski.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class FireworksAnimation extends JButton implements ActionListener
{
	private List<Firework> fireworks;
	private boolean showText;
	private int textOpacity;

	/**
	 * Crea una nuova istanza dell'animazione dei fuochi d'artificio.
	 */
	public FireworksAnimation()
	{
		fireworks = new ArrayList<>();
		setPreferredSize(new Dimension(400, 500));
		setBackground(Color.BLACK);
		createFireworks();
		showText = false;
		textOpacity = 0;
		addActionListener(this);
	}

	/**
	 * Avvia l'animazione dei fuochi d'artificio.
	 */
	public void startAnimation()
	{
		fireworks = new ArrayList<>();
		createFireworks();
		showText = false;
		textOpacity = 0;
		Timer timer = new Timer(30, e ->
		{
			updateFireworks();
			repaint();
		});
		timer.start();
	}

	/**
	 * Resetta l'animazione dei fuochi d'artificio.
	 */
	public void resetAnimation()
	{
		fireworks.clear();
		createFireworks();
		showText = false;
		textOpacity = 0;
	}

	/**
	 * Genera i fuochi d'artificio iniziali.
	 */
	private void createFireworks()
	{
		Random random = new Random();
		int numFireworks = 5;
		int maxFireworkHeight = getPreferredSize().height - 100;
		for (int i = 0; i < numFireworks; i++)
		{
			int x = random.nextInt(getPreferredSize().width);
			int y = random.nextInt(maxFireworkHeight) + 100;
			Color color = getRandomColor();
			fireworks.add(new Firework(x, y, color));
		}
	}

	/**
	 * Aggiorna lo stato dei fuochi d'artificio.
	 */
	private void updateFireworks()
	{
		fireworks.removeIf(Firework::isExploded);
		fireworks.forEach(Firework::update);

		if (fireworks.isEmpty() && !showText)
		{
			showText = true;
			Timer textTimer = new Timer(30, e ->
			{
				if (textOpacity < 255)
				{
					textOpacity += 5;
					repaint();
				}
			});
			textTimer.setInitialDelay(1000);
			textTimer.start();
		}
	}

	/**
	 * Genera un colore casuale.
	 *
	 * @return il colore casuale generato
	 */
	private static Color getRandomColor()
	{
		Random random = new Random();
		int red = random.nextInt(256);
		int green = random.nextInt(256);
		int blue = random.nextInt(256);
		return new Color(red, green, blue);
	}

	/**
	 * Sovrascrive il metodo paintComponent per disegnare l'animazione dei fuochi d'artificio.
	 *
	 * @param g l'oggetto Graphics utilizzato per disegnare
	 */
	@Override
	protected void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		for (Firework firework : fireworks)
			firework.draw(g);

		if (showText)
		{
			Graphics2D g2d = (Graphics2D) g.create();
			g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

			Font font = new Font("Arial", Font.BOLD, 150);
			g2d.setFont(font);

			FontMetrics fm = g2d.getFontMetrics();
			int textWidth = fm.stringWidth("YOU WIN");
			int textHeight = fm.getHeight();

			int centerX = getWidth() / 2;
			int centerY = getHeight() / 2;

			int x = centerX - textWidth / 2;
			int y = centerY + textHeight / 2;

			g2d.setColor(new Color(255, 255, 255, textOpacity));
			g2d.drawString("YOU WIN", x, y);

			g2d.dispose();
		}
	}

	/**
	 * Gestisce l'evento di click sul pulsante di reset.
	 *
	 * @param e l'evento di click
	 */
	@Override
	public void actionPerformed(ActionEvent e)
	{
		resetAnimation();
	}

	private static class Firework
	{
		private static final int GRAVITY = 1;
		private static final int MAX_VELOCITY = 10;
		private static final int MAX_PARTICLES = 100;
		private static final int MAX_EXPLOSION_VELOCITY = 5;
		private static final Random random = new Random();

		private int x;
		private int y;
		private int velocityX;
		private int velocityY;
		private Color color;
		private boolean exploded;
		private List<Particle> particles;

		/**
		 * Crea una nuova istanza di un fuoco d'artificio.
		 *
		 * @param x     la coordinata x del fuoco d'artificio
		 * @param y     la coordinata y del fuoco d'artificio
		 * @param color il colore del fuoco d'artificio
		 */
		public Firework(int x, int y, Color color)
		{
			this.x = x;
			this.y = y;
			this.color = color;
			velocityX = random.nextInt(MAX_VELOCITY * 2) - MAX_VELOCITY;
			velocityY = -(random.nextInt(MAX_VELOCITY) + 5);
			particles = new ArrayList<>();
		}

		/**
		 * Aggiorna lo stato del fuoco d'artificio.
		 */
		public void update()
		{
			if (!exploded)
			{
				x += velocityX;
				y += velocityY;
				velocityY += GRAVITY;
				if (velocityY >= 0)
				{
					exploded = true;
					explode();
				}
			}
			else
			{
				particles.removeIf(Particle::isFaded);
				particles.forEach(Particle::update);
			}
		}

		/**
		 * Genera l'esplosione del fuoco d'artificio creando le particelle.
		 */
		public void explode()
		{
			for (int i = 0; i < MAX_PARTICLES; i++)
			{
				double angle = Math.toRadians(i * (360.0 / MAX_PARTICLES));
				int particleVelocityX = (int) (Math.cos(angle) * MAX_EXPLOSION_VELOCITY);
				int particleVelocityY = (int) (Math.sin(angle) * MAX_EXPLOSION_VELOCITY);
				particles.add(new Particle(x, y, particleVelocityX, particleVelocityY, color));
			}
			for (int i = 0; i < MAX_PARTICLES; i++)
			{
				int particleVelocityX = random.nextInt(MAX_EXPLOSION_VELOCITY * 2) - MAX_EXPLOSION_VELOCITY;
				int particleVelocityY = random.nextInt(MAX_EXPLOSION_VELOCITY * 2) - MAX_EXPLOSION_VELOCITY;
				particles.add(new Particle(x, y, particleVelocityX, particleVelocityY, color));
			}
		}

		/**
		 * Verifica se il fuoco d'artificio è esploso e tutte le particelle si sono esaurite.
		 *
		 * @return true se il fuoco d'artificio è esploso e tutte le particelle si sono esaurite, false altrimenti
		 */
		public boolean isExploded() {
			return exploded && particles.isEmpty();
		}

		/**
		 * Disegna il fuoco d'artificio e le sue particelle sul contesto grafico.
		 *
		 * @param g il contesto grafico
		 */
		public void draw(Graphics g)
		{
			g.setColor(color);
			if (!exploded)
				g.fillOval(x, y, 5, 5);
			else
			{
				for (Particle particle : particles)
					particle.draw(g);
			}
		}
	}

	private static class Particle
	{
		private static final int FADE_RATE = 5;
		private static final int PARTICLE_SIZE = 2;

		private int x;
		private int y;
		private int velocityX;
		private int velocityY;
		private Color color;
		private int alpha;

		/**
		 * Crea una nuova istanza di una particella.
		 *
		 * @param x           la coordinata x della particella
		 * @param y           la coordinata y della particella
		 * @param velocityX   la velocità orizzontale della particella
		 * @param velocityY   la velocità verticale della particella
		 * @param color       il colore della particella
		 */
		public Particle(int x, int y, int velocityX, int velocityY, Color color)
		{
			this.x = x;
			this.y = y;
			this.velocityX = velocityX;
			this.velocityY = velocityY;
			this.color = color;
			alpha = 255;
		}

		/**
		 * Aggiorna lo stato della particella.
		 */
		public void update()
		{
			x += velocityX;
			y += velocityY;
			alpha -= FADE_RATE;
		}

		/**
		 * Verifica se la particella è completamente dissolta.
		 *
		 * @return true se la particella è completamente dissolta, false altrimenti
		 */
		public boolean isFaded() {
			return alpha <= 0;
		}

		/**
		 * Disegna la particella sul contesto grafico.
		 *
		 * @param g il contesto grafico
		 */
		public void draw(Graphics g)
		{
			g.setColor(new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha));
			g.fillOval(x, y, PARTICLE_SIZE, PARTICLE_SIZE);
		}
	}

}

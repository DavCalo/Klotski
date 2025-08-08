package org.edids.klotski.ui;

import org.edids.klotski.Board;
import org.edids.klotski.MovedPieceListener;
import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class GameUI extends JFrame implements ActionListener, MovedPieceListener
{
	private static String standardConfig = "|0 #1 |3 |8 -9 |11 .13 .14 .16 .19";
	private String startConfig = standardConfig;
	private JLabel counterLabel = new JLabel();
	private BoardUI myBoard = new BoardUI(standardConfig);
	private JPanel panelMenu = new CloudAnimationPanel(new BorderLayout());
	private JPanel panelGame = new CloudAnimationPanel(new BorderLayout(20,20)),
			panelCommandsSX = new JPanel(new GridLayout(10, 1, 10, 10)),
			panelCommandsDX = new JPanel(new GridLayout(10, 1, 10, 10)),
			panelYouWin = new JPanel(new BorderLayout());
	private JButton startButton = customButton("Nuova Partita"),
			undoButton = customButton("Back"),
			bestMoveButton = customButton("Best move"),
			pauseButton = customButton("Metti in pausa"),
			resetButton = customButton("Reset"),
			configButton[] =
			{
					customButton("Configuration 1"),
					customButton("Configuration 2"),
					customButton("Configuration 3"),
					customButton("Configuration 4"),
			};
	private JLabel titleLabel = new JLabel("KLOTSKI");
	private JButton loadButton = customButton("Riprendi partita");
	private FireworksAnimation loShowFinale = new FireworksAnimation();
	private CardLayout cardLayout = new CardLayout();
	private JPanel cards = new JPanel(cardLayout);

	/**
	 * Costruttore della classe GameUI. Crea l'interfaccia utente del gioco Klotski.
	 */
	public GameUI()
	{
		super("Klotski!");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		cards.setBorder(new EmptyBorder(5, 5, 5, 5));
		panelGame.setBorder(new EmptyBorder(5, 5, 5, 5));
		setMinimumSize(new Dimension(900,620));
		myBoard.getBoard().addMovedPieceListener(this);
		panelCommandsSX.add(configButton[0]);
		panelCommandsSX.add(configButton[1]);
		panelCommandsSX.add(configButton[2]);
		panelCommandsSX.add(configButton[3]);
		panelCommandsSX.setOpaque(false);
		panelCommandsDX.add(undoButton);
		panelCommandsDX.add(bestMoveButton);
		panelCommandsDX.add(pauseButton);
		panelCommandsDX.add(resetButton);
		panelCommandsDX.setOpaque(false);
		panelGame.add(counterLabel, BorderLayout.SOUTH);
		panelGame.setOpaque(false);
		Font font = counterLabel.getFont();
		Font newFont = font.deriveFont(font.getSize() + 10f); // Increase the font size by 10
		counterLabel.setFont(newFont);
		titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 46f));
		titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
		panelMenu.setBorder(new EmptyBorder(100, 150, 100, 150));
		panelMenu.add(titleLabel, BorderLayout.NORTH);
		JPanel pulsantiSotto = new JPanel(new FlowLayout());
		pulsantiSotto.setOpaque(false);
		pulsantiSotto.add(startButton);
		pulsantiSotto.add(loadButton);
		panelMenu.add(pulsantiSotto, BorderLayout.SOUTH);
		panelMenu.setBackground(new Color(51, 153, 255));
		JPanel centerBoard = new JPanel(new FlowLayout());
		centerBoard.add(myBoard);
		centerBoard.setOpaque(false);
		panelGame.add(centerBoard, BorderLayout.CENTER);
		panelGame.add(panelCommandsDX, BorderLayout.EAST);
		panelGame.add(panelCommandsSX, BorderLayout.WEST);
		panelYouWin.add(loShowFinale, BorderLayout.CENTER);
		loShowFinale.addActionListener(this);
		cards.add(panelMenu, "MENU");
		cards.add(panelGame, "GAME");
		cards.add(panelYouWin, "YOU WIN");
		add(cards, BorderLayout.CENTER);
		setSize(800, 600);
		setVisible(true);
	}

	/**
	 * Crea un JButton personalizzato con il testo specificato.
	 *
	 * @param text il testo del pulsante
	 * @return il JButton personalizzato
	 */
	private JButton customButton(String text)
	{
		JButton myButton = new JButton(text);
		Border border = BorderFactory.createLineBorder(Color.BLACK, 3);
		myButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		myButton.setPreferredSize(new Dimension(200, 30));
		myButton.setMaximumSize(new Dimension(200, 30));
		myButton.setForeground(Color.BLACK);
		myButton.setBackground(Color.LIGHT_GRAY);
		myButton.setFocusPainted(false);
		myButton.setFont(myButton.getFont().deriveFont(Font.BOLD, 16f));
		myButton.setBorder(border);
		myButton.addActionListener(this);
		return myButton;
	}

	/**
	 * Mostra l'interfaccia utente di fine gioco.
	 */
	private void gameEndShow()
	{
		System.out.println("Hai vinto!");
		cardLayout.show(cards, "YOU WIN");
		loShowFinale.startAnimation();
	}

	/**
	 * Aggiorna l'etichetta del contatore delle mosse e abilita/disabilita il pulsante di annullamento
	 * delle mosse in base al numero di mosse effettuate. Se la condizione di vittoria del gioco è soddisfatta,
	 * viene visualizzata la schermata di fine gioco.
	 */
	@Override
	public void pieceMoved()
	{
		reloadCounter();
		undoButton.setEnabled(myBoard.board.getNumberOfMoves() > 0);
		if (myBoard.board.winCondition())
			gameEndShow();
	}

	/**
	 * Aggiorna l'etichetta del contatore delle mosse con il numero di mosse effettuate fino a quel momento.
	 */
	private void reloadCounter()
	{
		counterLabel.setText("Numero di mosse: " + myBoard.board.getNumberOfMoves());
	}

	/**
	 * Sostituisce la BoardUI corrente con una nuova.
	 *
	 * @param newBoard la nuova BoardUI
	 */
	private void replaceBoard(BoardUI newBoard)
	{
		Container parent = myBoard.getParent();
		parent.remove(myBoard);
		myBoard = newBoard;
		parent.add(myBoard, BorderLayout.CENTER);
		myBoard.board.addMovedPieceListener(this);
		revalidate(); // Aggiorna il layout della finestra
		repaint(); // Ridisegna la finestra
	}

	/**
	 * Ricarica la configurazione specificata.
	 *
	 * @param config la nuova configurazione
	 */
	private void reloadConfiguration(String config)
	{
		replaceBoard(new BoardUI(config));
	}

	/**
	 * Salva la partita corrente su file e mette in pausa il gioco.
	 */
	private void saveAndPause()
	{
		save();
		cardLayout.show(cards, "MENU");
	}

	/**
	 * Salva la Board corrente su file.
	 */
	public void save()
	{
		try
		{
			FileOutputStream fileOut = new FileOutputStream("nomefile.ser");
			ObjectOutputStream out = new ObjectOutputStream(fileOut);
			out.writeObject(myBoard.board);
			out.close();
			fileOut.close();
			System.out.println("L'oggetto è stato salvato su file.");
		}
		catch (IOException ex)
		{
			ex.printStackTrace();
		}
	}

	/**
	 * Carica una partita salvata precedentemente da file.
	 */
	public void load()
	{
		try
		{
			FileInputStream fileIn = new FileInputStream("nomefile.ser");
			ObjectInputStream in = new ObjectInputStream(fileIn);
			Board newBoard = (Board) in.readObject();
			System.out.println(newBoard);
			in.close();
			fileIn.close();
			replaceBoard(new BoardUI(newBoard));
			cardLayout.show(cards, "GAME");
		}
		catch (Exception exc)
		{
			exc.printStackTrace();
		}
	}

	/**
	 * Resetta il gioco alla configurazione iniziale.
	 */
	public void reset()
	{
		reloadConfiguration(startConfig);
		reloadCounter();
		undoButton.setEnabled(false);
	}

	/**
	 * Gestisce gli eventi generati dai pulsanti e altri componenti dell'interfaccia utente.
	 *
	 * @param e l'evento generato
	 */
	@Override
	public void actionPerformed(ActionEvent e)
	{
		if (e.getSource() == configButton[0])
		{
			startConfig = "|0 #1 |3 |8 -9 |11 .13 .14 .16 .19";
			reloadConfiguration(startConfig);
			cardLayout.show(cards, "GAME");
			reloadCounter();
			undoButton.setEnabled(false);
		}
		if (e.getSource() == configButton[1])
		{
			startConfig = "|0 #1 |3 .8 -9 .11 |12 .13 .14 |15";
			reloadConfiguration(startConfig);
			cardLayout.show(cards, "GAME");
			reloadCounter();
			undoButton.setEnabled(false);
		}
		if (e.getSource() == configButton[2])
		{
			startConfig = "#1 |4 |7 |9 |10 .12 .15 -16 .18 .19";
			reloadConfiguration(startConfig);
			cardLayout.show(cards, "GAME");
			reloadCounter();
			undoButton.setEnabled(false);
		}
		if (e.getSource() == configButton[3])
		{
			startConfig = "|0 |3 |8 |11 .9 .10 .13 .14 -17 #1";
			reloadConfiguration(startConfig);
			cardLayout.show(cards, "GAME");
			reloadCounter();
			undoButton.setEnabled(false);
		}
		if (e.getSource() == startButton)
		{
			reloadConfiguration(standardConfig);
			cardLayout.show(cards, "GAME");
			reloadCounter();
			undoButton.setEnabled(false);
		}
		if (e.getSource() == undoButton)
			myBoard.getBoard().undo();
		if (e.getSource() == resetButton)
			reset();
		if (e.getSource() == bestMoveButton)
			myBoard.bestMove();
		if (e.getSource() == pauseButton)
			saveAndPause();
		if (e.getSource() == loadButton)
			load();
		if (e.getSource() == loShowFinale){
			cardLayout.show(cards, "MENU");
			reloadCounter();
		}
	}

	/**
	 * Restituisce la Board corrente.
	 *
	 * @return la Board corrente
	 */
	public Board getBoard()
	{
		return myBoard.board;
	}
}

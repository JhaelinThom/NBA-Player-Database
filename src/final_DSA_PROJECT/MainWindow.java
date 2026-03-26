package final_DSA_PROJECT;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import javax.swing.JOptionPane;
import java.awt.Color;

public class MainWindow extends JFrame {
	// Creating objects for the text area, helps to insert player info
	private JTextArea displayArea;
	// Creating an array to read player names 
	private ArrayList<Player> players;
	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	// ComboBox for selecting sorting algorithm
	private JComboBox<String> sortAlgorithmBox;
	private JTextField txtTimeTaken;
	private long startTime;

	/**
	 * Launch the application.
	 * @throws IOException 
	 * @throws LineUnavailableException 
	 */
	public static void main(String[] args) throws IOException, LineUnavailableException {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MainWindow frame = new MainWindow();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
		
			
		}
	//Music Method to play sound on click
	private static void playMusic() {
		try {
			
			File audioFile = new File("src/DSADRAFT/SoundEffects/mixkit-arcade-game-jump-coin-216.wav");			
			AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
			Clip clip = AudioSystem.getClip();
			clip.open(audioStream);
			clip.start();
		
	} catch (UnsupportedAudioFileException e) {
	    JOptionPane.showMessageDialog(null, "Error: Unsupported audio format");
	
	} catch (IOException e) {
	        JOptionPane.showMessageDialog(null, "Error: File not found or cannot be read");
	} catch (LineUnavailableException e) {
	        JOptionPane.showMessageDialog(null, "Error: Audio line unavailable");
    }
}

	//Error Sound Effect if Program Fails
	private static void playErrorMusic() {
		try {
			
			File audioFile = new File("src/DSADRAFT/SoundEffects/errorSoundEffect.wav");			
			AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
			Clip clip = AudioSystem.getClip();
			clip.open(audioStream);
			clip.start();
		
	} catch (UnsupportedAudioFileException e) {
	    JOptionPane.showMessageDialog(null, "Error: Unsupported audio format");
	
	} catch (IOException e) {
	        JOptionPane.showMessageDialog(null, "Error: File not found or cannot be read");
	} catch (LineUnavailableException e) {
	        JOptionPane.showMessageDialog(null, "Error: Audio line unavailable");
    }
}
	
	//Error Sound Effect if Program Fails
	private static void playClickNo() {
		try {
			
			File audioFile = new File("src/DSADRAFT/SoundEffects/mixkit-quick-air-woosh-2605.wav");			
			AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);
			Clip clip = AudioSystem.getClip();
			clip.open(audioStream);
			clip.start();
		
	} catch (UnsupportedAudioFileException e) {
	    JOptionPane.showMessageDialog(null, "Error: Unsupported audio format");
	
	} catch (IOException e) {
	        JOptionPane.showMessageDialog(null, "Error: File not found or cannot be read");
	} catch (LineUnavailableException e) {
	        JOptionPane.showMessageDialog(null, "Error: Audio line unavailable");
    }
}
	
	//Creating a timer to keep track of time for each selected sort to process information 
	public void startTimer() {
		startTime = System.nanoTime();
		
		}
	public void endTimer() {
		long endTime = System.nanoTime();
		double seconds = (endTime - startTime) / 1_000_000_000.0;
		txtTimeTaken.setText("Time : " + String.format("%.6f",  seconds) + " seconds" );
	}
	/**
	 * Create the frame.
	 */
	public MainWindow() {
		setTitle("NBA Player Database - Multiple Sorting Algorithms");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 470);
		contentPane = new JPanel();
		contentPane.setForeground(new Color(240, 240, 240));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		try {
			setIconImage(new ImageIcon("src/DSADRAFT/Images/nba_icon.png").getImage());
			
		}
		catch (Exception e) {
			System.out.println("Icon Image not found!");
		}
		
		// Load all players from NBADatabase
		NBADatabase database = new NBADatabase();
		players = database.getAllPlayers();
		
		JLabel lblTitle = new JLabel("NBA Player Database");
		lblTitle.setBackground(new Color(22, 31, 107));
		lblTitle.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitle.setFont(new Font("Times New Roman", Font.BOLD, 28));
		lblTitle.setBounds(132, 0, 365, 40);
		contentPane.add(lblTitle);
		
		// Sorting algorithm selector - moved to right side
		
		JLabel lblAlgorithm = new JLabel("Sort Algorithm:");
		lblAlgorithm.setFont(new Font("Times New Roman", Font.BOLD, 12));
		lblAlgorithm.setBounds(480, 15, 100, 20);
		contentPane.add(lblAlgorithm);
		
		String[] algorithms = {"Merge Sort", "Quick Sort", "Insertion Sort", "Bubble Sort"};
		sortAlgorithmBox = new JComboBox<>(algorithms);
		sortAlgorithmBox.setFont(new Font("Times New Roman", Font.PLAIN, 12));
		sortAlgorithmBox.setBounds(480, 35, 130, 25);
		contentPane.add(sortAlgorithmBox);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(20, 70, 600, 180);
		contentPane.add(scrollPane);
		
		displayArea = new JTextArea();
		displayArea.setBackground(new Color(227, 242, 253));
		displayArea.setEditable(false);
		displayArea.setFont(new Font("Monospaced", Font.BOLD, 12));
		displayArea.setText("Welcome to NBA Player Database!\n\n" +
		                   "Total Players Loaded: " + players.size() + "\n\n" +
		                   "Features:\n" +
		                   "  Select sorting algorithm from dropdown above\n" +
		                   "  View All - See all players alphabetically\n" +
		                   "  Search - Find a specific player\n" +
		                   "  Sort by PPG - Rank players by scoring\n" +
		                   "  Filter by PPG - Find top scorers\n\n" +
		                   "All sorting uses the selected algorithm!");
		scrollPane.setViewportView(displayArea);
		
		// Row 1 of buttons
		JButton viewPlayerBtn = new JButton("View All");
		viewPlayerBtn.setForeground(new Color(23, 64, 139));
		viewPlayerBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playMusic();
				String algorithm = (String) sortAlgorithmBox.getSelectedItem();
				startTimer();
				// Sort using selected algorithm
				if (algorithm.equals("Merge Sort")) {
					MergeSort.sortByName(players);
					
				} else if (algorithm.equals("Quick Sort")) {
					QuickSort.sortByName(players);
					

				} else if (algorithm.equals("Insertion Sort")) {
					InsertionSort.sortByName(players);
					

				} else {
					BubbleSort.sortByName(players);
					

				}
				endTimer();
				
				StringBuilder text = new StringBuilder();
				text.append("ALL PLAYERS (Alphabetically Sorted using ").append(algorithm).append("):\n");
				text.append("================================================================\n\n");
				
				for (Player p : players) {
					text.append(p.name).append(" (").append(p.team).append(") - ").append(p.ppg).append(" PPG\n");
				}
				text.append("\n================================================================\n");
				text.append("Total: ").append(players.size()).append(" players");
				displayArea.setText(text.toString());
				displayArea.setCaretPosition(0);
			}
		});
		viewPlayerBtn.setFont(new Font("Times New Roman", Font.BOLD, 14));
		viewPlayerBtn.setBounds(20, 265, 140, 30);
		contentPane.add(viewPlayerBtn);
		
		JButton btnSearch = new JButton("Search");
		btnSearch.setForeground(new Color(23, 64, 139));
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playMusic();
				String searchName = JOptionPane.showInputDialog("Enter player name to search:");
				if (searchName != null && !searchName.trim().isEmpty()) {
					String algorithm = (String) sortAlgorithmBox.getSelectedItem();
					startTimer();

					// Sort first using selected algorithm
					if (algorithm.equals("Merge Sort")) {
						

						MergeSort.sortByName(players);
					} else if (algorithm.equals("Quick Sort")) {
						

						QuickSort.sortByName(players);
					} else if (algorithm.equals("Insertion Sort")) {
						

						InsertionSort.sortByName(players);
						

					} else {
						BubbleSort.sortByName(players);
						

					}
					endTimer();
					
					// Binary search works on any sorted array
					Player found = MergeSort.searchByName(players, searchName.trim());
					
					if (found != null) {
						displayArea.setText("PLAYER FOUND! (Sorted with " + algorithm + ")\n" +
						"====================================================\n\n" + 
						"Name: " + found.name + "\n" + 
						"Team: " + found.team + "\n" + 
						"PPG: " + found.ppg + "\n\n" +
						"====================================================");
					} else {
						playErrorMusic();
						displayArea.setText("Player not found: " + searchName + 
						"\n\nSuggestions:\n  Check spelling\n  Use full name\n  View all players");
					}
				}
			}
		});
		btnSearch.setFont(new Font("Times New Roman", Font.BOLD, 14));
		btnSearch.setBounds(170, 265, 140, 30);
		contentPane.add(btnSearch);
		
		JButton addPlayerBtn = new JButton("Add Player");
		addPlayerBtn.setBackground(new Color(102, 187, 106));
		addPlayerBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playMusic();

				int addPlayer = JOptionPane.showConfirmDialog(null, 
					"Add a new player to the database?", 
					"Confirm Action", 
					JOptionPane.YES_NO_OPTION);

				if (addPlayer == JOptionPane.YES_OPTION) {	
					playMusic();
					String addName = JOptionPane.showInputDialog("Enter player name:");
					if (addName == null || addName.trim().isEmpty()) return;
					playMusic();

					//Checking if player already exists 
					boolean playerExists  = false; 
					for (Player p : players) {
						if (p.name.equalsIgnoreCase(addName.trim())) {
							playerExists = true;
							break;
						}
					}
					if (playerExists) {
						playErrorMusic() ;
						
						displayArea.setText("ERROR: Player already exists!\n" +
								"====================================================\n\n" + 
								"A player named \"" + addName.trim() + "\" is already in the database.\n\n" +
								"Suggestions:\n  Use a different name\n  Delete the existing player first\n  " +
								"Check the spelling");
								return;
							}

					
					
					String team = JOptionPane.showInputDialog("Enter team name:");
					if (team == null || team.trim().isEmpty()) return; 
					playMusic();
					String ppgStr = JOptionPane.showInputDialog("Enter PPG:");
					if (ppgStr == null || ppgStr.trim().isEmpty()) return;
					playMusic();

					try {
						double ppg = Double.parseDouble(ppgStr);
						
						Player newPlayer = new Player(addName.trim(), team.trim(), ppg);
						players.add(newPlayer);
						
						displayArea.setText("PLAYER ADDED SUCCESSFULLY!\n" +
						"====================================================\n\n" + 
						"Name: " + addName + "\n" + 
						"Team: " + team + "\n" + 
						"PPG: " + ppg + "\n\n" +
						"Total players in database: " + players.size());
					} catch (NumberFormatException ex) {
						playErrorMusic();

						displayArea.setText("ERROR: PPG must be a valid number!\n\nPlease try again.");
					}
				}
				else {
					playClickNo();
				}
			}
		});
		addPlayerBtn.setFont(new Font("Times New Roman", Font.BOLD, 14));
		addPlayerBtn.setBounds(320, 265, 140, 30);
		contentPane.add(addPlayerBtn);
		
		JButton deletePlayerBtn = new JButton("Delete Player");
		deletePlayerBtn.setBackground(new Color(255, 175, 55));
		deletePlayerBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playMusic();

				int deletePlayer = JOptionPane.showConfirmDialog(null, 
					"Delete a player from the database?", 
					"Confirm Action", 
					JOptionPane.YES_NO_OPTION);

				if (deletePlayer == JOptionPane.YES_OPTION) {	
					playMusic();

					String searchName = JOptionPane.showInputDialog("Enter name of player to delete:");
					if (searchName != null && !searchName.trim().isEmpty()) {
						Player found = null;
						
						for (Player p : players) {
							if (p.name.equalsIgnoreCase(searchName.trim())) {
								found = p;
								break;
							}
						}
						
						if (found != null) {
							playMusic();
							players.remove(found);
							displayArea.setText("PLAYER DELETED SUCCESSFULLY!\n" +
							"====================================================\n\n" + 
							"Name: " + found.name + "\n" + 
							"Team: " + found.team + "\n" + 
							"PPG: " + found.ppg + "\n\n" +
							"Remaining players: " + players.size());
						} else {
							playErrorMusic();
							displayArea.setText("Player not found: " + searchName + 
							"\n\nSuggestions:\n  Check spelling\n  Use full name");
						}
					}
				}
				else {
					playClickNo();
				}
			}
		});
		deletePlayerBtn.setFont(new Font("Times New Roman", Font.BOLD, 14));
		deletePlayerBtn.setBounds(470, 265, 140, 30);
		contentPane.add(deletePlayerBtn);
		
		// Row 2 of buttons - SORTING FEATURES
		JButton sortByPPGBtn = new JButton("Sort by PPG");
		sortByPPGBtn.setForeground(new Color(23, 64, 139));
		sortByPPGBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playMusic();
				String algorithm = (String) sortAlgorithmBox.getSelectedItem();
				startTimer();
				// Sort by PPG using selected algorithm
				if (algorithm.equals("Merge Sort")) {
					MergeSort.sortByPPG(players);
				} else if (algorithm.equals("Quick Sort")) {
					QuickSort.sortByPPG(players);
				} else if (algorithm.equals("Insertion Sort")) {
					InsertionSort.sortByPPG(players);
				} else {
					BubbleSort.sortByPPG(players);
				}
				endTimer();
				StringBuilder text = new StringBuilder();
				text.append("PLAYERS SORTED BY PPG using ").append(algorithm).append(":\n");
				text.append("================================================================\n\n");
				
				int rank = 1;
				for (Player p : players) {
					text.append("#").append(rank).append(" ");
					text.append(p.name).append(" (").append(p.team).append(") - ");
					text.append(p.ppg).append(" PPG\n");
					rank++;
				}
				text.append("\n================================================================");
				displayArea.setText(text.toString());
				displayArea.setCaretPosition(0);
			}
		});
		sortByPPGBtn.setFont(new Font("Times New Roman", Font.BOLD, 14));
		sortByPPGBtn.setBounds(20, 305, 190, 30);
		contentPane.add(sortByPPGBtn);
		
		JButton filterByPPGBtn = new JButton("Filter by PPG");
		filterByPPGBtn.setForeground(new Color(23, 64, 139));
		filterByPPGBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playMusic();
				String input = JOptionPane.showInputDialog("Enter minimum PPG (0-99):");
				if (input != null && !input.trim().isEmpty()) {
					try {
						double threshold = Double.parseDouble(input);
						String algorithm = (String) sortAlgorithmBox.getSelectedItem();
						
						ArrayList<Player> filtered;
						
						startTimer();
						// Filter using selected algorithm
						if (algorithm.equals("Merge Sort")) {
							filtered = MergeSort.filterByPPG(players, threshold);
							

						} else if (algorithm.equals("Quick Sort")) {
							filtered = QuickSort.filterByPPG(players, threshold);
							

						} else if (algorithm.equals("Insertion Sort")) {
							filtered = InsertionSort.filterByPPG(players, threshold);
							

						} else {
							filtered = BubbleSort.filterByPPG(players, threshold);
							

						}
						endTimer();
						
						if (filtered.isEmpty()) {
							playErrorMusic();
							displayArea.setText("No players found averaging " + threshold + "+ PPG.\n\n" +
							"Try a lower value.");
							
						} else {
							playMusic();
							StringBuilder text = new StringBuilder();
							text.append("PLAYERS WITH ").append(threshold).append("+ PPG (").append(algorithm).append("):\n");
							text.append("================================================================\n\n");
							
							int rank = 1;
							for (Player p : filtered) {
								text.append("#").append(rank).append(" ");
								text.append(p.name).append(" (").append(p.team).append(") - ");
								text.append(p.ppg).append(" PPG\n");
								rank++;
							}
							text.append("\n================================================================\n");
							text.append("Total: ").append(filtered.size()).append(" player(s) found");
							displayArea.setText(text.toString());
							displayArea.setCaretPosition(0);
						}
					} catch (NumberFormatException ex) {
						playErrorMusic();
						displayArea.setText("ERROR: Please enter a valid number!");
					}
				}
			}
		});
		filterByPPGBtn.setFont(new Font("Times New Roman", Font.BOLD, 14));
		filterByPPGBtn.setBounds(220, 305, 190, 30);
		contentPane.add(filterByPPGBtn);
		
		JButton exitBtn = new JButton("Exit");
		exitBtn.setForeground(new Color(0, 0, 0));
		exitBtn.setBackground(new Color(229, 115, 115));
		exitBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				playMusic();
				int confirm = JOptionPane.showConfirmDialog(null, 
					"Are you sure you want to exit?", 
					"Exit Confirmation", 
					JOptionPane.YES_NO_OPTION);
				if (confirm == JOptionPane.YES_OPTION) {
					System.exit(0);
				}
				else {
					playClickNo();
				}
			}
		});
		exitBtn.setFont(new Font("Times New Roman", Font.BOLD, 14));
		exitBtn.setBounds(420, 305, 190, 30);
		contentPane.add(exitBtn);
		
		// Algorithm comparison info label
		JLabel lblInfo = new JLabel("Algorithm Comparison: Merge/Quick O(n log n) | Insertion/Bubble O(n²)");
		lblInfo.setFont(new Font("Times New Roman", Font.ITALIC, 16));
		lblInfo.setBounds(20, 345, 600, 20);
		contentPane.add(lblInfo);
		
		JLabel lblInfo2 = new JLabel("Fast (large data): Merge/Quick | Fast (small/sorted): Insertion | Slowest: Bubble");
		lblInfo2.setFont(new Font("Times New Roman", Font.ITALIC, 16));
		lblInfo2.setBounds(20, 366, 600, 20);
		contentPane.add(lblInfo2);
		
		txtTimeTaken = new JTextField();
		txtTimeTaken.setFont(new Font("Times New Roman", Font.BOLD, 12));
		txtTimeTaken.setText("Time:\r\n");
		txtTimeTaken.setEditable(false);
		txtTimeTaken.setBounds(20, 38, 140, 18);
		contentPane.add(txtTimeTaken);
		txtTimeTaken.setColumns(10);
		
	}
}
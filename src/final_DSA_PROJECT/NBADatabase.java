package final_DSA_PROJECT;

import java.util.ArrayList;

/**
 * NBA Player Database - Contains 2024-25 season data
 * Works with Player class from MainWindow
 */
public class NBADatabase {
    
    private ArrayList<Player> players;
    
    public NBADatabase() {
        players = new ArrayList<>();
        initializePlayers();
    }
    
    /**
     * Initialize database with current NBA players
     * Data: Name, Team, PPG (Points Per Game)
     */
    private void initializePlayers() {
        // Los Angeles Lakers
        players.add(new Player("LeBron James", "Lakers", 25.4));
        players.add(new Player("Anthony Davis", "Lakers", 25.8));
        players.add(new Player("Austin Reaves", "Lakers", 15.7));
        players.add(new Player("Rui Hachimura", "Lakers", 12.5));
        players.add(new Player("D'Angelo Russell", "Lakers", 16.8));
        
        // Golden State Warriors
        players.add(new Player("Stephen Curry", "Warriors", 26.4));
        players.add(new Player("Andrew Wiggins", "Warriors", 13.2));
        players.add(new Player("Draymond Green", "Warriors", 8.6));
        players.add(new Player("Jonathan Kuminga", "Warriors", 16.1));
        players.add(new Player("Brandin Podziemski", "Warriors", 9.2));
        
        // Boston Celtics
        players.add(new Player("Jayson Tatum", "Celtics", 27.1));
        players.add(new Player("Jaylen Brown", "Celtics", 23.9));
        players.add(new Player("Kristaps Porzingis", "Celtics", 20.1));
        players.add(new Player("Derrick White", "Celtics", 15.2));
        players.add(new Player("Jrue Holiday", "Celtics", 12.5));
        
        // Milwaukee Bucks
        players.add(new Player("Giannis Antetokounmpo", "Bucks", 30.4));
        players.add(new Player("Damian Lillard", "Bucks", 24.3));
        players.add(new Player("Khris Middleton", "Bucks", 15.1));
        players.add(new Player("Brook Lopez", "Bucks", 11.9));
        players.add(new Player("Bobby Portis", "Bucks", 13.8));
        
        // Denver Nuggets
        players.add(new Player("Nikola Jokic", "Nuggets", 26.4));
        players.add(new Player("Jamal Murray", "Nuggets", 21.2));
        players.add(new Player("Michael Porter Jr.", "Nuggets", 16.7));
        players.add(new Player("Aaron Gordon", "Nuggets", 13.9));
        players.add(new Player("Kentavious Caldwell-Pope", "Nuggets", 10.1));
        
        // Phoenix Suns
        players.add(new Player("Kevin Durant", "Suns", 27.1));
        players.add(new Player("Devin Booker", "Suns", 27.1));
        players.add(new Player("Bradley Beal", "Suns", 18.2));
        players.add(new Player("Jusuf Nurkic", "Suns", 10.9));
        players.add(new Player("Grayson Allen", "Suns", 11.5));
        
        // Dallas Mavericks
        players.add(new Player("Luka Doncic", "Mavericks", 28.4));
        players.add(new Player("Kyrie Irving", "Mavericks", 25.6));
        players.add(new Player("Klay Thompson", "Mavericks", 14.0));
        players.add(new Player("Dereck Lively II", "Mavericks", 9.2));
        players.add(new Player("P.J. Washington", "Mavericks", 11.9));
        
        // Philadelphia 76ers
        players.add(new Player("Joel Embiid", "76ers", 34.7));
        players.add(new Player("Tyrese Maxey", "76ers", 25.9));
        players.add(new Player("Paul George", "76ers", 21.5));
        players.add(new Player("Kelly Oubre Jr.", "76ers", 15.4));
        players.add(new Player("Tobias Harris", "76ers", 17.2));
        
        // Cleveland Cavaliers
        players.add(new Player("Donovan Mitchell", "Cavaliers", 26.6));
        players.add(new Player("Darius Garland", "Cavaliers", 18.0));
        players.add(new Player("Evan Mobley", "Cavaliers", 15.7));
        players.add(new Player("Jarrett Allen", "Cavaliers", 16.5));
        players.add(new Player("Caris LeVert", "Cavaliers", 14.0));
        
        // New York Knicks
        players.add(new Player("Jalen Brunson", "Knicks", 28.7));
        players.add(new Player("Julius Randle", "Knicks", 24.0));
        players.add(new Player("OG Anunoby", "Knicks", 14.7));
        players.add(new Player("Josh Hart", "Knicks", 9.4));
        players.add(new Player("Donte DiVincenzo", "Knicks", 15.5));
        
        // Miami Heat
        players.add(new Player("Jimmy Butler", "Heat", 20.8));
        players.add(new Player("Bam Adebayo", "Heat", 19.3));
        players.add(new Player("Tyler Herro", "Heat", 20.8));
        players.add(new Player("Terry Rozier", "Heat", 16.0));
        players.add(new Player("Duncan Robinson", "Heat", 12.9));
        
        // Oklahoma City Thunder
        players.add(new Player("Shai Gilgeous-Alexander", "Thunder", 30.1));
        players.add(new Player("Chet Holmgren", "Thunder", 16.5));
        players.add(new Player("Jalen Williams", "Thunder", 19.1));
        players.add(new Player("Josh Giddey", "Thunder", 12.3));
        players.add(new Player("Luguentz Dort", "Thunder", 10.9));
        
        // Minnesota Timberwolves
        players.add(new Player("Anthony Edwards", "Timberwolves", 25.9));
        players.add(new Player("Karl-Anthony Towns", "Timberwolves", 21.8));
        players.add(new Player("Rudy Gobert", "Timberwolves", 14.0));
        players.add(new Player("Mike Conley", "Timberwolves", 10.9));
        players.add(new Player("Naz Reid", "Timberwolves", 13.5));
        
        // Memphis Grizzlies
        players.add(new Player("Ja Morant", "Grizzlies", 25.1));
        players.add(new Player("Desmond Bane", "Grizzlies", 23.7));
        players.add(new Player("Jaren Jackson Jr.", "Grizzlies", 22.5));
        players.add(new Player("Marcus Smart", "Grizzlies", 14.5));
        players.add(new Player("Luke Kennard", "Grizzlies", 11.0));
        
        // Sacramento Kings
        players.add(new Player("De'Aaron Fox", "Kings", 26.6));
        players.add(new Player("Domantas Sabonis", "Kings", 19.4));
        players.add(new Player("DeMar DeRozan", "Kings", 21.2));
        players.add(new Player("Keegan Murray", "Kings", 15.2));
        players.add(new Player("Malik Monk", "Kings", 15.4));
        
        // Los Angeles Clippers
        players.add(new Player("Kawhi Leonard", "Clippers", 23.7));
        players.add(new Player("James Harden", "Clippers", 16.6));
        players.add(new Player("Paul George", "Clippers", 22.6));
        players.add(new Player("Ivica Zubac", "Clippers", 11.7));
        players.add(new Player("Norman Powell", "Clippers", 13.9));
        
        // Atlanta Hawks
        players.add(new Player("Trae Young", "Hawks", 25.7));
        players.add(new Player("Dejounte Murray", "Hawks", 21.2));
        players.add(new Player("Clint Capela", "Hawks", 11.5));
        players.add(new Player("De'Andre Hunter", "Hawks", 15.6));
        players.add(new Player("Bogdan Bogdanovic", "Hawks", 16.9));
        
        // Brooklyn Nets
        players.add(new Player("Mikal Bridges", "Nets", 21.2));
        players.add(new Player("Cam Thomas", "Nets", 22.5));
        players.add(new Player("Nic Claxton", "Nets", 11.8));
        players.add(new Player("Spencer Dinwiddie", "Nets", 12.6));
        players.add(new Player("Dorian Finney-Smith", "Nets", 8.5));
        
        // Charlotte Hornets
        players.add(new Player("LaMelo Ball", "Hornets", 23.9));
        players.add(new Player("Brandon Miller", "Hornets", 17.3));
        players.add(new Player("Miles Bridges", "Hornets", 21.0));
        players.add(new Player("Mark Williams", "Hornets", 12.7));
        players.add(new Player("Terry Rozier", "Hornets", 19.3));
        
        // Chicago Bulls
        players.add(new Player("DeMar DeRozan", "Bulls", 24.0));
        players.add(new Player("Zach LaVine", "Bulls", 19.5));
        players.add(new Player("Nikola Vucevic", "Bulls", 18.0));
        players.add(new Player("Coby White", "Bulls", 19.1));
        players.add(new Player("Patrick Williams", "Bulls", 10.2));
        
        // Detroit Pistons
        players.add(new Player("Cade Cunningham", "Pistons", 22.7));
        players.add(new Player("Jaden Ivey", "Pistons", 15.4));
        players.add(new Player("Jalen Duren", "Pistons", 13.8));
        players.add(new Player("Bojan Bogdanovic", "Pistons", 20.2));
        players.add(new Player("Isaiah Stewart", "Pistons", 11.0));
        
        // Indiana Pacers
        players.add(new Player("Tyrese Haliburton", "Pacers", 20.1));
        players.add(new Player("Pascal Siakam", "Pacers", 21.3));
        players.add(new Player("Myles Turner", "Pacers", 17.1));
        players.add(new Player("Bennedict Mathurin", "Pacers", 14.5));
        players.add(new Player("Bruce Brown", "Pacers", 12.0));
        
        // Orlando Magic
        players.add(new Player("Paolo Banchero", "Magic", 20.0));
        players.add(new Player("Franz Wagner", "Magic", 19.7));
        players.add(new Player("Wendell Carter Jr.", "Magic", 11.0));
        players.add(new Player("Markelle Fultz", "Magic", 14.0));
        players.add(new Player("Cole Anthony", "Magic", 11.3));
        
        // Washington Wizards
        players.add(new Player("Jordan Poole", "Wizards", 17.4));
        players.add(new Player("Kyle Kuzma", "Wizards", 22.2));
        players.add(new Player("Tyus Jones", "Wizards", 12.0));
        players.add(new Player("Daniel Gafford", "Wizards", 11.0));
        players.add(new Player("Deni Avdija", "Wizards", 14.7));
        
        // Houston Rockets
        players.add(new Player("Alperen Sengun", "Rockets", 21.1));
        players.add(new Player("Jalen Green", "Rockets", 19.6));
        players.add(new Player("Fred VanVleet", "Rockets", 17.4));
        players.add(new Player("Jabari Smith Jr.", "Rockets", 13.7));
        players.add(new Player("Amen Thompson", "Rockets", 9.5));
        
        // New Orleans Pelicans
        players.add(new Player("Zion Williamson", "Pelicans", 22.9));
        players.add(new Player("Brandon Ingram", "Pelicans", 20.8));
        players.add(new Player("CJ McCollum", "Pelicans", 21.7));
        players.add(new Player("Jonas Valanciunas", "Pelicans", 12.2));
        players.add(new Player("Herb Jones", "Pelicans", 11.0));
        
        // Portland Trail Blazers
        players.add(new Player("Damian Lillard", "Trail Blazers", 32.2));
        players.add(new Player("Anfernee Simons", "Trail Blazers", 21.1));
        players.add(new Player("Jerami Grant", "Trail Blazers", 20.5));
        players.add(new Player("Shaedon Sharpe", "Trail Blazers", 15.9));
        players.add(new Player("Deandre Ayton", "Trail Blazers", 14.0));
        
        // San Antonio Spurs
        players.add(new Player("Victor Wembanyama", "Spurs", 21.4));
        players.add(new Player("Devin Vassell", "Spurs", 19.5));
        players.add(new Player("Keldon Johnson", "Spurs", 15.7));
        players.add(new Player("Tre Jones", "Spurs", 10.0));
        players.add(new Player("Jeremy Sochan", "Spurs", 11.6));
        
        // Utah Jazz
        players.add(new Player("Lauri Markkanen", "Jazz", 23.2));
        players.add(new Player("Jordan Clarkson", "Jazz", 17.1));
        players.add(new Player("Collin Sexton", "Jazz", 18.7));
        players.add(new Player("Walker Kessler", "Jazz", 9.2));
        players.add(new Player("John Collins", "Jazz", 13.1));
    }
    
    /**
     * Get all players
     */
    public ArrayList<Player> getAllPlayers() {
        return new ArrayList<>(players);
    }
    
    /**
     * Get total number of players
     */
    public int getPlayerCount() {
        return players.size();
    }
}
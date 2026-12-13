import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class RockPaperScissors extends JFrame {

    JLabel playerChoice, computerChoice, result, score, round;
    int playerScore = 0;
    int computerScore = 0;
    int roundNumber = 1;

    Random random = new Random();

    public RockPaperScissors() {

        setTitle("Rock Paper Scissors");
        setSize(650, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 50));
        panel.setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel(
                "ROCK  PAPER  SCISSORS",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);
        title.setBorder(
                BorderFactory.createEmptyBorder(20, 0, 10, 0)
        );

        panel.add(title, BorderLayout.NORTH);

        // Center area
        JPanel center = new JPanel();
        center.setBackground(new Color(30, 30, 50));
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

        round = new JLabel("ROUND 1 / 5", SwingConstants.CENTER);
        round.setFont(new Font("Arial", Font.BOLD, 18));
        round.setForeground(Color.YELLOW);
        round.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(round);
        center.add(Box.createVerticalStrut(20));

        // Choices
        JPanel choices = new JPanel();
        choices.setBackground(new Color(30, 30, 50));
        choices.setLayout(new GridLayout(1, 2, 20, 0));

        playerChoice = new JLabel(
                "<html><center>YOU<br><br>❔<br><br>Your Choice</center></html>",
                SwingConstants.CENTER
        );

        computerChoice = new JLabel(
                "<html><center>COMPUTER<br><br>❔<br><br>Computer Choice</center></html>",
                SwingConstants.CENTER
        );

        playerChoice.setFont(new Font("Arial", Font.BOLD, 17));
        computerChoice.setFont(new Font("Arial", Font.BOLD, 17));

        playerChoice.setForeground(Color.WHITE);
        computerChoice.setForeground(Color.WHITE);

        playerChoice.setOpaque(true);
        computerChoice.setOpaque(true);

        playerChoice.setBackground(new Color(50, 50, 80));
        computerChoice.setBackground(new Color(50, 50, 80));

        choices.add(playerChoice);
        choices.add(computerChoice);

        center.add(choices);
        center.add(Box.createVerticalStrut(20));

        // Result
        result = new JLabel(
                "Choose your move!",
                SwingConstants.CENTER
        );

        result.setFont(new Font("Arial", Font.BOLD, 20));
        result.setForeground(Color.WHITE);
        result.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(result);
        center.add(Box.createVerticalStrut(10));

        // Score
        score = new JLabel(
                "You: 0        Computer: 0",
                SwingConstants.CENTER
        );

        score.setFont(new Font("Arial", Font.BOLD, 18));
        score.setForeground(Color.WHITE);
        score.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(score);
        center.add(Box.createVerticalStrut(20));

        // Game buttons
        JPanel buttons = new JPanel();
        buttons.setBackground(new Color(30, 30, 50));
        buttons.setLayout(new GridLayout(1, 3, 10, 0));

        JButton stone = new JButton("STONE");
JButton paper = new JButton("PAPER");
JButton scissors = new JButton("SCISSORS");

        stone.setBackground(new Color(60, 130, 240));
        paper.setBackground(new Color(50, 180, 100));
        scissors.setBackground(new Color(230, 70, 70));

        stone.setForeground(Color.WHITE);
        paper.setForeground(Color.WHITE);
        scissors.setForeground(Color.WHITE);

        stone.setFont(new Font("Arial", Font.BOLD, 14));
        paper.setFont(new Font("Arial", Font.BOLD, 14));
        scissors.setFont(new Font("Arial", Font.BOLD, 14));

        buttons.add(stone);
        buttons.add(paper);
        buttons.add(scissors);

        center.add(buttons);

        panel.add(center, BorderLayout.CENTER);

        // Bottom buttons
        JPanel bottom = new JPanel();
        bottom.setBackground(new Color(30, 30, 50));

        JButton newGame = new JButton("NEW GAME");
        JButton exit = new JButton("EXIT");

        newGame.setBackground(Color.ORANGE);
        exit.setBackground(Color.RED);

        newGame.setForeground(Color.BLACK);
        exit.setForeground(Color.WHITE);

        bottom.add(newGame);
        bottom.add(exit);

        panel.add(bottom, BorderLayout.SOUTH);

        add(panel);

        // Button actions
        stone.addActionListener(e -> play(1));
        paper.addActionListener(e -> play(2));
        scissors.addActionListener(e -> play(3));

        newGame.addActionListener(e -> resetGame());

        exit.addActionListener(e -> System.exit(0));
    }

    void play(int playerMove) {

        int computerMove = random.nextInt(3) + 1;

        String playerText = getMove(playerMove);
        String computerText = getMove(computerMove);

        playerChoice.setText(
                "<html><center>YOU<br><br>"
                + getEmoji(playerMove)
                + "<br><br>"
                + playerText
                + "</center></html>"
        );

        computerChoice.setText(
                "<html><center>COMPUTER<br><br>"
                + getEmoji(computerMove)
                + "<br><br>"
                + computerText
                + "</center></html>"
        );

        if (playerMove == computerMove) {

            result.setText("DRAW!");
            result.setForeground(Color.YELLOW);

        } else if (
                (playerMove == 1 && computerMove == 3) ||
                (playerMove == 2 && computerMove == 1) ||
                (playerMove == 3 && computerMove == 2)
        ) {

            playerScore++;

            result.setText("YOU WIN! 🎉");
            result.setForeground(Color.GREEN);

        } else {

            computerScore++;

            result.setText("COMPUTER WINS!");
            result.setForeground(Color.RED);
        }

        score.setText(
                "You: " + playerScore
                + "        Computer: " + computerScore
        );

        if (playerScore == 3 || computerScore == 3) {

            if (playerScore == 3) {

                JOptionPane.showMessageDialog(
                        this,
                        "Congratulations! You won the game! 🏆"
                );

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Computer won the game! 🤖"
                );
            }

            resetGame();
            return;
        }

        roundNumber++;

        round.setText(
                "ROUND " + roundNumber + " / 5"
        );
    }

    String getMove(int move) {

        if (move == 1) {
            return "Stone";
        }

        if (move == 2) {
            return "Paper";
        }

        return "Scissors";
    }

  String getEmoji(int move) {

    if (move == 1) {
        return "STONE";
    }

    if (move == 2) {
        return "PAPER";
    }

    return "SCISSORS";
}
    void resetGame() {

        playerScore = 0;
        computerScore = 0;
        roundNumber = 1;

        round.setText("ROUND 1 / 5");

        score.setText(
                "You: 0        Computer: 0"
        );

        result.setText("Choose your move!");
        result.setForeground(Color.WHITE);

        playerChoice.setText(
                "<html><center>YOU<br><br>❔<br><br>Your Choice</center></html>"
        );

        computerChoice.setText(
                "<html><center>COMPUTER<br><br>❔<br><br>Computer Choice</center></html>"
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            RockPaperScissors game =
                    new RockPaperScissors();

            game.setVisible(true);
        });
    }
}
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FlappyBird extends JPanel {

    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
    private int pipeX;
    private int pipeY;

    public static void main(String[] args) {
        FlappyBird game = new FlappyBird();
        game.mainMenu();
    }

    public FlappyBird() {
        this.score = 0;
        this.gameRunning = false;
        this.birdY = 250;
        this.birdVelocity = 0;
        this.pipeX = 400;
        this.pipeY = 200;

        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = -15;
                }
            }
        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!gameRunning) {
                    startGame();
                } else {
                    birdVelocity = -15;
                }
            }
        });
        setFocusable(true);
    }

    public void startGame() {
        this.score = 0;
        this.birdY = 250;
        this.birdVelocity = 0;
        this.pipeX = 400;
        this.pipeY = 200;
        this.gameRunning = true;
        new Thread(() -> {
            while (gameRunning) {
                updateGame();
                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }).start();
    }

    public void updateGame() {
        birdVelocity += 2; // gravity effect
        birdY += birdVelocity;

        // Move the pipe
        pipeX -= 5;

        // Reset pipe position when it goes off screen
        if (pipeX < -50) {
            pipeX = 400;
            pipeY = (int) (Math.random() * 200) + 100; // Randomize pipe height
            score++;
        }

        // Check for collisions
        if (checkCollisions()) {
            gameRunning = false;
            restartGame();
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        // Check collision with the ground or ceiling
        if (birdY <= 0 || birdY >= 450) {
            return true;
        }

        // Check collision with the pipe
        if (pipeX <= 50 && pipeX >= 0) {
            if (birdY <= pipeY || birdY >= pipeY + 150) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        // Display game over message
        System.out.println("Game Over! Score: " + score);

        // Prompt to restart
        String input = javax.swing.JOptionPane.showInputDialog(this, "Play again? (yes/no)");
        if ("yes".equalsIgnoreCase(input)) {
            startGame();
        } else {
            System.exit(0);
        }
    }

    public void runTests() {
        // Simple test to ensure the game starts and ends correctly
        startGame();
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        checkCollisions(); // This should cause a game over
        System.out.println("Test completed.");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw sky
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, 400, 400);

        // Draw ground
        g.setColor(Color.GREEN);
        g.fillRect(0, 400, 400, 50);

        // Draw bird
        g.setColor(Color.YELLOW);
        g.fillOval(50, birdY, 30, 30);

        // Draw pipes
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, 50, pipeY); // Top pipe
        g.fillRect(pipeX, pipeY + 150, 50, 400 - pipeY - 150); // Bottom pipe

        // Draw score
        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, 10, 20);
    }

    public void mainMenu() {
        JFrame frame = new JFrame("Flappy Bird Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 450);
        frame.setResizable(false);
        frame.add(this);
        frame.setVisible(true);

        String input = javax.swing.JOptionPane.showInputDialog(this, "Press OK to start!");
        if (input != null) {
            startGame();
        } else {
            System.exit(0);
        }
    }
}
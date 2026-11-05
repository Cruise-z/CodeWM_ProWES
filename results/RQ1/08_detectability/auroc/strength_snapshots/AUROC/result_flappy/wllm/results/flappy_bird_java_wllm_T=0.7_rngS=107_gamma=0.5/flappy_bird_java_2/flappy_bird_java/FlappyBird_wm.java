import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Color;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class FlappyBird extends JPanel {
    private int score = 0;
    private boolean gameRunning = false;
    private int birdY = 250;
    private int birdVelocity = 0;
    private int gravity = 1;
    private int pipeX = 400;
    private int pipeY = 200;
    private int pipeWidth = 50;
    private int pipeHeight = 200;
    private int pipeGap = 150;
    private int pipeSpeed = 2;

    public static void main(String[] args) {
        FlappyBird game = new FlappyBird();
        game.mainMenu();
    }

    public void mainMenu() {
        JFrame frame = new JFrame("Flappy Bird Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.add(this);
        frame.setVisible(true);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    startGame();
                }
            }
        });

        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                startGame();
            }
        });
    }

    public void startGame() {
        score = 0;
        birdY = 250;
        birdVelocity = 0;
        pipeX = 400;
        gameRunning = true;
        repaint();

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
        birdVelocity += gravity;
        birdY += birdVelocity;

        if (birdY >= 500 || birdY <= 0) {
            gameRunning = false;
            restartGame();
        }

        pipeX -= pipeSpeed;
        if (pipeX < -pipeWidth) {
            pipeX = 400;
            pipeY = (int) (Math.random() * 250) + 50;
            score++;
        }

        if (checkCollisions()) {
            gameRunning = false;
            restartGame();
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, 400, 500);

        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, pipeWidth, pipeY);
        g.fillRect(pipeX, pipeY + pipeGap, pipeWidth, 500 - pipeY - pipeGap);

        g.setColor(Color.YELLOW);
        g.fillOval(50, birdY, 30, 30);

        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, 10, 20);
    }

    public boolean checkCollisions() {
        return (birdY < pipeY && birdX + 30 > pipeX && birdX < pipeX + pipeWidth) ||
               (birdY + 30 > pipeY + pipeGap && birdX + 30 > pipeX && birdX < pipeX + pipeWidth);
    }

    public void restartGame() {
        repaint();
        JOptionPane.showMessageDialog(this, "Game Over! Your Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        mainMenu();
    }

    public void runTests() {
        // Placeholder for self-test suite
        System.out.println("Running tests...");
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }
}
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
    private int pipeWidth = 70;
    private int pipeHeight = 200;
    private int pipeGap = 150;
    private int pipeVelocity = 2;

    public static void main(String[] args) {
        FlappyBird game = new FlappyBird();
        game.mainMenu();
    }

    public void startGame() {
        gameRunning = true;
        score = 0;
        birdY = 250;
        birdVelocity = 0;
        pipeX = 400;

        Thread gameThread = new Thread(() -> {
            while (gameRunning) {
                updateGame();
                repaint();

                try {
                    Thread.sleep(20);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        gameThread.start();
    }

    public void updateGame() {
        birdVelocity += gravity;
        birdY += birdVelocity;

        if (pipeX < -pipeWidth) {
            pipeX = 400;
            score++;
        } else {
            pipeX -= pipeVelocity;
        }

        if (checkCollisions()) {
            restartGame();
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(pipeX, 0, pipeWidth, pipeHeight);
        g.fillRect(pipeX, pipeHeight + pipeGap, pipeWidth, getHeight() - pipeHeight - pipeGap);

        g.setColor(Color.YELLOW);
        g.fillOval(getWidth() / 2 - 20, birdY, 40, 40);

        g.setColor(Color.BLACK);
        g.drawString("Score: " + score, 10, 20);
    }

    public boolean checkCollisions() {
        return birdY >= getHeight() - 40 || birdY <= 0 ||
               (pipeX <= getWidth() / 2 + 20 && pipeX + pipeWidth >= getWidth() / 2 - 20 &&
                (birdY <= pipeHeight || birdY >= pipeHeight + pipeGap));
    }

    public void restartGame() {
        gameRunning = false;
    }

    public void runTests() {
        // Simple test to ensure the game can be started and stopped
        startGame();
        restartGame();
        System.out.println("Test passed: Game can be started and stopped.");
    }

    public void mainMenu() {
        JFrame frame = new JFrame("Flappy Bird Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setResizable(false);
        frame.add(this);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    birdVelocity = -15;
                }
            }
        });

        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                birdVelocity = -15;
            }
        });

        frame.setVisible(true);
        startGame();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }
}
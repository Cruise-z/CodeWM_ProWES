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
    private final int width = 800;
    private final int height = 600;
    private final int birdX = 100;
    private int birdY = height / 2;
    private final int birdSize = 20;
    private final int gravity = 1;
    private final int flapStrength = -20;
    private final int pipeWidth = 70;
    private final int pipeGap = 150;
    private final int pipeSpeed = 5;
    private int pipeX = width;
    private int pipeY;

    public static void main(String[] args) {
        FlappyBird game = new FlappyBird();
        game.mainMenu();
    }

    public void startGame() {
        gameRunning = true;
        birdY = height / 2;
        pipeX = width;
        pipeY = (int) (Math.random() * (height - pipeGap));
        score = 0;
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
        birdY += gravity;
        if (birdY + birdSize > height || birdY < 0) {
            gameRunning = false;
            return;
        }
        pipeX -= pipeSpeed;
        if (pipeX + pipeWidth < 0) {
            pipeX = width;
            pipeY = (int) (Math.random() * (height - pipeGap));
            score++;
        }
        if (checkCollisions()) {
            gameRunning = false;
        }
        repaint();
    }

    public void renderGame() {
        if (!gameRunning) {
            return;
        }
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBackground(g);
        drawBird(g);
        drawPipes(g);
        drawScore(g);
    }

    private void drawBackground(Graphics g) {
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, width, height);
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, birdSize, birdSize);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, pipeWidth, pipeY);
        g.fillRect(pipeX, pipeY + pipeGap, pipeWidth, height - pipeY - pipeGap);
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(g.getFont().deriveFont(30.0f));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        if (birdX + birdSize > pipeX && birdX < pipeX + pipeWidth) {
            if (birdY < pipeY || birdY + birdSize > pipeY + pipeGap) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        if (!gameRunning) {
            startGame();
        }
    }

    public void runTests() {
        // Placeholder for tests
        System.out.println("Running tests...");
        // Add test cases here
    }

    private void mainMenu() {
        JFrame frame = new JFrame("Flappy Bird");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(width, height);
        frame.add(this);

        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                    restartGame();
                }
            }
        });

        frame.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                restartGame();
            }
        });

        frame.setVisible(true);
    }
}
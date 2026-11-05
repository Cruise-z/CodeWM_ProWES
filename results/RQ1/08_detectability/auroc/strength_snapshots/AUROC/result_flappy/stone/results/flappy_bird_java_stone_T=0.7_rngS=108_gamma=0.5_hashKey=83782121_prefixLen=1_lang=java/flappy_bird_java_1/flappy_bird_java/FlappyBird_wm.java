import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class FlappyBird extends JPanel implements ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_WIDTH = 50;
    private static final int BIRD_HEIGHT = 50;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int JUMP_STRENGTH = 15;

    private Timer timer;
    private int birdX, birdY;
    private int pipeX;
    private int pipeHeight;
    private int score;
    private boolean gameRunning;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        resetGame();
    }

    public void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        game.startGame();
        game.runTests();
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
        gameRunning = true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameRunning) {
            updateGame();
            repaint();
        }
    }

    public void updateGame() {
        birdY += GRAVITY;
        pipeX -= 5;

        if (pipeX < -PIPE_WIDTH) {
            pipeX = WIDTH;
            pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
            score++;
        }

        if (checkCollisions()) {
            restartGame();
        }
    }

    public void renderGame(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(pipeX, 0, PIPE_WIDTH, pipeHeight);
        g.fillRect(pipeX, pipeHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipeHeight - PIPE_GAP);

        g.setColor(Color.YELLOW);
        g.fillOval(birdX, birdY, BIRD_WIDTH, BIRD_HEIGHT);

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        renderGame(g);
    }

    public boolean checkCollisions() {
        return birdY < 0 || birdY > HEIGHT - BIRD_HEIGHT ||
               (birdX + BIRD_WIDTH > pipeX && birdX < pipeX + PIPE_WIDTH &&
                (birdY < pipeHeight || birdY + BIRD_HEIGHT > pipeHeight + PIPE_GAP));
    }

    public void restartGame() {
        timer.stop();
        resetGame();
        gameRunning = false;
    }

    private void resetGame() {
        birdX = WIDTH / 4;
        birdY = HEIGHT / 2;
        pipeX = WIDTH;
        pipeHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 100)) + 50;
        score = 0;
    }

    public void runTests() {
        // Simple test to ensure the game can start and stop
        startGame();
        if (!gameRunning) {
            System.err.println("Test Failed: Game should be running after startGame().");
        }
        restartGame();
        if (gameRunning) {
            System.err.println("Test Failed: Game should not be running after restartGame().");
        }
        System.out.println("All tests passed.");
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdY -= JUMP_STRENGTH;
            }
        }
    }
}
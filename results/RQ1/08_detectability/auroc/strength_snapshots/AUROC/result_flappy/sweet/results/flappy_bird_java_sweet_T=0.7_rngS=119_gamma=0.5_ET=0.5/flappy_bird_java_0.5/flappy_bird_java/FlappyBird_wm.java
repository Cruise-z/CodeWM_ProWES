import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird extends JPanel implements ActionListener {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 30;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = 15;
    private static final int PIPE_SPEED = 5;

    private Timer timer;
    private int score;
    private boolean gameRunning;
    private int birdY;
    private List<Pipe> pipes;

    public FlappyBird() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.CYAN);
        setFocusable(true);
        addKeyListener(new MyKeyAdapter());
        resetGame();
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        FlappyBird game = new FlappyBird();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        game.startGame();
    }

    public void startGame() {
        timer = new Timer(20, this);
        timer.start();
        gameRunning = true;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        renderGame();
        if (checkCollisions()) {
            restartGame();
        }
    }

    public void updateGame() {
        if (gameRunning) {
            birdY += GRAVITY;
            for (Pipe pipe : pipes) {
                pipe.update();
            }
            if (pipes.get(0).getX() < -PIPE_WIDTH) {
                pipes.remove(0);
                pipes.add(new Pipe(WIDTH));
                score++;
            }
        }
    }

    public void renderGame() {
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawBird(g);
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
        if (!gameRunning) {
            g.drawString("Game Over! Press Space to Restart", WIDTH / 4, HEIGHT / 2);
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (pipe.collidesWithBird(birdY)) {
                return true;
            }
        }
        return birdY >= HEIGHT - BIRD_SIZE || birdY <= 0;
    }

    public void restartGame() {
        timer.stop();
        gameRunning = false;
        resetGame();
    }

    private void resetGame() {
        score = 0;
        birdY = HEIGHT / 2;
        pipes = new ArrayList<>();
        pipes.add(new Pipe(WIDTH));
        pipes.add(new Pipe(WIDTH + WIDTH / 2));
    }

    public void runTests() {
        // Implement test cases here
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE) {
                if (!gameRunning) {
                    startGame();
                } else {
                    birdY -= FLAP_STRENGTH;
                }
            }
        }
    }

    private class Pipe {
        private int x;
        private int topHeight;
        private int bottomHeight;

        public Pipe(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
            this.bottomHeight = topHeight + PIPE_GAP;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public void draw(Graphics g) {
            g.setColor(Color.GREEN);
            g.fillRect(x, 0, PIPE_WIDTH, topHeight);
            g.fillRect(x, bottomHeight, PIPE_WIDTH, HEIGHT - bottomHeight);
        }

        public boolean collidesWithBird(int birdY) {
            return x < WIDTH / 4 + BIRD_SIZE && x + PIPE_WIDTH > WIDTH / 4 &&
                    (birdY < topHeight || birdY + BIRD_SIZE > bottomHeight);
        }

        public int getX() {
            return x;
        }
    }
}
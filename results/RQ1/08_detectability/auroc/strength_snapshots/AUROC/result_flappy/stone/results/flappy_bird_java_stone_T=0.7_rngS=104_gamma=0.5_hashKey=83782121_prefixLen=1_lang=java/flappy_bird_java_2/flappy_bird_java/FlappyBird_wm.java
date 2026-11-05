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
    private static final int FLAP_STRENGTH = -20;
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
        birdY = HEIGHT / 2;
        score = 0;
        gameRunning = false;
        pipes = new ArrayList<>();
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
        if (!gameRunning) {
            birdY = HEIGHT / 2;
            score = 0;
            pipes.clear();
            gameRunning = true;
            timer = new Timer(20, this);
            timer.start();
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        updateGame();
        repaint();
    }

    public void updateGame() {
        if (gameRunning) {
            birdY += GRAVITY;
            for (Pipe pipe : pipes) {
                pipe.update();
                if (pipe.getX() + PIPE_WIDTH < 0) {
                    pipes.remove(pipe);
                    score++;
                }
            }
            if (pipes.isEmpty() || pipes.get(pipes.size() - 1).getX() + PIPE_WIDTH < WIDTH) {
                pipes.add(new Pipe(WIDTH));
            }
            if (checkCollisions()) {
                gameRunning = false;
                timer.stop();
                restartGame();
            }
        }
    }

    public void renderGame() {
        if (gameRunning) {
            Graphics g = getGraphics();
            drawBird(g);
            drawPipes(g);
            drawScore(g);
            g.dispose();
        }
    }

    private void drawBird(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(WIDTH / 4, birdY, BIRD_SIZE, BIRD_SIZE);
    }

    private void drawPipes(Graphics g) {
        g.setColor(Color.GREEN);
        for (Pipe pipe : pipes) {
            g.fillRect(pipe.getX(), 0, PIPE_WIDTH, pipe.getY());
            g.fillRect(pipe.getX(), pipe.getY() + PIPE_GAP, PIPE_WIDTH, HEIGHT - pipe.getY() - PIPE_GAP);
        }
    }

    private void drawScore(Graphics g) {
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Score: " + score, 10, 30);
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (WIDTH / 4 < pipe.getX() + PIPE_WIDTH && WIDTH / 4 + BIRD_SIZE > pipe.getX()) {
                if (birdY < pipe.getY() || birdY + BIRD_SIZE > pipe.getY() + PIPE_GAP) {
                    return true;
                }
            }
        }
        return birdY < 0 || birdY + BIRD_SIZE > HEIGHT;
    }

    public void restartGame() {
        JOptionPane.showMessageDialog(this, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Placeholder for self-test suite
    }

    private class MyKeyAdapter extends KeyAdapter {
        @Override
        public void keyPressed(KeyEvent e) {
            if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                birdY += FLAP_STRENGTH;
            }
        }
    }

    private class Pipe {
        private int x;
        private int y;

        public Pipe(int x) {
            this.x = x;
            this.y = (int) (Math.random() * (HEIGHT - PIPE_GAP - 50)) + 25;
        }

        public void update() {
            x -= PIPE_SPEED;
        }

        public int getX() {
            return x;
        }

        public int getY() {
            return y;
        }
    }
}
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.List;

public class FlappyBird {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BIRD_SIZE = 40;
    private static final int PIPE_WIDTH = 70;
    private static final int PIPE_GAP = 150;
    private static final int GRAVITY = 1;
    private static final int FLAP_STRENGTH = 20;

    private int score;
    private boolean gameRunning;
    private int birdY;
    private int birdVelocity;
    private List<Pipe> pipes;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(FlappyBird::new);
    }

    public FlappyBird() {
        JFrame frame = new JFrame("Flappy Bird Game");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setResizable(false);
        frame.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_SPACE && gameRunning) {
                    birdVelocity = -FLAP_STRENGTH;
                }
            }
        });
        frame.getContentPane().add(new GamePanel());
        frame.setVisible(true);

        startGame();
    }

    public void startGame() {
        score = 0;
        gameRunning = true;
        birdY = HEIGHT / 2;
        birdVelocity = 0;
        pipes = new ArrayList<>();
        pipes.add(new Pipe(WIDTH));

        Timer timer = new Timer(20, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateGame();
                renderGame();
                if (checkCollisions()) {
                    ((Timer) e.getSource()).stop();
                    gameRunning = false;
                    restartGame();
                }
            }
        });
        timer.start();
    }

    public void updateGame() {
        birdVelocity += GRAVITY;
        birdY += birdVelocity;

        for (Pipe pipe : pipes) {
            pipe.x -= 5;
        }

        if (!pipes.isEmpty() && pipes.get(0).x + PIPE_WIDTH < 0) {
            pipes.remove(0);
        }

        if (pipes.isEmpty() || pipes.get(pipes.size() - 1).x < WIDTH - 200) {
            pipes.add(new Pipe(WIDTH));
        }
    }

    public void renderGame() {
        repaint();
    }

    public boolean checkCollisions() {
        for (Pipe pipe : pipes) {
            if (birdY <= 0 || birdY >= HEIGHT - BIRD_SIZE) {
                return true;
            }
            if (pipe.x < birdY + BIRD_SIZE && pipe.x + PIPE_WIDTH > birdY &&
                (birdY < pipe.topHeight || birdY + BIRD_SIZE > pipe.topHeight + PIPE_GAP)) {
                return true;
            }
        }
        return false;
    }

    public void restartGame() {
        JOptionPane.showMessageDialog(null, "Game Over! Score: " + score, "Game Over", JOptionPane.YES_NO_OPTION);
        startGame();
    }

    public void runTests() {
        // Placeholder for tests
    }

    private class GamePanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.BLUE);
            g.fillRect(0, 0, WIDTH, HEIGHT);

            g.setColor(Color.YELLOW);
            g.fillOval(50, birdY, BIRD_SIZE, BIRD_SIZE);

            for (Pipe pipe : pipes) {
                g.setColor(Color.GREEN);
                g.fillRect(pipe.x, 0, PIPE_WIDTH, pipe.topHeight);
                g.fillRect(pipe.x, pipe.topHeight + PIPE_GAP, PIPE_WIDTH, HEIGHT);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString("Score: " + score, 10, 30);
        }
    }

    private static class Pipe {
        int x;
        int topHeight;

        Pipe(int x) {
            this.x = x;
            this.topHeight = (int) (Math.random() * (HEIGHT - PIPE_GAP));
        }
    }
}
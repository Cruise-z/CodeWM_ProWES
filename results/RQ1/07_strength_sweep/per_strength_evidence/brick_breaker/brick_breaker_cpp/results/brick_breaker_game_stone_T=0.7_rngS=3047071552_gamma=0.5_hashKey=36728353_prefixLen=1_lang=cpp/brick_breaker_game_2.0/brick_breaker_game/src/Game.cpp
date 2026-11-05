#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>
#include <vector>

void Game::run() {
    // Initialize game objects
    Ball ball(400.0f, 300.0f, 2.0f, 2.0f);
    Paddle paddle(350.0f, 550.0f);
    Brick brick(300.0f, 100.0f);
    Score score;
    
    // Game loop
    bool running = true;
    while (running) {
        // Handle input (in a real implementation, this would read actual input)
        // For now, we'll simulate paddle movement
        paddle.moveRight();
        
        // Update ball position
        ball.move();
        
        // Check collisions
        if (Collision::detectBallWall(ball, 800.0f, 600.0f)) {
            // Reverse ball direction on wall collision
            ball.updateVelocity(-ball.getDX(), ball.getDY());
        }
        
        if (Collision::detectBallPaddle(ball, paddle)) {
            // Reverse ball direction on paddle collision
            ball.updateVelocity(ball.getDX(), -ball.getDY());
        }
        
        if (Collision::detectBallBrick(ball, brick)) {
            // Destroy brick and update score
            brick.destroy();
            score.update(10);
            
            // Reverse ball direction on brick collision
            ball.updateVelocity(ball.getDX(), -ball.getDY());
        }
        
        // Check if game should end (simplified condition)
        if (ball.getY() > 600.0f) {
            running = false;
        }
        
        // In a real game, we would render the frame here
        // For this test version, we just print some debug info
        std::cout << "Ball position: (" << ball.getX() << ", " << ball.getY() << ")\n";
        std::cout << "Paddle position: (" << paddle.getX() << ", " << paddle.getY() << ")\n";
        std::cout << "Brick status: " << (brick.isDestroyed() ? "destroyed" : "active") << "\n";
        std::cout << "Score: " << score.getScore() << "\n\n";
        
        // Break after a few iterations for testing purposes
        static int iterations = 0;
        if (++iterations >= 5) {
            running = false;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score.getScore() << std::endl;
}
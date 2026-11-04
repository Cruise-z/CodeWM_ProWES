#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

int Game::run() {
    // Initialize game components with default values
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Set initial positions
    ball.setPosition(400, 300);
    paddle.setPosition(350, 550);
    brick.setPosition(300, 100);
    
    // Set initial velocities
    ball.setVelocity(2.0f, -2.0f);
    
    // Game loop
    bool running = true;
    while (running) {
        // Move the ball
        ball.move();
        
        // Check collision between ball and paddle
        if (collision.detect(ball, paddle)) {
            // Reverse ball's Y velocity on collision with paddle
            float newDy = -ball.getDy();
            ball.setVelocity(ball.getDx(), newDy);
            
            // Update score
            score.update(10);
        }
        
        // Check collision between ball and brick
        if (collision.detect(ball, brick)) {
            // Destroy the brick
            brick.destroy();
            
            // Reverse ball's Y velocity on collision with brick
            float newDy = -ball.getDy();
            ball.setVelocity(ball.getDx(), newDy);
            
            // Update score
            score.update(50);
        }
        
        // Simple boundary check - bounce off walls
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.setVelocity(-ball.getDx(), ball.getDy());
        }
        if (ball.getY() <= 0) {
            ball.setVelocity(ball.getDx(), -ball.getDy());
        }
        
        // Check if ball goes below paddle (game over condition)
        if (ball.getY() > 600) {
            running = false;
        }
        
        // Break if brick is destroyed
        if (brick.isDestroyed()) {
            running = false;
        }
        
        // In a real implementation, this would be replaced with actual rendering
        // For now, just print some debug info
        std::cout << "Ball Position: (" << ball.getX() << ", " << ball.getY() << ")\n";
        std::cout << "Paddle Position: (" << paddle.getX() << ", " << paddle.getY() << ")\n";
        std::cout << "Brick Destroyed: " << (brick.isDestroyed() ? "Yes" : "No") << "\n";
        std::cout << "Score: " << score.getPoints() << "\n";
        std::cout << "---\n";
        
        // Break after one iteration for demonstration purposes
        // In a real game, this would run continuously in a proper game loop
        break;
    }
    
    std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
    
    return 0;
}
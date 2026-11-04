#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, 
           Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

// Run method implementation
int Game::run() {
    // Initialize game objects to default positions
    ball.setPosition(400, 300);
    ball.setVelocity(2.0f, -2.0f);
    paddle.setPosition(350, 550);
    brick.setPosition(300, 100);
    
    // Simple game loop for demonstration
    // In a real implementation, this would be more complex with proper timing
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball.move();
        
        // Check for collision with paddle
        if (collision.detect(ball, paddle)) {
            // Reverse Y velocity on paddle hit
            float newDx = ball.getDx();
            float newDy = -ball.getDy();
            ball.setVelocity(newDx, newDy);
            
            // Update score
            score.update(10);
        }
        
        // Check for collision with brick
        if (collision.detect(ball, brick)) {
            // Destroy the brick
            brick.destroy();
            
            // Reverse Y velocity on brick hit
            float newDx = ball.getDx();
            float newDy = -ball.getDy();
            ball.setVelocity(newDx, newDy);
            
            // Update score
            score.update(50);
        }
        
        // Simple boundary checking (would be more sophisticated in full game)
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            float newDx = -ball.getDx();
            ball.setVelocity(newDx, ball.getDy());
        }
        
        if (ball.getY() <= 0) {
            float newDy = -ball.getDy();
            ball.setVelocity(ball.getDx(), newDy);
        }
        
        // Check if ball falls below paddle (game over condition)
        if (ball.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score.getScore() << std::endl;
            break;
        }
    }
    
    std::cout << "Game finished. Final Score: " << score.getScore() << std::endl;
    return 0;
}
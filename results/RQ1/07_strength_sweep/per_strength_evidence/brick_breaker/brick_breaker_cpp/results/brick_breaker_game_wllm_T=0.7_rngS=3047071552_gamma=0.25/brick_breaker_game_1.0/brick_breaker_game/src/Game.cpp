#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation - note that this is a simplified version
// In a real implementation, you might want to use smart pointers or factory patterns
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

// Run method implements the main game loop
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Initialize game objects
    ball.setPosition(400, 300);
    paddle.setPosition(350, 550);
    brick.setPosition(300, 100);
    
    // Simple game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball.move();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball direction when hitting paddle
            ball.setDY(-ball.getDY());
            score.update(10); // Add points for hitting paddle
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick and reverse ball direction
            brick.destroy();
            ball.setDY(-ball.getDY());
            score.update(50); // Add more points for breaking brick
        }
        
        // Print current score
        std::cout << "Current Score: " << score.getPoints() << std::endl;
    }
    
    std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
}
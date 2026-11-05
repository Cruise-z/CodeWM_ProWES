#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& b, Paddle& p, Brick& br, Collision& c, Score& s)
    : ball(b), paddle(p), brick(br), collision(c), score(s) {}

// Run method implementation
void Game::run() {
    // Initialize game components
    ball.setPosition(400, 300);
    ball.setVelocity(2, -2);
    paddle.setPosition(350, 550);
    brick.setPosition(200, 100);
    
    // Main game loop
    while (true) {
        // Move the ball
        ball.move();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball's vertical velocity on paddle hit
            ball.setVelocity(ball.getVelocityX(), -ball.getVelocityY());
            score.update(10);  // Update score
        }
        
        if (collision.detect(ball, brick)) {
            brick.destroy();   // Destroy brick on hit
            ball.setVelocity(ball.getVelocityX(), -ball.getVelocityY());  // Reverse ball's vertical velocity
            score.update(50);  // Update score
        }
        
        // Move the paddle (in a real game this would be controlled by input)
        paddle.moveRight();
        
        // Simple exit condition for demo purposes
        if (brick.isAlive() == false) {
            break;
        }
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    // Display final score
    std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
}
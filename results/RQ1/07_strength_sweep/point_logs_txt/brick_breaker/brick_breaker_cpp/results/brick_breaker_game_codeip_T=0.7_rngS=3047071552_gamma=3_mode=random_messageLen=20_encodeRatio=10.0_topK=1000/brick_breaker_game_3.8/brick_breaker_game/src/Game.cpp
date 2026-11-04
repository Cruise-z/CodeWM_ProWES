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
    // Game loop
    while (true) {
        // Move the ball
        ball.move();
        
        // Move the paddle (in a real game, this would be controlled by input)
        // For simplicity in this test environment, we'll just move it once
        paddle.moveRight();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball direction when hitting paddle
            ball.setVelocity(-ball.getDX(), -ball.getDY());
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick and update score when ball hits it
            brick.destroy();
            score.update(10);
            
            // Reverse ball direction
            ball.setVelocity(ball.getDX(), -ball.getDY());
        }
        
        // Simple exit condition for testing purposes
        // In a full game, this would be replaced with proper game state management
        if (score.getScore() >= 100) {
            break;
        }
    }
    
    // Print final score
    std::cout << "Game Over! Final Score: " << score.getScore() << std::endl;
}
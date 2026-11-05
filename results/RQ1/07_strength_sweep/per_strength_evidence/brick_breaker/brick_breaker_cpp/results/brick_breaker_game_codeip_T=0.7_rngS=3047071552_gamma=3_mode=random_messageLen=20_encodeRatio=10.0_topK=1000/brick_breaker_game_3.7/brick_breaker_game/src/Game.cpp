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
    // Initialize game objects
    ball.setPosition(400, 300);
    ball.setVelocity(2.0, -2.0);
    paddle.setPosition(360, 550);
    brick.setPosition(200, 100);
    
    // Game loop
    while (true) {
        // Move the ball
        ball.move();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball's vertical velocity on paddle hit
            ball.setVelocity(ball.getDX(), -ball.getDY());
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick on collision
            brick.destroy();
            // Reverse ball's vertical velocity on brick hit
            ball.setVelocity(ball.getDX(), -ball.getDY());
            // Update score
            score.update(10);
        }
        
        // Simple boundary checking for ball
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.setVelocity(-ball.getDX(), ball.getDY());
        }
        if (ball.getY() <= 0) {
            ball.setVelocity(ball.getDX(), -ball.getDY());
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score.getScore() << std::endl;
            break;
        }
        
        // Simple delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (int i = 0; i < 1000000; ++i) {
            // Busy wait for simplicity
        }
    }
}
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
    ball.setPosition(100, 100);
    ball.setVelocity(5, 5);
    paddle.setPosition(100, 200);
    brick.setPosition(150, 150);
    
    // Main game loop
    while (true) {
        // Move the ball
        ball.move();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball direction when hitting paddle
            ball.setVelocity(-ball.getDX(), -ball.getDY());
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick and update score
            brick.destroy();
            score.update(10);
            
            // Reverse ball direction when hitting brick
            ball.setVelocity(-ball.getDX(), -ball.getDY());
        }
        
        // Simple exit condition for demo purposes
        if (brick.isDestroyed()) {
            std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
            break;
        }
    }
}
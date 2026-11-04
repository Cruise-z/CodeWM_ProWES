#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

// Game run method implementation
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(3, -3);
    paddle_.setPosition(360, 550);
    brick_.setPosition(300, 100);
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_.move();
        
        // Move the paddle (simple AI)
        if (ball_.getX() > paddle_.getX()) {
            paddle_.moveRight();
        } else {
            paddle_.moveLeft();
        }
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            ball_.setVelocity(ball_.getVelocityX(), -ball_.getVelocityY());
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.setVelocity(ball_.getVelocityX(), -ball_.getVelocityY());
            score_.update(50);
        }
        
        // Check wall collisions
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            // Reverse horizontal velocity on side wall collision
            ball_.setVelocity(-ball_.getVelocityX(), ball_.getVelocityY());
        }
        
        // Display current score
        std::cout << "Score: " << score_.getScore() << std::endl;
    }
    
    std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
}
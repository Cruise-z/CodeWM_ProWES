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
    : ball_(ball), paddle_(paddle), brick_(brick), 
      collision_(collision), score_(score) {}

// Main game loop implementation
int Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            // Handle wall collision
            if (ball_.getX() <= ball_.getRadius() || 
                ball_.getX() >= 800 - ball_.getRadius()) {
                ball_.reverseXVelocity();
            }
            if (ball_.getY() <= ball_.getRadius()) {
                ball_.reverseYVelocity();
            }
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseYVelocity();
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.reverseYVelocity();
            score_.update(10);
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // Simple frame delay to control game speed
        // In a real implementation, this would use proper timing
        for (volatile int i = 0; i < 1000000; ++i);
    }
    
    return 0;
}
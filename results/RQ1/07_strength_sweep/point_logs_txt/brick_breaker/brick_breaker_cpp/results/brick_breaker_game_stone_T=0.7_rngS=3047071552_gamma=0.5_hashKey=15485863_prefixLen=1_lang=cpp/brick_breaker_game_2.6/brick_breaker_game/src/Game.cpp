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

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball_.reset();
    paddle_.reset();
    brick_.reset(100.0, 100.0);
    score_.reset();
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Check collisions
        if (collision_.detectWallCollision(ball_)) {
            // Handle wall collision
            if (ball_.getX() <= ball_.getRadius() || ball_.getX() >= 800 - ball_.getRadius()) {
                ball_.reverseXVelocity();
            }
            if (ball_.getY() <= ball_.getRadius()) {
                ball_.reverseYVelocity();
            }
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            collision_.handlePaddleCollision(ball_, paddle_);
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            collision_.handleBrickCollision(ball_, brick_);
            score_.update(10);
        }
        
        // Move paddle (simple AI for demo)
        if (i % 10 == 0) {
            paddle_.moveRight();
        }
        
        // Break if ball falls below screen
        if (ball_.getY() > 600) {
            break;
        }
    }
}
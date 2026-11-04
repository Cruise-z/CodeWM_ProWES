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
    brick_.reset();
    score_.reset();
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Move paddle (in a real game this would be controlled by input)
        // For simplicity, we'll just move it left and right in a loop
        static bool moving_right = true;
        if (moving_right) {
            paddle_.moveRight();
            if (paddle_.getX() + paddle_.getWidth() >= 800) {  // Right boundary
                moving_right = false;
            }
        } else {
            paddle_.moveLeft();
            if (paddle_.getX() <= 0) {  // Left boundary
                moving_right = true;
            }
        }
        
        // Check collisions
        if (collision_.detectWallCollision(ball_)) {
            // Reverse ball direction when hitting walls
            ball_.setVelocity(-ball_.getVelocityX(), ball_.getVelocityY());
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.setVelocity(ball_.getVelocityX(), -ball_.getVelocityY());
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
            
            // Reverse ball direction when hitting brick
            ball_.setVelocity(ball_.getVelocityX(), -ball_.getVelocityY());
        }
        
        // Break condition - for demo purposes, we'll break after some time
        // In a real game, this would be replaced with proper game end conditions
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 1000) {
            break;
        }
    }
    
    // Print final score
    std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
}
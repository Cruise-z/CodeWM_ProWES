#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(new Ball()), 
               paddle_(new Paddle()), 
               bricks_(new Brick[kNumBricks]), 
               collision_(new Collision()), 
               score_(new Score()),
               is_running_(true) {
    // Initialize bricks with positions
    for (int i = 0; i < kNumBricks; ++i) {
        bricks_[i].setPosition(50 + (i % 5) * 100, 50 + (i / 5) * 50);
    }
}

// Destructor implementation
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete[] bricks_;
    delete collision_;
    delete score_;
}

// Run method implementation
int Game::run() {
    // Main game loop
    while (is_running_) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        // Ball with walls
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            // Simple wall collision handling - reverse appropriate velocity
            if (ball_->getX() <= 0 || ball_->getX() >= 800) {
                ball_->reverseX();
            }
            if (ball_->getY() <= 0 || ball_->getY() >= 600) {
                ball_->reverseY();
            }
        }
        
        // Ball with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseY(); // Reverse vertical direction on paddle hit
        }
        
        // Ball with bricks
        for (int i = 0; i < kNumBricks; ++i) {
            if (!bricks_[i].isDestroyed() && collision_->detect(*ball_, bricks_[i])) {
                bricks_[i].destroy();
                ball_->reverseY(); // Reverse vertical direction on brick hit
                score_->update(10); // Add points for breaking a brick
                break; // Only process one collision per frame
            }
        }
        
        // Check win condition (all bricks destroyed)
        bool all_destroyed = true;
        for (int i = 0; i < kNumBricks; ++i) {
            if (!bricks_[i].isDestroyed()) {
                all_destroyed = false;
                break;
            }
        }
        
        if (all_destroyed) {
            std::cout << "Congratulations! You won!" << std::endl;
            std::cout << "Final Score: " << score_->getScore() << std::endl;
            is_running_ = false;
        }
        
        // Simple frame delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        // For now, we'll just simulate a brief pause
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
    return 0;
}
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
               is_running_(false) {
    // Initialize bricks with default positions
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
    is_running_ = true;
    
    // Simple game loop
    while (is_running_) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        // Wall collision
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            // Reverse ball velocity on wall collision
            if (ball_->getX() <= 0 || ball_->getX() >= 800) {
                ball_->reverseVelocityX();
            }
            if (ball_->getY() <= 0 || ball_->getY() >= 600) {
                ball_->reverseVelocityY();
            }
        }
        
        // Paddle collision
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVelocityY();
            // Add some randomness to bounce angle
            if (ball_->getVelocityX() > 0) {
                ball_->setVelocity(ball_->getVelocityX() + 1, ball_->getVelocityY());
            } else {
                ball_->setVelocity(ball_->getVelocityX() - 1, ball_->getVelocityY());
            }
        }
        
        // Brick collision
        for (int i = 0; i < kNumBricks; ++i) {
            if (!bricks_[i].isDestroyed() && collision_->detect(*ball_, bricks_[i])) {
                bricks_[i].destroy();
                ball_->reverseVelocityY();
                score_->update(10);
                break;
            }
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball_->getY() > 600) {
            is_running_ = false;
        }
        
        // Simple delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
    return 0;
}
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
    // Initialize bricks positions
    const float brick_width = Brick::kDefaultWidth;
    const float brick_height = Brick::kDefaultHeight;
    const float start_x = 50.0f;
    const float start_y = 50.0f;
    
    for (int i = 0; i < kNumBricks; ++i) {
        float x = start_x + (i % 5) * (brick_width + 10.0f);
        float y = start_y + (i / 5) * (brick_height + 10.0f);
        bricks_[i].setPosition(x, y);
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
    
    // Main game loop
    while (is_running_) {
        // Move ball
        ball_->move();
        
        // Check collisions
        // Wall collision
        if (collision_->detectWallCollision(*ball_, 800.0f, 600.0f)) {
            // Handle wall collision (reverse velocity)
            if (ball_->getX() <= 0 || ball_->getX() >= 800.0f) {
                ball_->reverseVelocityX();
            }
            if (ball_->getY() <= 0 || ball_->getY() >= 600.0f) {
                ball_->reverseVelocityY();
            }
        }
        
        // Paddle collision
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVelocityY();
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
        if (ball_->getY() > 600.0f) {
            is_running_ = false;
            std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
            break;
        }
        
        // Simple delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    return 0;
}
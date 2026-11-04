#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(nullptr), paddle_(nullptr), bricks_(nullptr), collision_(nullptr), score_(nullptr), is_running_(false) {
    // Initialize game components
    ball_ = new Ball();
    paddle_ = new Paddle();
    collision_ = new Collision();
    score_ = new Score();
    
    // Initialize bricks
    bricks_ = new Brick[kNumBricks];
    // Position bricks in a grid pattern
    const float brick_width = Brick::kDefaultWidth;
    const float brick_height = Brick::kDefaultHeight;
    const float start_x = 50.0f;
    const float start_y = 50.0f;
    const float spacing_x = brick_width + 10.0f;
    const float spacing_y = brick_height + 10.0f;
    
    for (int i = 0; i < kNumBricks; ++i) {
        float x = start_x + (i % 5) * spacing_x;
        float y = start_y + (i / 5) * spacing_y;
        bricks_[i].setPosition(x, y);
    }
}

// Destructor implementation
Game::~Game() {
    // Clean up dynamically allocated memory
    delete ball_;
    delete paddle_;
    delete collision_;
    delete score_;
    delete[] bricks_;
}

// Run method implementation
int Game::run() {
    is_running_ = true;
    
    std::cout << "Starting Pong game..." << std::endl;
    
    // Main game loop
    while (is_running_) {
        // Update ball position
        ball_->move();
        
        // Simple collision detection with walls
        const float window_width = 800.0f;
        const float window_height = 600.0f;
        
        if (collision_->detectWallCollision(*ball_, window_width, window_height)) {
            // Reverse ball velocity on wall collision
            if (ball_->getX() <= 0 || ball_->getX() >= window_width) {
                ball_->reverseVelocityX();
            }
            if (ball_->getY() <= 0) {
                ball_->reverseVelocityY();
            }
            // If ball goes below paddle, end game
            if (ball_->getY() >= window_height) {
                is_running_ = false;
                std::cout << "Game Over! Ball went out of bounds." << std::endl;
                break;
            }
        }
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVelocityY();
            // Add some horizontal velocity change on paddle hit
            ball_->setVelocity(ball_->getVelocityX() * 1.05f, ball_->getVelocityY());
        }
        
        // Check collision with bricks
        for (int i = 0; i < kNumBricks; ++i) {
            if (!bricks_[i].isDestroyed() && collision_->detect(*ball_, bricks_[i])) {
                bricks_[i].destroy();
                ball_->reverseVelocityY();
                score_->update(10);
                break;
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
            std::cout << "Congratulations! You cleared all bricks!" << std::endl;
            std::cout << "Final Score: " << score_->getPoints() << std::endl;
            is_running_ = false;
            break;
        }
        
        // Simple delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Final Score: " << score_->getPoints() << std::endl;
    return 0;
}
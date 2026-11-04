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
               bricks_(new Brick[10]),  // Initialize with 10 bricks
               collision_(new Collision()),
               score_(new Score()),
               is_running_(true) {
    // Initialize bricks with positions
    for (int i = 0; i < kNumBricks; ++i) {
        bricks_[i].setPosition(50 + i * 60, 50);  // Simple grid layout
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
        // Update ball position
        ball_->move();
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_)) {
            // Handle wall collision
            if (ball_->getX() <= 0 || ball_->getX() >= 800) {
                ball_->reverseVelocityX();
            }
            if (ball_->getY() <= 0) {
                ball_->reverseVelocityY();
            }
            // Game over condition if ball hits bottom
            if (ball_->getY() >= 600) {
                is_running_ = false;
                break;
            }
        }

        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVelocityY();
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

        // Simple rendering simulation
        std::cout << "Ball at (" << ball_->getX() << ", " << ball_->getY() << ")\n";
        std::cout << "Score: " << score_->getScore() << "\n";
        
        // Break condition for demo purposes
        if (score_->getScore() >= 100) {
            is_running_ = false;
        }
    }

    std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
    return 0;
}
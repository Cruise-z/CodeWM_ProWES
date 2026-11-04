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
    // Initialize bricks positions
    const float brick_width = 50.0f;
    const float brick_height = 20.0f;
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
    // Simple game loop for demonstration
    while (is_running_ && score_->getScore() < 100) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_, 600.0f)) {
            ball_->reverseVelocityY();
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVelocityY();
        }
        
        // Check brick collisions
        for (int i = 0; i < kNumBricks; ++i) {
            if (bricks_[i].isActive() && collision_->detect(*ball_, bricks_[i])) {
                bricks_[i].destroy();
                ball_->reverseVelocityY();
                score_->update(10);
                break;
            }
        }
        
        // Simple exit condition for demo purposes
        if (ball_->getY() > 600.0f) {
            is_running_ = false;
        }
    }
    
    return 0;
}
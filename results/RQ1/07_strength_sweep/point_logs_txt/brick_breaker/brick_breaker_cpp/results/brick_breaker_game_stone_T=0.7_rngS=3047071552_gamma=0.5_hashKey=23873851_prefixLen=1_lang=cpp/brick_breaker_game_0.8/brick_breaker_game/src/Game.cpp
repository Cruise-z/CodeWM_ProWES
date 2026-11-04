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
    // Main game loop
    while (is_running_) {
        // In a real implementation, this would handle input, update game state,
        // check collisions, and render. For this protocol test, we'll simulate
        // basic interactions.
        
        // Move the ball
        ball_->move();
        
        // Simple collision detection with paddle (for demo purposes)
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->respondToPaddleCollision(*ball_);
            score_->update(10);
        }
        
        // Simple collision detection with bricks (for demo purposes)
        for (int i = 0; i < kNumBricks; ++i) {
            if (bricks_[i].isActive() && collision_->detect(*ball_, bricks_[i])) {
                collision_->respondToBrickCollision(*ball_);
                bricks_[i].destroy();
                score_->update(50);
                break; // Only process first collision
            }
        }
        
        // Simulate game running for a short time
        // In a real game, this would be replaced with proper timing and input handling
        break; // Just one iteration for protocol test
    }
    
    return 0;
}
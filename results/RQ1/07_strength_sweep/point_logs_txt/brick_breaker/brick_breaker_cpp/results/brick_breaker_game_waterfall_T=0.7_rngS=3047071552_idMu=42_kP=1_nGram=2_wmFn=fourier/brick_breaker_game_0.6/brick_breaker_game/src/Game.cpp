#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(nullptr), paddle_(nullptr), brick_(nullptr), collision_(nullptr), score_(nullptr), is_running_(false) {
    // Initialize game components
    ball_ = new Ball();
    paddle_ = new Paddle();
    brick_ = new Brick();
    collision_ = new Collision();
    score_ = new Score();
    
    // Set initial positions
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, 2.0f);
    paddle_->setPosition(50, 250);
    brick_->setPosition(300, 100);
}

// Destructor implementation
Game::~Game() {
    // Clean up dynamically allocated memory
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

// Run method implementation
int Game::run() {
    is_running_ = true;
    
    std::cout << "Starting Pong game...\n";
    
    // Main game loop
    while (is_running_) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_, 600)) {
            ball_->reverseVelocityY();
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVelocityX();
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            ball_->reverseVelocityY();
            score_->update();
        }
        
        // Simple game exit condition (for demonstration)
        // In a real game, this would be more complex
        if (brick_->isDestroyed()) {
            is_running_ = false;
        }
        
        // Small delay to control game speed
        // In a real implementation, this would use proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game ended. Final score: " << score_->getScore() << std::endl;
    
    return 0;
}
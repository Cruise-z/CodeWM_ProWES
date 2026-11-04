#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(nullptr), paddle_(nullptr), brick_(nullptr), collision_(nullptr), score_(nullptr), is_running_(false) {
    // Initialize game objects
    ball_ = new Ball();
    paddle_ = new Paddle();
    brick_ = new Brick();
    collision_ = new Collision();
    score_ = new Score();
    
    // Set initial positions
    ball_->setPosition(400, 300);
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

// Main game loop implementation
int Game::run() {
    is_running_ = true;
    
    std::cout << "Starting Pong game...\n";
    
    // Simple game loop for demonstration
    while (is_running_) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball's horizontal velocity on paddle hit
            ball_->reverseXVelocity();
            
            // Update score
            score_->update(10);
        }
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            // Reverse vertical velocity on wall hit
            ball_->reverseYVelocity();
        }
        
        // Check brick collision
        if (collision_->detect(*ball_, *brick_)) {
            // Destroy brick on collision
            brick_->destroy();
            
            // Update score
            score_->update(50);
        }
        
        // Break condition for demo purposes
        if (score_->getPoints() >= 100) {
            is_running_ = false;
        }
        
        // Small delay to simulate game loop timing
        // In a real game, this would be replaced with proper timing logic
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game over! Final score: " << score_->getPoints() << "\n";
    return 0;
}
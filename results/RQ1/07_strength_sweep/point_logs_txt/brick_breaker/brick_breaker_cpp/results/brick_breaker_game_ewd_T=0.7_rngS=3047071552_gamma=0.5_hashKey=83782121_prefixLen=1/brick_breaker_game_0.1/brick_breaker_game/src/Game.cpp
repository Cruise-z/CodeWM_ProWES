#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() 
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()),
      is_running_(false) {
}

// Destructor implementation
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

// Run method implementation
int Game::run() {
    // Initialize game state
    is_running_ = true;
    
    // Set initial positions
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(50, 250);
    brick_->setPosition(300, 100);
    
    std::cout << "Game started!" << std::endl;
    
    // Main game loop
    while (is_running_) {
        // Move game objects
        ball_->move();
        paddle_->moveUp(); // Simple movement for demo
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseYVelocity();
            score_->update(10);
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            ball_->reverseYVelocity();
            score_->update(50);
        }
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            ball_->reverseXVelocity();
        }
        
        // Simple exit condition for demo
        if (score_->getPoints() >= 100) {
            is_running_ = false;
        }
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game ended! Final score: " << score_->getPoints() << std::endl;
    return 0;
}
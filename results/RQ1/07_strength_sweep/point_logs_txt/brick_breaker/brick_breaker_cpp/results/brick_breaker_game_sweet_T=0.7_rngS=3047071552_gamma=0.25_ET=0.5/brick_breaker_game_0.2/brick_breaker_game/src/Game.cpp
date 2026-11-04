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
      score_(new Score()) {
}

// Destructor implementation
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

// Main game loop implementation
int Game::run() {
    // Initialize game state
    ball_->setPosition(400, 300);  // Center the ball
    ball_->setVelocity(2.0f, -2.0f);  // Set initial velocity
    
    paddle_->setPosition(350, 550);  // Position paddle at bottom
    paddle_->setSize(100, 20);  // Set paddle dimensions
    
    brick_->setPosition(325, 100);  // Position brick at top
    brick_->setSize(50, 20);  // Set brick dimensions
    
    const float kScreenWidth = 800.0f;
    const float kScreenHeight = 600.0f;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {  // Simulate 100 frames for testing
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_, kScreenWidth, kScreenHeight)) {
            collision_->handleWallCollision(*ball_, kScreenWidth, kScreenHeight);
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->handlePaddleCollision(*ball_, *paddle_);
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            collision_->handleBrickCollision(*ball_, *brick_);
            score_->update(10);  // Add points for breaking brick
        }
        
        // In a real game, this would be replaced with actual rendering
        // and input handling
        
        // Check if brick is destroyed to end simulation
        if (brick_->isDestroyed()) {
            break;
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->getPoints() << std::endl;
    return 0;
}
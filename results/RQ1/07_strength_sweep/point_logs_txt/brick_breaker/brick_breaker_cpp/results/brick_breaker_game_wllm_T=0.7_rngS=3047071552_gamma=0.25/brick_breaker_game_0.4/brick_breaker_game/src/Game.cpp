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
    // Initialize game entities with default values
    ball_->setPosition(400, 300);  // Center the ball
    ball_->setVelocity(2.0f, -2.0f);  // Set initial velocity
    
    paddle_->setPosition(350, 550);  // Position paddle at bottom
    paddle_->setSize(100, 20);  // Set paddle dimensions
    
    brick_->setPosition(325, 100);  // Position brick at top
    brick_->setSize(50, 20);  // Set brick dimensions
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
    std::cout << "Starting Pong game..." << std::endl;
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            collision_->handleWallCollision(*ball_, 800, 600);
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->handlePaddleCollision(*ball_, *paddle_);
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            collision_->handleBrickCollision(*ball_, *brick_);
            score_->update(10);
        }
        
        // Print current state for debugging
        std::cout << "Ball position: (" << ball_->getX() << ", " << ball_->getY() << ")" << std::endl;
        std::cout << "Score: " << score_->getPoints() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->getPoints() << std::endl;
    return 0;
}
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
      is_running_(true) {
    // Initialize game objects with default positions
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, 2.0f);
    paddle_->setPosition(50, 250);
    brick_->setPosition(300, 100);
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
    // Simple game loop for demonstration
    // In a real implementation, this would contain proper game loop logic
    // with input handling, rendering, and timing
    
    // For now, just simulate some basic interactions
    try {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            // Reverse ball velocity on wall collision
            ball_->reverseXVelocity();
            ball_->reverseYVelocity();
        }
        
        // Simulate paddle movement (just for testing purposes)
        paddle_->moveDown();
        
        // Simulate brick destruction on collision
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            score_->update(10);
        }
        
        // Return success
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Game error: " << e.what() << std::endl;
        return 1;
    }
}
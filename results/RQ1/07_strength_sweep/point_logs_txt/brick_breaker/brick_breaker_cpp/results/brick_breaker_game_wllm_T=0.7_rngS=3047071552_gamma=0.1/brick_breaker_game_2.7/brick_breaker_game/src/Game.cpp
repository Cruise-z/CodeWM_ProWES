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
               collision_(new Collision()),
               score_(new Score()),
               is_running_(true) {
    // Initialize bricks
    for (int i = 0; i < kNumBricks; ++i) {
        bricks_[i] = new Brick(i * 50, 50);  // Simple layout for demonstration
    }
}

// Destructor implementation
Game::~Game() {
    // Clean up dynamically allocated objects
    delete ball_;
    delete paddle_;
    delete collision_;
    delete score_;
    
    // Clean up bricks
    for (int i = 0; i < kNumBricks; ++i) {
        delete bricks_[i];
    }
}

// Run method implementation
int Game::run() {
    std::cout << "Starting Pong game..." << std::endl;
    
    // Main game loop
    while (is_running_) {
        // Update ball position
        ball_->move();
        
        // Update paddle position (in a real game, this would be controlled by input)
        // For this test version, we'll just move it slightly
        paddle_->moveHorizontal(1.0f);
        
        // Detect collisions
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseYVelocity();
        }
        
        // Check collision with bricks
        for (int i = 0; i < kNumBricks; ++i) {
            if (bricks_[i]->isActive() && collision_->detect(*ball_, *bricks_[i])) {
                bricks_[i]->destroy();
                ball_->reverseYVelocity();
                score_->update(10);  // Add points for destroying a brick
                break;
            }
        }
        
        // Check boundary collisions
        int boundary_hit = collision_->detectBoundaryCollision(*ball_, 800.0f, 600.0f);
        switch (boundary_hit) {
            case 1: // Top boundary
            case 2: // Bottom boundary
                ball_->reverseYVelocity();
                break;
            case 3: // Left boundary
            case 4: // Right boundary
                ball_->reverseXVelocity();
                break;
            default:
                break;
        }
        
        // Simple exit condition for demo purposes
        // In a real game, this would be based on game state (e.g., win/lose conditions)
        if (score_->getPoints() >= 100) {
            is_running_ = false;
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->getPoints() << std::endl;
    return 0;
}
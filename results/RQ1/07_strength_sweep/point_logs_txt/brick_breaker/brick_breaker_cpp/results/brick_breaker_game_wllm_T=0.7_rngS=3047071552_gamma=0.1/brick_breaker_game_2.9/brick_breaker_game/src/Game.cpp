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
        // Check boundary collisions
        int boundary_collision = collision_->detectBoundaryCollision(*ball_, 800.0f, 600.0f);
        if (boundary_collision != 0) {
            // Handle boundary collision
            if (boundary_collision == 1 || boundary_collision == 2) {  // Top or bottom
                ball_->reverseYVelocity();
            } else if (boundary_collision == 3 || boundary_collision == 4) {  // Left or right
                ball_->reverseXVelocity();
            }
        }
        
        // Check paddle collision
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseYVelocity();
        }
        
        // Check brick collisions
        for (int i = 0; i < kNumBricks; ++i) {
            if (bricks_[i]->isActive() && collision_->detect(*ball_, *(bricks_[i]))) {
                bricks_[i]->destroy();
                ball_->reverseYVelocity();
                score_->update(10);  // Add points for destroying a brick
                break;
            }
        }
        
        // Simple termination condition for demo purposes
        if (ball_->getY() > 600) {  // Ball goes below screen
            is_running_ = false;
        }
        
        // In a real implementation, this would be replaced with actual game loop timing
        // For now, we'll just simulate a small delay
        // usleep(10000); // Uncomment if you have usleep available
        
        // Break after a few iterations for testing
        static int iteration = 0;
        if (++iteration > 10) {
            is_running_ = false;
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->getPoints() << std::endl;
    return 0;
}
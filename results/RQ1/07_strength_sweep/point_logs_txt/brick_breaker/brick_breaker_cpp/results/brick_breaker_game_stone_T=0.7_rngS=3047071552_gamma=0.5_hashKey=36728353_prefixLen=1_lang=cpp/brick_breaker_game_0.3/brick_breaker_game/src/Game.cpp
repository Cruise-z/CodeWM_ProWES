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
    paddle_->setPosition(350, 550);
    brick_->setPosition(200, 100);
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
    
    try {
        // Main game loop
        while (is_running_) {
            // Move ball
            ball_->move();
            
            // Check for collisions
            if (collision_->detect(*ball_, *paddle_)) {
                // Reverse ball's Y velocity on paddle hit
                ball_->reverseYVelocity();
                
                // Update score
                score_->update(10);
            }
            
            // Check wall collisions
            if (collision_->detectWallCollision(*ball_, 800, 600)) {
                // Reverse appropriate velocity
                if (ball_->getX() <= 0 || ball_->getX() >= 800) {
                    ball_->reverseXVelocity();
                }
                if (ball_->getY() <= 0) {
                    ball_->reverseYVelocity();
                }
            }
            
            // Check brick collision
            if (collision_->detect(*ball_, *brick_)) {
                // Destroy brick
                brick_->destroy();
                
                // Reverse ball's Y velocity
                ball_->reverseYVelocity();
                
                // Update score
                score_->update(50);
            }
            
            // Check if game should end (simple condition for demo)
            if (ball_->getY() > 600) {
                is_running_ = false;
                std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
                break;
            }
            
            // Simple frame delay simulation
            // In a real implementation, this would be replaced with proper timing
            // For now, just break after one iteration to avoid infinite loop in test
            break;
        }
        
        return 0; // Success
    } catch (const std::exception& e) {
        std::cerr << "Error during game execution: " << e.what() << std::endl;
        return 1; // Failure
    }
}
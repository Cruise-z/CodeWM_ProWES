#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()),
      is_running_(false) {}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method controls the game execution flow,
 * updating all game entities and checking for collisions.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Initialize game state
    is_running_ = true;
    
    // Main game loop
    while (is_running_) {
        // Update ball position
        ball_->move();
        
        // Update paddle position (for testing purposes, we'll just move it up and down)
        static bool move_up = true;
        if (move_up) {
            paddle_->moveUp();
        } else {
            paddle_->moveDown();
        }
        // Toggle direction every few iterations
        static int counter = 0;
        counter++;
        if (counter > 50) {
            move_up = !move_up;
            counter = 0;
        }
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball's Y velocity on paddle hit
            ball_->reverseYVelocity();
            
            // Update score
            score_->update(10);
        }
        
        // Check for wall collisions
        if (collision_->detectWallCollision(*ball_, 600.0f)) {
            // Reverse ball's Y velocity on wall hit
            ball_->reverseYVelocity();
        }
        
        // Check for brick collisions
        if (collision_->detect(*ball_, *brick_)) {
            // Destroy brick
            brick_->destroy();
            
            // Update score
            score_->update(50);
        }
        
        // Simple game exit condition (for testing purposes)
        if (score_->getScore() >= 100) {
            is_running_ = false;
        }
    }
    
    // Print final score
    std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
    
    return 0;
}
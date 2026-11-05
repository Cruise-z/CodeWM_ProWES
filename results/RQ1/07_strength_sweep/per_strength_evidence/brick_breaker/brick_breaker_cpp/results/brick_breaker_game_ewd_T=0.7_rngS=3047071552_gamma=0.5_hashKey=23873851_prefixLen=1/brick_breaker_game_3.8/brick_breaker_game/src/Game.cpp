#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor initializes game components
Game::Game() 
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {
}

// Destructor cleans up dynamically allocated memory
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

// Main game loop
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Simple game loop - in a real implementation this would be more sophisticated
    // with proper timing and event handling
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->respond_to_paddle_collision(*ball_, *paddle_);
            score_->update(10); // Add points for paddle hit
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            collision_->respond_to_brick_collision(*ball_, *brick_);
            brick_->destroy(); // Destroy brick on hit
            score_->update(50); // Add more points for brick hit
        }
        
        // Display current score
        std::cout << "Score: " << score_->get_points() << std::endl;
        
        // Check if brick is destroyed
        if (brick_->is_destroyed()) {
            std::cout << "Brick destroyed!" << std::endl;
            break;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score_->get_points() << std::endl;
}
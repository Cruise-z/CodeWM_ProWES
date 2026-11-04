#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()),
      is_running_(true) {}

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
 * This method contains the primary game execution logic,
 * including updating game objects, checking collisions,
 * and managing the game state.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Main game loop
    while (is_running_) {
        // Update ball position
        ball_->move();
        
        // Update paddle position
        paddle_->move();
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            // Handle paddle collision (simple bounce)
            // In a real implementation, this would modify ball velocity
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            // Handle brick collision
            brick_->destroy();
            score_->update(10); // Add points for destroying brick
        }
        
        // Simple exit condition for demo purposes
        // In a real game, this would check for win/lose conditions
        if (ball_->getPositionY() > 400) { // Ball falls below screen
            is_running_ = false;
        }
    }
    
    return 0;
}
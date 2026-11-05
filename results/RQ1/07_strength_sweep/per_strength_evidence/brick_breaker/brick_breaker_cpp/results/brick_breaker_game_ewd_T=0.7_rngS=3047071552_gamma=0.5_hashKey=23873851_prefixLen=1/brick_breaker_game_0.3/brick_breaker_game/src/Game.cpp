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
    : ball_(new Ball(400, 300, 2.0f, -2.0f)),
      paddle_(new Paddle(350, 550, 100, 20)),
      brick_(new Brick(200, 100, 80, 20)),
      collision_(new Collision()),
      score_(new Score()),
      is_running_(true) {
}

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
 * including updating game objects, checking for collisions,
 * and managing the game state.
 * 
 * @return int Exit code indicating success or failure
 */
int Game::run() {
    // Simple game loop for demonstration
    for (int i = 0; i < 10 && is_running_; ++i) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->respondToPaddleCollision(*ball_, *paddle_);
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            collision_->respondToBrickCollision(*ball_, *brick_);
            brick_->destroy();
            score_->update(10);
        }
        
        // Print current state for debugging
        std::cout << "Ball position: (" << ball_->getX() << ", " << ball_->getY() << ")\n";
        std::cout << "Paddle position: (" << paddle_->getX() << ", " << paddle_->getY() << ")\n";
        std::cout << "Brick destroyed: " << (brick_->isDestroyed() ? "yes" : "no") << "\n";
        std::cout << "Score: " << score_->getPoints() << "\n\n";
    }
    
    return 0;
}
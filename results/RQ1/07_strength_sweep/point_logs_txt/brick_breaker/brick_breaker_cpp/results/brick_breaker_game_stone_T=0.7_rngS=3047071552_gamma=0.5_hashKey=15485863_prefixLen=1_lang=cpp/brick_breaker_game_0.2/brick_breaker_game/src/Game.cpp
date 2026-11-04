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
Game::Game() : ball_(new Ball()), paddle_(new Paddle()), brick_(new Brick()), 
               collision_(new Collision()), score_(new Score()) {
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
 * This method contains the primary game loop logic that updates
 * game state and renders the game.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Initialize game objects
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(350, 550);
    brick_->setPosition(300, 100);
    
    const float kScreenWidth = 800.0f;
    const float kScreenHeight = 600.0f;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_->move();
        
        // Check collisions
        if (collision_->detectWallCollision(*ball_, kScreenWidth, kScreenHeight)) {
            collision_->handleWallCollision(*ball_, kScreenWidth, kScreenHeight);
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->handlePaddleCollision(*ball_, *paddle_);
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            collision_->handleBrickCollision(*ball_, *brick_);
            score_->update(10);
        }
        
        // Simple paddle movement simulation
        if (i % 20 == 0) {
            paddle_->moveRight();
        } else if (i % 20 == 10) {
            paddle_->moveLeft();
        }
        
        // Break if brick is destroyed
        if (brick_->isDestroyed()) {
            break;
        }
    }
    
    std::cout << "Final score: " << score_->getPoints() << std::endl;
    return 0;
}
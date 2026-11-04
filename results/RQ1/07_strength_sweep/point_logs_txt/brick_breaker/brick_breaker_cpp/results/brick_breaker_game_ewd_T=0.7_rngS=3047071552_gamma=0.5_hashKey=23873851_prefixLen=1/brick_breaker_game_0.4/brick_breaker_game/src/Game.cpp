#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game() 
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick(100.0f, 100.0f)),
      collision_(new Collision()),
      score_(new Score()),
      is_running_(true) {
}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Initialize game objects
    ball_->setPosition(400.0f, 300.0f);
    ball_->setVelocity(2.0f, 2.0f);
    paddle_->setPosition(360.0f, 550.0f);
    
    // Main game loop
    while (is_running_) {
        // Move game objects
        ball_->move();
        paddle_->moveRight(); // Example movement
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_, 800.0f, 600.0f)) {
            collision_->handleWallCollision(*ball_, 0); // Assuming 0 means side wall
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->handlePaddleCollision(*ball_);
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            collision_->handleBrickCollision(*ball_, *brick_);
            score_->update(10);
        }
        
        // Simple exit condition for demo purposes
        if (ball_->getY() > 600.0f) {
            is_running_ = false;
        }
    }
    
    std::cout << "Final Score: " << score_->getScore() << std::endl;
    return 0;
}
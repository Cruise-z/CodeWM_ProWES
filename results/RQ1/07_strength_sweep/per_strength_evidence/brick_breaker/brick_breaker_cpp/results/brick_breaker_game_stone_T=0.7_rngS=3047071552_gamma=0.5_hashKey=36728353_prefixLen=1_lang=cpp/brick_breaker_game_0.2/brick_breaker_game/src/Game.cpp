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
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()),
      is_running_(false) {}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Initialize game objects
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, 2.0f);
    paddle_->setPosition(50, 250);
    brick_->setPosition(300, 100);
    
    is_running_ = true;
    
    // Main game loop
    while (is_running_) {
        // Move game objects
        ball_->move();
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseYVelocity();
            score_->update(10);
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            ball_->reverseYVelocity();
            score_->update(50);
        }
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            ball_->reverseXVelocity();
        }
        
        // Simple game over condition (ball goes below paddle)
        if (ball_->getY() > 600) {
            is_running_ = false;
            std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
        }
        
        // Break the loop for this example - in a real game this would be replaced with proper timing
        break;
    }
    
    return 0;
}
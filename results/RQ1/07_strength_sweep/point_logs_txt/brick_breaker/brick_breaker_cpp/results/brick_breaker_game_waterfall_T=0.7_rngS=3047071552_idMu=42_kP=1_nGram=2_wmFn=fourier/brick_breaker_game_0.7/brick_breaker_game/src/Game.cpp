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
      is_running_(true) {}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Initialize game components
    ball_->setPosition(400, 300);
    ball_->setVelocityX(2.0f);
    ball_->setVelocityY(2.0f);
    paddle_->setPosition(50, 270);
    brick_->setPosition(300, 100);
    
    // Main game loop
    while (is_running_) {
        // Move ball
        ball_->move();
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 600)) {
            // Reverse vertical velocity on wall collision
            ball_->setVelocityY(-ball_->getVelocityY());
        }
        
        // Check paddle collision
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse horizontal velocity on paddle collision
            ball_->setVelocityX(-ball_->getVelocityX());
        }
        
        // Check brick collision
        if (collision_->detect(*ball_, *brick_)) {
            // Destroy brick and update score
            brick_->destroy();
            score_->update();
            
            // Reverse vertical velocity on brick collision
            ball_->setVelocityY(-ball_->getVelocityY());
        }
        
        // Simple game over condition (ball goes off screen)
        if (ball_->getY() > 600 || ball_->getY() < 0) {
            is_running_ = false;
        }
        
        // In a real implementation, this would be replaced with proper game loop timing
        // For now, just a simple delay to demonstrate the concept
        // std::this_thread::sleep_for(std::chrono::milliseconds(16)); // ~60 FPS
    }
    
    std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
    return 0;
}
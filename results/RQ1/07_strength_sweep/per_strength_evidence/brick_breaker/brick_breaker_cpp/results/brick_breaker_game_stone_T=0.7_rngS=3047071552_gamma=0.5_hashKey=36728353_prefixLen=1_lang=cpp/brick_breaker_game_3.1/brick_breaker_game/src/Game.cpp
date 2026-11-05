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
    is_running_ = true;
    
    // Initialize game components
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, 2.0f);
    paddle_->setPosition(360, 550);
    brick_->setPosition(300, 100);
    
    while (is_running_) {
        // Move ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_)) {
            ball_->reverseYVelocity();
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseYVelocity();
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            ball_->reverseYVelocity();
            score_->update(10);
        }
        
        // Simple game over condition (ball goes below paddle)
        if (ball_->getY() > 600) {
            is_running_ = false;
            std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
        }
        
        // For demonstration purposes, break after a few iterations
        // In a real game, this would be replaced by proper game loop timing
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 100) {
            is_running_ = false;
        }
    }
    
    return 0;
}
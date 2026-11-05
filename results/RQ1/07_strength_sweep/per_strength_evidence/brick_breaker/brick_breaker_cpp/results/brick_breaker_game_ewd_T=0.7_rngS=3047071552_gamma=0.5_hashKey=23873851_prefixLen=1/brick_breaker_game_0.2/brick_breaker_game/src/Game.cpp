#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game() 
    : ball_(new Ball(400, 300, 2, -2)),
      paddle_(new Paddle(350, 550, 100, 20)),
      brick_(new Brick(100, 100, 80, 30)),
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
    // Main game loop
    while (is_running_) {
        // Update game objects
        ball_->move();
        
        // Simple collision detection with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->respondToPaddleCollision(*ball_, *paddle_);
        }
        
        // Simple collision detection with brick
        if (collision_->detect(*ball_, *brick_)) {
            collision_->respondToBrickCollision(*ball_, *brick_);
            brick_->destroy();
            score_->update(10);
        }
        
        // Check if ball is out of bounds (simple game over condition)
        if (ball_->getY() > 600) {
            is_running_ = false;
        }
        
        // In a real implementation, this would be replaced with proper input handling
        // and rendering logic
        
        // Small delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        // For now, just break after one iteration for testing purposes
        break;
    }
    
    std::cout << "Game ended. Final score: " << score_->getPoints() << std::endl;
    return 0;
}
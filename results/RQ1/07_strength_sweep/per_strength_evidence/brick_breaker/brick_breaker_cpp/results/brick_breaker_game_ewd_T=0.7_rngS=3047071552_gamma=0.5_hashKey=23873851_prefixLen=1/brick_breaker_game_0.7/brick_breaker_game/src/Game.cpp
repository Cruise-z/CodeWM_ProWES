#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() 
    : ball_(new Ball(400, 300, 2, 2)),
      paddle_(new Paddle(350, 550, 100, 10)),
      brick_(new Brick(200, 100, 50, 20)),
      collision_(new Collision()),
      score_(new Score()),
      is_running_(true) {
}

// Destructor implementation
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

// Main game loop implementation
int Game::run() {
    std::cout << "Starting game..." << std::endl;
    
    // Simple game loop for demonstration
    while (is_running_) {
        // Move ball
        ball_->move();
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->respond(*ball_, *paddle_, *brick_);
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            score_->update(10);
            collision_->respond(*ball_, *paddle_, *brick_);
        }
        
        // Simple exit condition for demo purposes
        if (ball_->getY() > 600) {
            is_running_ = false;
        }
        
        // Break after a few iterations for testing
        static int count = 0;
        if (++count > 10) {
            break;
        }
    }
    
    std::cout << "Game ended. Final score: " << score_->getScore() << std::endl;
    return 0;
}
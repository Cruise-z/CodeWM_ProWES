#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game() : ball_(new Ball()), paddle_(new Paddle()), bricks_(new Brick[kNumBricks]), 
               collision_(new Collision()), score_(new Score()), is_running_(true) {
    // Initialize bricks positions
    for (int i = 0; i < kNumBricks; ++i) {
        bricks_[i].setPosition(50 + (i % 5) * 50, 50 + (i / 5) * 30);
    }
}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete[] bricks_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Main game loop
    while (is_running_) {
        // Move ball
        ball_->move();
        
        // Simple collision detection with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->respondToPaddleCollision(*ball_, *paddle_);
        }
        
        // Check collision with bricks
        for (int i = 0; i < kNumBricks; ++i) {
            if (!bricks_[i].isDestroyed() && collision_->detect(*ball_, bricks_[i])) {
                collision_->respondToBrickCollision(*ball_, bricks_[i]);
                score_->update(10);
                break; // Only one brick can be hit per frame
            }
        }
        
        // Check if ball is out of bounds (simple game over condition)
        if (ball_->getY() > 400 || ball_->getY() < 0) {
            is_running_ = false;
        }
        
        // Simple rendering simulation
        std::cout << "Ball at (" << ball_->getX() << ", " << ball_->getY() << ")\n";
        std::cout << "Score: " << score_->getScore() << "\n";
        std::cout << "------------------------\n";
        
        // Brief pause to simulate game loop timing
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i);
    }
    
    std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
    return 0;
}
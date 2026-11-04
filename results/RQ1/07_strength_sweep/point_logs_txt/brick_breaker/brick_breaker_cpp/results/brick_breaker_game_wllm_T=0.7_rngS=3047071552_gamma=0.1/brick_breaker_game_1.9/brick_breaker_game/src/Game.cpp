#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() 
    : ball_(new Ball()),
      paddle_(new Paddle()),
      bricks_(new Brick[kNumBricks]),
      collision_(new Collision()),
      score_(new Score()),
      is_running_(true) {
    // Initialize bricks positions
    for (int i = 0; i < kNumBricks; ++i) {
        bricks_[i].setPosition(50 + (i % 5) * 100, 50 + (i / 5) * 50);
        bricks_[i].setWidth(80);
        bricks_[i].setHeight(30);
    }
    
    // Initialize paddle position
    paddle_->setPosition(400, 550);
    paddle_->setWidth(100);
    paddle_->setHeight(20);
    
    // Initialize ball position and velocity
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, -2.0f);
}

// Destructor implementation
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete[] bricks_;
    delete collision_;
    delete score_;
}

// Main game loop implementation
int Game::run() {
    std::cout << "Starting Pong game..." << std::endl;
    
    // Simple game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    while (is_running_) {
        // Move ball
        ball_->move();
        
        // Check collisions
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            // Reverse ball direction on wall collision
            if (ball_->getX() <= 0 || ball_->getX() >= 800) {
                ball_->reverseDX();
            }
            if (ball_->getY() <= 0) {
                ball_->reverseDY();
            }
            // Game over condition if ball hits bottom
            if (ball_->getY() >= 600) {
                is_running_ = false;
                std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
                break;
            }
        }
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseDY(); // Reverse vertical direction on paddle hit
            // Add some horizontal speed increase on paddle hit
            if (ball_->getDX() > 0) {
                ball_->setVelocity(ball_->getDX() + 0.1f, ball_->getDY());
            } else {
                ball_->setVelocity(ball_->getDX() - 0.1f, ball_->getDY());
            }
        }
        
        // Check collision with bricks
        for (int i = 0; i < kNumBricks; ++i) {
            if (!bricks_[i].isDestroyed() && collision_->detect(*ball_, bricks_[i])) {
                bricks_[i].destroy();
                ball_->reverseDY();
                score_->update(10);
                break;
            }
        }
        
        // Simple delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game ended." << std::endl;
    return 0;
}
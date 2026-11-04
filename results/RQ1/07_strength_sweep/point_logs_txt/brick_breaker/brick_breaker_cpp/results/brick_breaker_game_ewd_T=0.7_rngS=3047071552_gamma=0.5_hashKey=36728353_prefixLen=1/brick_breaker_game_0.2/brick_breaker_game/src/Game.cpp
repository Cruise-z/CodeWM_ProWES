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
      bricks_(new Brick[5]),  // Creating 5 bricks for simplicity
      collision_(new Collision()),
      score_(new Score()) {
    // Initialize game components
    ball_->setPosition(400, 300);  // Center the ball
    paddle_->setPosition(50, 250); // Position paddle on the left side
    
    // Initialize bricks
    for (int i = 0; i < 5; ++i) {
        bricks_[i].setPosition(600, 100 + i * 50);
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
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_->move();
        
        // Check collisions
        if (collision_->detectWallCollision(*ball_, 600)) {
            ball_->reverseVelocityY();
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVelocityX();
        }
        
        // Check brick collisions
        for (int j = 0; j < 5; ++j) {
            if (!bricks_[j].isDestroyed() && collision_->detect(*ball_, bricks_[j])) {
                bricks_[j].destroy();
                ball_->reverseVelocityY();
                score_->update(10);
                break;
            }
        }
        
        // Print game state
        std::cout << "Ball position: (" << ball_->getX() << ", " << ball_->getY() << ")" << std::endl;
        std::cout << "Score: " << score_->getPoints() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->getPoints() << std::endl;
    return 0;
}
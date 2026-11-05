#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(new Ball()), 
               paddle_(new Paddle()), 
               bricks_(new Brick[kNumBricks]), 
               collision_(new Collision()), 
               score_(new Score()), 
               is_running_(true) {
    // Initialize bricks with positions
    for (int i = 0; i < kNumBricks; ++i) {
        bricks_[i].setPosition(50 + (i % 5) * 100, 50 + (i / 5) * 30);
        bricks_[i].setWidth(80);
        bricks_[i].setHeight(20);
    }
    
    // Initialize paddle position
    paddle_->setPosition(400, 550);
    paddle_->setWidth(100);
    paddle_->setHeight(10);
    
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

// Run method implementation
int Game::run() {
    while (is_running_) {
        // Move the ball
        ball_->move();
        
        // Move the paddle (in a real implementation, this would be controlled by input)
        // For now, we'll just simulate some movement
        paddle_->move(-1.0f);  // Move paddle upward
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball's vertical direction on paddle hit
            ball_->reverseDY();
        }
        
        // Check brick collisions
        for (int i = 0; i < kNumBricks; ++i) {
            if (!bricks_[i].isDestroyed() && collision_->detect(*ball_, bricks_[i])) {
                // Destroy brick and reverse ball's vertical direction
                bricks_[i].destroy();
                ball_->reverseDY();
                
                // Update score
                score_->update(10);
                break;  // Only process one collision per frame
            }
        }
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            // Reverse ball's horizontal direction on side wall collision
            ball_->reverseDX();
        }
        
        // Simple game over condition (ball goes below paddle)
        if (ball_->getY() > 600) {
            is_running_ = false;
        }
        
        // Break the loop for this simple implementation
        // In a real game, this would run continuously in a proper game loop
        break;
    }
    
    std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
    return 0;
}
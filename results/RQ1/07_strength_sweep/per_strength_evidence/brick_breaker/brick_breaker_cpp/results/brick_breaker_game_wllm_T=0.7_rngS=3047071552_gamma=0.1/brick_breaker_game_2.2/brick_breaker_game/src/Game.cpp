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
               is_running_(false) {
    // Initialize bricks positions
    const float brick_width = 80.0f;
    const float brick_height = 20.0f;
    const float start_x = 50.0f;
    const float start_y = 50.0f;
    const float spacing_x = 10.0f;
    
    for (int i = 0; i < kNumBricks; ++i) {
        float x = start_x + (i % 5) * (brick_width + spacing_x);
        float y = start_y + (i / 5) * (brick_height + 10.0f);
        bricks_[i].setPosition(x, y);
        bricks_[i].setWidth(brick_width);
        bricks_[i].setHeight(brick_height);
    }
    
    // Initialize paddle position
    paddle_->setPosition(400.0f, 550.0f);
    paddle_->setWidth(100.0f);
    paddle_->setHeight(10.0f);
    
    // Initialize ball position and velocity
    ball_->setPosition(400.0f, 300.0f);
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
    is_running_ = true;
    
    while (is_running_) {
        // Move the ball
        ball_->move();
        
        // Move the paddle (in a real implementation, this would be controlled by input)
        // For testing purposes, we'll just move it slightly
        paddle_->move(-1.0f);
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_, 800.0f, 600.0f)) {
            // Handle wall collision
            if (ball_->getX() <= 0 || ball_->getX() >= 800.0f) {
                ball_->reverseDX();
            }
            if (ball_->getY() <= 0) {
                ball_->reverseDY();
            }
            // Game over condition if ball goes below screen
            if (ball_->getY() >= 600.0f) {
                is_running_ = false;
                break;
            }
        }
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseDY();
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
        
        // Simple game loop delay (in a real implementation, this would be more sophisticated)
        // For testing, we'll just simulate a few iterations
        static int counter = 0;
        counter++;
        if (counter > 100) {
            is_running_ = false;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
    return 0;
}
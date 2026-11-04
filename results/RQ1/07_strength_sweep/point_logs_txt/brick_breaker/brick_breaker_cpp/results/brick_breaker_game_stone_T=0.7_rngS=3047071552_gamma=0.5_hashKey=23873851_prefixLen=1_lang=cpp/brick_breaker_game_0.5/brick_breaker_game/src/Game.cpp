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
    // Initialize bricks positions
    const float kBrickWidth = 50.0f;
    const float kBrickHeight = 20.0f;
    const float kStartX = 50.0f;
    const float kStartY = 50.0f;
    
    for (int i = 0; i < kNumBricks; ++i) {
        float x = kStartX + (i % 5) * (kBrickWidth + 10.0f);
        float y = kStartY + (i / 5) * (kBrickHeight + 10.0f);
        bricks_[i] = Brick(x, y);
    }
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
    // In a real implementation, this would contain the actual game loop
    // with input handling, update logic, rendering, etc.
    
    // For now, just simulate a basic game execution
    std::cout << "Starting Pong game..." << std::endl;
    
    // Simulate some game actions
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, -2.0f);
    
    paddle_->setPosition(400, 550);
    
    // Simple collision check
    if (collision_->detectWallCollision(*ball_)) {
        ball_->reverseVelocityY();
    }
    
    // Check collision with paddle
    if (collision_->detect(*ball_, *paddle_)) {
        ball_->reverseVelocityY();
    }
    
    // Check collision with bricks
    for (int i = 0; i < kNumBricks; ++i) {
        if (!bricks_[i].isDestroyed() && 
            collision_->detect(*ball_, bricks_[i])) {
            bricks_[i].destroy();
            ball_->reverseVelocityY();
            score_->update(10);
            break;
        }
    }
    
    std::cout << "Current score: " << score_->getScore() << std::endl;
    std::cout << "Game ended." << std::endl;
    
    return 0;
}
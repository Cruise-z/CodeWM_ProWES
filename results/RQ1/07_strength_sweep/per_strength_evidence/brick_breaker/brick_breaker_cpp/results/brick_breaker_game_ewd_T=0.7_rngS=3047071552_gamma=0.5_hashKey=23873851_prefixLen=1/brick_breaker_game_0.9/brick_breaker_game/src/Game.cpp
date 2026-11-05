#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() 
    : ball_(new Ball(50.0f, 50.0f, 2.0f, 2.0f)),
      paddle_(new Paddle(50.0f, 90.0f, 100.0f, 10.0f)),
      brick_(new Brick(50.0f, 50.0f, 50.0f, 20.0f)),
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

// Run method implementation
int Game::run() {
    // Main game loop
    while (is_running_) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball's vertical direction on paddle hit
            ball_->setDY(-ball_->getDY());
            
            // Update score
            score_->update(10);
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            // Destroy brick
            brick_->destroy();
            
            // Reverse ball's vertical direction on brick hit
            ball_->setDY(-ball_->getDY());
            
            // Update score
            score_->update(50);
        }
        
        // Simple boundary checking - reverse horizontal direction if ball hits walls
        if (ball_->getX() <= 0 || ball_->getX() >= 100) {
            ball_->setDX(-ball_->getDX());
        }
        
        // Simple boundary checking - reverse vertical direction if ball hits top
        if (ball_->getY() <= 0) {
            ball_->setDY(-ball_->getDY());
        }
        
        // End game if ball falls below paddle
        if (ball_->getY() > 100) {
            is_running_ = false;
        }
        
        // Break loop for demonstration purposes
        // In a real implementation, this would be replaced with actual game loop timing
        break;
    }
    
    // Print final score
    std::cout << "Final Score: " << score_->getScore() << std::endl;
    
    return 0;
}
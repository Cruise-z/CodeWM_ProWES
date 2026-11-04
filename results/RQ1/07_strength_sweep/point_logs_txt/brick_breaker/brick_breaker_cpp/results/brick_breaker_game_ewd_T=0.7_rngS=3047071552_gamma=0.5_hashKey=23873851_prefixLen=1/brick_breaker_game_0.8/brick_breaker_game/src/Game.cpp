#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() 
    : ball_(new Ball(100, 100, 2, 2)),
      paddle_(new Paddle(100, 200)),
      brick_(new Brick(150, 150)),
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
            ball_->setDy(-ball_->getDy());
            // Update score
            score_->update(10);
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            // Destroy the brick
            brick_->destroy();
            // Reverse ball's vertical direction on brick hit
            ball_->setDy(-ball_->getDy());
            // Update score
            score_->update(50);
        }
        
        // Simple boundary checking - reverse horizontal direction if ball hits walls
        if (ball_->getX() <= 0 || ball_->getX() >= 200) {
            ball_->setDx(-ball_->getDx());
        }
        
        // Simple boundary checking - reverse vertical direction if ball hits ceiling
        if (ball_->getY() <= 0) {
            ball_->setDy(-ball_->getDy());
        }
        
        // Game over condition - if ball falls below paddle
        if (ball_->getY() > 250) {
            is_running_ = false;
        }
        
        // Break the loop for this simple implementation
        break;
    }
    
    // Print final score
    std::cout << "Final Score: " << score_->getScore() << std::endl;
    
    return 0;
}
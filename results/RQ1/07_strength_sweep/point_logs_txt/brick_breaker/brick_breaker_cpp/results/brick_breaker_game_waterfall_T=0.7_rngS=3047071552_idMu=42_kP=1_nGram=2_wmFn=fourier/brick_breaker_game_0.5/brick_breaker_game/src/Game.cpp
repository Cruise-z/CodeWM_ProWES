#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(new Ball()), paddle_(new Paddle()), brick_(new Brick()),
               collision_(new Collision()), score_(new Score()) {}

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
    // Initialize game components
    ball_->setPosition(400, 300);  // Center the ball
    ball_->setVelocity(2.0f, 2.0f);  // Set initial velocity
    
    paddle_->setPosition(50, 270);  // Position paddle on the left side
    
    brick_->setPosition(300, 100);  // Position brick
    
    // Game loop
    bool running = true;
    while (running) {
        // Move game entities
        ball_->move();
        paddle_->moveUp(); // Simple movement for demo purposes
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_, 600)) {  // Assuming window height is 600
            ball_->reverseY();
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseX();
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            score_->update();
            ball_->reverseY();
        }
        
        // Simple exit condition for demonstration
        if (score_->getScore() >= 10) {
            running = false;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
    return 0;
}
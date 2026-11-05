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
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {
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
    // Initialize game state
    ball_->setPosition(400, 300);  // Center the ball
    ball_->setVelocity(2.0f, 2.0f); // Set initial velocity
    
    paddle_->setPosition(50, 250);  // Position paddle on left side
    paddle_->setVelocityY(5.0f);    // Set paddle speed
    
    brick_->setPosition(300, 100);  // Position brick
    brick_->destroy();              // Initially destroy the brick
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {  // Run for 100 iterations
        // Move ball
        ball_->move();
        
        // Move paddle (simple AI - move up and down)
        if (i % 20 < 10) {
            paddle_->moveUp();
        } else {
            paddle_->moveDown();
        }
        
        // Check collisions
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVelocityX();  // Reverse horizontal velocity on paddle hit
            score_->update(10);         // Add points for paddle hit
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();          // Destroy brick on collision
            score_->update(50);         // Add more points for brick hit
        }
        
        // Wall collision detection
        if (collision_->detectWallCollision(*ball_, 600)) {
            ball_->reverseVelocityY();  // Reverse vertical velocity on wall hit
        }
    }
    
    // Print final score
    std::cout << "Final Score: " << score_->getPoints() << std::endl;
    
    return 0;
}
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
      brick_(new Brick(100.0f, 100.0f)),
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
    ball_->setPosition(400.0f, 300.0f);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(350.0f);
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_->move();
        
        // Check collisions
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float newDy = -ball_->getDy();
            ball_->setVelocity(ball_->getDx(), newDy);
            
            // Update score
            score_->update(10);
        }
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 800.0f, 600.0f)) {
            // Reverse horizontal velocity on side wall collision
            float newDx = -ball_->getDx();
            ball_->setVelocity(newDx, ball_->getDy());
        }
        
        // Simulate brick destruction after some time
        if (i > 5) {
            brick_->destroy();
        }
        
        // Print current state for debugging
        std::cout << "Ball position: (" << ball_->getX() << ", " << ball_->getY() << ")\n";
        std::cout << "Score: " << score_->getPoints() << "\n";
        std::cout << "Brick destroyed: " << (brick_->isDestroyed() ? "yes" : "no") << "\n\n";
    }
    
    return 0;
}
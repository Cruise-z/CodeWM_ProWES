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
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {
}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Initialize game components
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, 2.0f);
    paddle_->setPosition(50, 250);
    brick_->setPosition(300, 100);
    
    // Main game loop
    bool running = true;
    while (running) {
        // Handle user input (simplified for this example)
        // In a real implementation, this would check for keyboard input
        
        // Update ball position
        ball_->move();
        
        // Update paddle position (simplified for this example)
        // In a real implementation, this would respond to user input
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseYVelocity();
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            ball_->reverseYVelocity();
            score_->update(10);
        }
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 600)) {
            ball_->reverseYVelocity();
        }
        
        // Simple game over condition (simplified)
        if (ball_->getY() > 600) {
            running = false;
        }
        
        // In a real implementation, this would handle rendering
        // For now, just print some debug info
        std::cout << "Ball position: (" << ball_->getX() << ", " << ball_->getY() << ")\n";
        std::cout << "Score: " << score_->getPoints() << "\n";
        std::cout << "Brick destroyed: " << (brick_->isDestroyed() ? "Yes" : "No") << "\n";
        std::cout << "---\n";
        
        // Break after a few iterations for this example
        static int iterations = 0;
        if (++iterations > 10) {
            running = false;
        }
    }
    
    std::cout << "Game Over! Final score: " << score_->getPoints() << std::endl;
    return 0;
}
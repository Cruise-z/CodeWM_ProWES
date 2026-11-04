#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(new Ball()), paddle_(new Paddle()), brick_(new Brick()), collision_(new Collision()), score_(new Score()) {
    // Initialize game components with default values
    ball_->setPosition(400, 300);  // Center position
    ball_->setVelocity(2.0f, -2.0f);  // Initial velocity
    
    paddle_->setPosition(50, 250);  // Left side, center vertically
    
    brick_->setPosition(300, 100);  // Somewhere on the screen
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
void Game::run() {
    std::cout << "Starting Pong game..." << std::endl;
    
    // Simple game loop - in a real implementation this would be more complex
    // with proper timing and input handling
    for (int i = 0; i < 10; ++i) {  // Simulate 10 game steps
        // Move the ball
        ball_->move();
        
        // Check collisions
        if (collision_->detectBallPaddle(*ball_, *paddle_)) {
            collision_->handleBallPaddleCollision(*ball_, *paddle_);
        }
        
        if (collision_->detectBallBrick(*ball_, *brick_)) {
            collision_->handleBallBrickCollision(*ball_, *brick_);
            score_->update();
        }
        
        // Check screen boundaries
        if (collision_->detectScreenBoundaries(*ball_, 800, 600)) {
            collision_->handleScreenBoundaryCollision(*ball_, 800, 600);
        }
        
        // Display current state (for demonstration purposes)
        std::cout << "Ball at (" << ball_->getX() << ", " << ball_->getY() 
                  << "), Score: " << score_->getScore() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->getScore() << std::endl;
}
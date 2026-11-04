#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(new Ball()), paddle_(new Paddle()), brick_(new Brick()), 
               collision_(new Collision()), score_(new Score()) {
    // Initialize game entities with default values
    ball_->setPosition(400, 300);  // Center of screen
    ball_->setVelocity(2.0f, -2.0f);  // Moving diagonally
    
    paddle_->setPosition(350, 550);  // Bottom center
    paddle_->setSize(100, 20);  // Standard paddle size
    
    brick_->setPosition(375, 100);  // Top center
    brick_->setSize(50, 20);  // Standard brick size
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
    // Game loop
    while (true) {
        // Move game entities
        ball_->move();
        paddle_->moveRight(); // Example movement, in real game would be controlled by input
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseYVelocity(); // Bounce off paddle
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy(); // Destroy brick on collision
            score_->update(10); // Update score
            ball_->reverseYVelocity(); // Bounce off brick
        }
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            // Simple wall bounce logic
            if (ball_->getX() <= 0 || ball_->getX() >= 800) {
                ball_->reverseXVelocity();
            }
            if (ball_->getY() <= 0) {
                ball_->reverseYVelocity();
            }
        }
        
        // Check win condition (all bricks destroyed)
        if (brick_->isDestroyed()) {
            std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
            break;
        }
        
        // In a real implementation, this would be replaced with actual rendering
        // and input handling logic
        break; // For this test, we'll just run once
    }
    
    return 0;
}
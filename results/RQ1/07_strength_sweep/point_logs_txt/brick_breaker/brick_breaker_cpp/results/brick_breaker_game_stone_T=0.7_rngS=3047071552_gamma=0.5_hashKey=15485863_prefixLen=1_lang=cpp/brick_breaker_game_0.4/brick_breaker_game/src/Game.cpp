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
    // Initialize game objects with default values
    ball_->setPosition(400, 300);  // Center of screen
    ball_->setVelocity(2.0f, -2.0f);  // Moving diagonally
    
    paddle_->setPosition(350, 550);  // Bottom center of screen
    paddle_->setSize(100, 20);
    
    brick_->setPosition(375, 100);  // Top center of screen
    brick_->setSize(50, 20);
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
    // Simple game loop for demonstration
    // In a real implementation, this would involve:
    // 1. Input handling
    // 2. Updating game state
    // 3. Rendering
    // 4. Checking win/lose conditions
    
    // For now, we'll simulate a basic interaction
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Simulate some game actions
    ball_->move();
    
    // Check for collisions
    if (collision_->detect(*ball_, *paddle_)) {
        ball_->reverseYVelocity();
        score_->update(10);
    }
    
    if (collision_->detect(*ball_, *brick_)) {
        brick_->destroy();
        ball_->reverseYVelocity();
        score_->update(50);
    }
    
    // Check wall collisions
    if (collision_->detectWallCollision(*ball_, 800, 600)) {
        if (ball_->getX() <= 0 || ball_->getX() >= 800) {
            ball_->reverseXVelocity();
        }
        if (ball_->getY() <= 0) {
            ball_->reverseYVelocity();
        }
    }
    
    std::cout << "Current score: " << score_->getPoints() << std::endl;
    std::cout << "Game ended." << std::endl;
    
    return 0;
}
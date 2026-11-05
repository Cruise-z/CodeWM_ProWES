#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game() 
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick(100.0f, 100.0f)),
      collision_(new Collision()),
      score_(new Score()) {
}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game loop that updates game state,
 * handles collisions, and manages the overall game flow.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Initialize game state
    ball_->setPosition(400.0f, 300.0f);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(350.0f);
    
    // Game loop
    bool running = true;
    while (running) {
        // Handle input (simplified for this example)
        // In a real implementation, this would check for keyboard input
        
        // Update game state
        ball_->move();
        
        // Check collisions
        if (collision_->detectWallCollision(*ball_, 800.0f, 600.0f)) {
            // Handle wall collision
            if (ball_->getX() <= 0 || ball_->getX() >= 800) {
                ball_->reverseDX();
            }
            if (ball_->getY() <= 0) {
                ball_->reverseDY();
            }
            // Game over condition (ball hits bottom)
            if (ball_->getY() >= 600) {
                running = false;
            }
        }
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseDY();
            // Add some randomness to bounce angle
            if (ball_->getDX() > 0) {
                ball_->setVelocity(ball_->getDX() + 0.1f, -ball_->getDY());
            } else {
                ball_->setVelocity(ball_->getDX() - 0.1f, -ball_->getDY());
            }
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            ball_->reverseDY();
            brick_->destroy();
            score_->update(10);
        }
        
        // Simple rendering (print positions for demonstration)
        std::cout << "Ball Position: (" << ball_->getX() << ", " << ball_->getY() << ")\n";
        std::cout << "Paddle Position: (" << paddle_->getX() << ")\n";
        std::cout << "Brick Status: " << (brick_->isDestroyed() ? "Destroyed" : "Active") << "\n";
        std::cout << "Score: " << score_->getPoints() << "\n";
        std::cout << "------------------------\n";
        
        // Small delay to simulate game loop timing
        // In a real implementation, this would use proper timing mechanisms
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
    return 0;
}
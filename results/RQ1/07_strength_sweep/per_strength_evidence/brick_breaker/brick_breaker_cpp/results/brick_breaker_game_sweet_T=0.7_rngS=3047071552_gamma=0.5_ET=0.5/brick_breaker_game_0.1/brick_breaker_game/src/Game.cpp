#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball_.setPosition(0.0f, 0.0f);
    paddle_.setPosition(0.0f, 0.0f);
    brick_.setPosition(0.0f, 0.0f);
    
    // Set initial directions
    ball_.setDirection(1.0f, 1.0f);
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_.move();
        
        // Move paddle (simple test movement)
        if (i % 2 == 0) {
            paddle_.moveRight();
        } else {
            paddle_.moveLeft();
        }
        
        // Check collisions
        if (Collision::detect(ball_, paddle_)) {
            // Reverse ball direction when colliding with paddle
            float current_dx = ball_.getX() - 0.5f;
            float current_dy = ball_.getY() - 0.5f;
            ball_.setDirection(-current_dx, -current_dy);
        }
        
        // Check collision with brick
        if (Collision::detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(10);
        }
        
        // Print current state for debugging
        std::cout << "Ball position: (" << ball_.getX() << ", " << ball_.getY() << ")\n";
        std::cout << "Paddle position: (" << paddle_.getX() << ", " << paddle_.getY() << ")\n";
        std::cout << "Brick alive: " << (brick_.isAlive() ? "true" : "false") << "\n";
        std::cout << "Score: " << score_.getPoints() << "\n\n";
    }
}
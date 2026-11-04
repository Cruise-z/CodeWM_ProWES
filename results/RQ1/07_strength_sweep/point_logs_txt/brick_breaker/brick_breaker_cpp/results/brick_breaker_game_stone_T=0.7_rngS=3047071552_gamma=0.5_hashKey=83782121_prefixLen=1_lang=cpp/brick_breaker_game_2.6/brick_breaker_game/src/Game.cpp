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

// Game loop implementation
void Game::run() {
    std::cout << "Starting Pong game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (Collision::detect(ball_, paddle_)) {
            // Simple bounce logic - reverse ball direction
            // In a real game, this would be more sophisticated
            ball_.setX(ball_.getX() - 10); // Move back slightly
            ball_.setY(ball_.getY() - 10); // Move back slightly
        }
        
        if (Collision::detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
            
            // Reset ball position after hit
            ball_.setX(100);
            ball_.setY(100);
        }
        
        // Simple game exit condition - for demo purposes
        if (!brick_.isAlive()) {
            std::cout << "Game over! Final score: " << score_.getPoints() << std::endl;
            break;
        }
    }
}
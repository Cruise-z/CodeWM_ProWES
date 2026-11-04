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

// Game run method implementation
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Check for collisions
        if (Collision::detect(ball_, paddle_)) {
            // Simple bounce logic - reverse ball direction
            // In a real game, this would be more sophisticated
            // For simplicity, we'll just change the direction
            // This is a placeholder for actual game logic
        }
        
        // Check if ball hits brick
        if (Collision::detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(10); // Award points for destroying brick
        }
        
        // Check if ball goes out of bounds (simple end condition)
        if (ball_.getY() > 500 || ball_.getY() < 0) {
            // Reset ball position or end game
            ball_.setX(400);
            ball_.setY(300);
        }
        
        // Break condition for demo purposes
        // In a full game, this would be replaced with proper game state logic
        break;
    }
    
    std::cout << "Game ended. Final score: " << score_.getPoints() << std::endl;
}
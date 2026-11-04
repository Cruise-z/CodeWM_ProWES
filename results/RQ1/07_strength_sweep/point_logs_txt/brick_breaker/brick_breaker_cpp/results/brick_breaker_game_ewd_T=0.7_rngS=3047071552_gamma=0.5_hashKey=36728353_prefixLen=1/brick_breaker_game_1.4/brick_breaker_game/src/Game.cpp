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

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball_.reset();
    paddle_.reset();
    brick_.reset();
    score_.update(0);
    
    // Simple game loop - in a real implementation this would be more complex
    // For now just demonstrate the interaction between components
    std::cout << "Game started" << std::endl;
    
    // Simulate a few game steps
    for (int i = 0; i < 5; ++i) {
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Handle paddle collision
            std::cout << "Ball hit paddle!" << std::endl;
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Handle brick collision
            brick_.destroy();
            score_.update(10);
            std::cout << "Brick destroyed! Score: " << score_.getScore() << std::endl;
        }
    }
    
    std::cout << "Game ended" << std::endl;
}
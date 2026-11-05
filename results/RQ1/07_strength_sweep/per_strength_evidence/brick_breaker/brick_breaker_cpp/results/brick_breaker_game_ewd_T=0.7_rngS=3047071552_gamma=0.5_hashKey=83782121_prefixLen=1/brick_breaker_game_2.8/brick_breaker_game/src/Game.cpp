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
    
    // Example game loop - in a real implementation this would be more complex
    // and handle input, rendering, etc.
    for (int i = 0; i < 5; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (Collision::detect(ball_, paddle_)) {
            // Handle paddle collision
            std::cout << "Ball hit paddle!" << std::endl;
        }
        
        if (Collision::detect(ball_, brick_)) {
            // Handle brick collision
            brick_.destroy();
            score_.update(10);
            std::cout << "Ball hit brick! Score: " << score_.getPoints() << std::endl;
        }
    }
    
    std::cout << "Game ended. Final score: " << score_.getPoints() << std::endl;
}
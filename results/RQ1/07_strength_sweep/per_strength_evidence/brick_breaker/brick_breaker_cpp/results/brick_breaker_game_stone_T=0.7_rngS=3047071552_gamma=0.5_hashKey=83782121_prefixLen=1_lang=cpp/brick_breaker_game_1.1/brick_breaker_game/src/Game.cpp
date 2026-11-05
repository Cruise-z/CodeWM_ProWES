#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

void Game::run() {
    std::cout << "Starting Pong game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Move paddle (in a real game this would be controlled by input)
        paddle_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Handle paddle collision
            std::cout << "Ball hit paddle!" << std::endl;
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Handle brick collision
            brick_.destroy();
            score_.update(10);
            std::cout << "Ball hit brick! Score: " << score_.getScore() << std::endl;
        }
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with proper game state management
        break;
    }
    
    std::cout << "Game ended. Final score: " << score_.getScore() << std::endl;
}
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
    // Simple game loop for demonstration purposes
    // In a real implementation, this would contain the actual game logic
    std::cout << "Game started" << std::endl;
    
    // Example of using the components
    ball_.move();
    paddle_.moveRight();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
        score_.update(10);
    }
    
    std::cout << "Current score: " << score_.getPoints() << std::endl;
    std::cout << "Game ended" << std::endl;
}
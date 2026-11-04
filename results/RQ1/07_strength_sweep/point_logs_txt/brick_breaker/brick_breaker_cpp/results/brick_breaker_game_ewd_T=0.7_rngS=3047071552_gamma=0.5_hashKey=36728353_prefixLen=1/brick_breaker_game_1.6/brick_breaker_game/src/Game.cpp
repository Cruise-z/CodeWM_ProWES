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
    // Initialize game state
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Main game loop - simplified for this example
    // In a real implementation, this would contain the actual game logic loop
    // with input handling, updating, rendering, etc.
    
    // For now, just demonstrate that the components work together
    ball_.move();
    paddle_.moveRight();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
        std::cout << "Ball hit paddle!" << std::endl;
        score_.update(10);
    }
    
    if (collision_.detect(ball_, brick_)) {
        std::cout << "Ball hit brick!" << std::endl;
        brick_.destroy();
        score_.update(20);
    }
    
    std::cout << "Current score: " << score_.getScore() << std::endl;
    std::cout << "Game ended." << std::endl;
}
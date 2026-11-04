#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

Game::~Game() = default;

void Game::run() {
    // Simple game loop for demonstration purposes
    // In a real implementation, this would handle input, update game state,
    // and render the game
    
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Example game logic
    ball_.move();
    paddle_.move(10);
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
        // Handle paddle collision
        std::cout << "Ball hit paddle!" << std::endl;
    }
    
    if (collision_.detect(ball_, brick_)) {
        // Handle brick collision
        brick_.destroy();
        score_.update(10);
        std::cout << "Brick destroyed! Score: " << score_.getPoints() << std::endl;
    }
    
    std::cout << "Game running..." << std::endl;
}
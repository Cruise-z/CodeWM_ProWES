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
    // In a real implementation, this would contain the main game loop
    // For now, we'll just print a message to indicate the game is running
    std::cout << "Game is running..." << std::endl;
    
    // Example of how the game might interact with its components:
    // ball_.move();
    // paddle_.moveLeft(); // or moveRight()
    // if (collision_.detect(ball_, paddle_)) {
    //     // Handle collision
    // }
    // if (collision_.detect(ball_, brick_)) {
    //     brick_.destroy();
    //     score_.update(10);
    // }
}
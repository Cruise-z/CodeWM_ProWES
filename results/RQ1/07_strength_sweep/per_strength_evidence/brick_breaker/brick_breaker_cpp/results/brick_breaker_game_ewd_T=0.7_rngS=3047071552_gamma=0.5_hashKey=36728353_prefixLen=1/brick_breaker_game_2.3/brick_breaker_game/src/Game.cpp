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
    // Basic game loop - in a real implementation this would have proper game logic
    std::cout << "Game started" << std::endl;
    
    // Simulate some game actions
    ball_.move();
    paddle_.moveRight();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
        std::cout << "Ball hit paddle!" << std::endl;
    }
    
    if (collision_.detect(ball_, brick_)) {
        std::cout << "Ball hit brick!" << std::endl;
        brick_.destroy();
        score_.update(10);
    }
    
    std::cout << "Current score: " << score_.getPoints() << std::endl;
    std::cout << "Game ended" << std::endl;
}
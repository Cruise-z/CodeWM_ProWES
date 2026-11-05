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
    // Simple game loop for demonstration
    std::cout << "Starting game..." << std::endl;
    
    // Move ball and paddle
    ball_.move();
    paddle_.move(10);
    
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
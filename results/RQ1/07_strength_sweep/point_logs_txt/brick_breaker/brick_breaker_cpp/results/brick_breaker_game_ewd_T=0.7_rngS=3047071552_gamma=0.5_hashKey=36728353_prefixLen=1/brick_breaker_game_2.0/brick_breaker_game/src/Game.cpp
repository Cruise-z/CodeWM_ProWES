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
    // In a real implementation, this would contain actual game logic and rendering
    
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Example of using the components
    ball_.move();
    paddle_.moveRight();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
        ball_.reverseY();
        score_.update(10);
    }
    
    if (collision_.detect(ball_, brick_)) {
        brick_.destroy();
        score_.update(20);
    }
    
    // Check wall collisions
    if (collision_.detectWallCollision(ball_)) {
        ball_.reverseX();
    }
    
    std::cout << "Game running... Current score: " << score_.getPoints() << std::endl;
}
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
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(370, 550);
    brick_.setPosition(300, 100);
    
    std::cout << "Game started!" << std::endl;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball and paddle
        ball_.move();
        paddle_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseYVelocity();
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.reverseYVelocity();
            score_.update(50);
        }
        
        // Check if ball is out of bounds
        if (ball_.getY() > 600 || ball_.getY() < 0) {
            ball_.reverseYVelocity();
        }
        
        if (ball_.getX() > 800 || ball_.getX() < 0) {
            ball_.reverseXVelocity();
        }
        
        // Print score for demonstration
        std::cout << "Score: " << score_.getScore() << std::endl;
    }
    
    std::cout << "Game ended! Final score: " << score_.getScore() << std::endl;
}
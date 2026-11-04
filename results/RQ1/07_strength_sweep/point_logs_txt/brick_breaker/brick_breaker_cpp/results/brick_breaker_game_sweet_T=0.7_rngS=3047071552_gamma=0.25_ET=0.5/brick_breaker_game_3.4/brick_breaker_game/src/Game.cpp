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
    brick_.setPosition(325, 100);
    
    std::cout << "Game started!" << std::endl;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.changeDirectionY();
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.changeDirectionY();
            score_.update(50);
        }
        
        // Simple boundary checking
        if (ball_.getX() <= 0 || ball_.getX() >= 800) {
            ball_.changeDirectionX();
        }
        
        if (ball_.getY() <= 0) {
            ball_.changeDirectionY();
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // Simple paddle movement (left/right)
        if (i % 2 == 0) {
            paddle_.moveRight();
        } else {
            paddle_.moveLeft();
        }
        
        // Print current score
        if (i % 10 == 0) {
            std::cout << "Score: " << score_.getPoints() << std::endl;
        }
    }
    
    std::cout << "Game ended." << std::endl;
}
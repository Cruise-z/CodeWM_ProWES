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

// Game loop implementation
void Game::run() {
    // Initialize game components
    ball_.setPosition(400, 300);
    ball_.setDirection(2, -2);
    paddle_.setPosition(350, 550);
    brick_.setPosition(200, 100);
    brick_.setDimensions(60, 20);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            int new_dx = ball_.getDirectionX();
            int new_dy = -ball_.getDirectionY();
            ball_.setDirection(new_dx, new_dy);
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            // Reverse ball direction when hitting brick
            int new_dx = ball_.getDirectionX();
            int new_dy = -ball_.getDirectionY();
            ball_.setDirection(new_dx, new_dy);
            // Update score
            score_.update(10);
        }
        
        // Check if ball hits bottom of screen (simple game over condition)
        if (ball_.getPositionY() > 600) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
    }
}
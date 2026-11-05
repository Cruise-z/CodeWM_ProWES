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
    ball_.updatePosition(400.0f, 300.0f);
    ball_.updateVelocity(2.0f, -2.0f);
    paddle_.updatePosition(350.0f, 550.0f);
    brick_.updatePosition(350.0f, 100.0f);
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Check collisions
        if (collision_.detectBallWalls(ball_, 800.0f, 600.0f)) {
            // Reverse ball direction when hitting walls
            ball_.updateVelocity(-ball_.getDX(), ball_.getDY());
        }
        
        if (collision_.detectBallPaddle(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.updateVelocity(ball_.getDX(), -ball_.getDY());
        }
        
        if (collision_.detectBallBrick(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
            
            // Reverse ball direction when hitting brick
            ball_.updateVelocity(ball_.getDX(), -ball_.getDY());
        }
        
        // Simple game over condition (ball goes below paddle)
        if (ball_.getY() > 600.0f) {
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            break;
        }
        
        // Break condition for demonstration purposes
        if (score_.getScore() >= 100) {
            std::cout << "You Win! Final Score: " << score_.getScore() << std::endl;
            break;
        }
    }
}
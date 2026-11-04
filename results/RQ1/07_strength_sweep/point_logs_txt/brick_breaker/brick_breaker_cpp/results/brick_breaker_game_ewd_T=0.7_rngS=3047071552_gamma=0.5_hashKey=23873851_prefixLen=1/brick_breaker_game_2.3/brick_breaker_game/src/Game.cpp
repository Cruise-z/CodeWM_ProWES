#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball),
      paddle_(paddle),
      brick_(brick),
      collision_(collision),
      score_(score) {}

// Game loop implementation
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Initialize game objects
    ball_.setX(400.0f);
    ball_.setY(300.0f);
    ball_.setDX(2.0f);
    ball_.setDY(2.0f);
    
    paddle_.setX(50.0f);
    paddle_.setY(250.0f);
    
    brick_.setX(700.0f);
    brick_.setY(200.0f);
    
    // Simple game loop
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_.move();
        
        // Move paddle (simple AI)
        paddle_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.setDX(-ball_.getDX());
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and increase score
            brick_.destroy();
            score_.update(50);
        }
        
        // Check wall collisions
        if (collision_.detectWallCollision(ball_)) {
            // Reverse vertical direction when hitting top/bottom walls
            ball_.setDY(-ball_.getDY());
        }
        
        // Display current state
        std::cout << "Ball position: (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
        std::cout << "Score: " << score_.getScore() << std::endl;
        std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "Yes" : "No") << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game Over! Final score: " << score_.getScore() << std::endl;
}
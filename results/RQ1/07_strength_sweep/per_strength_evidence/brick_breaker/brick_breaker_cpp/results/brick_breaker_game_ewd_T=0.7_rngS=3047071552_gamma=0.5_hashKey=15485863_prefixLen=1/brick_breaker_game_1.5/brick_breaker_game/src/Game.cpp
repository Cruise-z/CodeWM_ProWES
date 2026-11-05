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

// Destructor implementation
Game::~Game() = default;

// Game run method implementation
void Game::run() {
    // Initialize game components
    ball_.setPosition(400, 300);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.setVelocity(ball_.getDX(), -ball_.getDY());
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score when ball hits brick
            brick_.destroy();
            score_.update(10);
        }
        
        // Simple boundary checking for ball
        if (ball_.getX() <= 0 || ball_.getX() >= 800) {
            ball_.setVelocity(-ball_.getDX(), ball_.getDY());
        }
        if (ball_.getY() <= 0 || ball_.getY() >= 600) {
            ball_.setVelocity(ball_.getDX(), -ball_.getDY());
        }
        
        // Move paddle (simple AI for demonstration)
        if (i % 10 == 0) {
            paddle_.moveRight();
        } else if (i % 15 == 0) {
            paddle_.moveLeft();
        }
        
        // Print current score for demonstration
        std::cout << "Score: " << score_.getPoints() << std::endl;
    }
}
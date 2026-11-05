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

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction on paddle hit
            ball_.setVelocity(ball_.getDx(), -ball_.getDy());
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick on hit
            brick_.destroy();
            
            // Update score
            score_.update(10);
        }
        
        // Move the paddle (simple AI for demo purposes)
        if (ball_.getX() > paddle_.getX() + paddle_.getWidth() / 2) {
            paddle_.move(5);
        } else if (ball_.getX() < paddle_.getX() + paddle_.getWidth() / 2) {
            paddle_.move(-5);
        }
        
        // Print game state
        std::cout << "Ball at (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
        std::cout << "Paddle at (" << paddle_.getX() << ", " << paddle_.getY() << ")" << std::endl;
        std::cout << "Brick alive: " << (brick_.isAlive() ? "Yes" : "No") << std::endl;
        std::cout << "Score: " << score_.getPoints() << std::endl;
        std::cout << "---" << std::endl;
    }
}
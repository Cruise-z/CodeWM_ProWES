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
    std::cout << "Starting Pong game..." << std::endl;
    
    // Initialize game objects
    ball_.setX(400.0f);
    ball_.setY(300.0f);
    ball_.setDX(5.0f);
    ball_.setDY(-5.0f);
    
    paddle_.setX(350.0f);
    paddle_.setY(550.0f);
    
    brick_.setX(100.0f);
    brick_.setY(100.0f);
    brick_.setAlive(true);
    
    // Simple game simulation
    for (int i = 0; i < 5; ++i) {
        // Move ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction on paddle hit
            ball_.setDY(-ball_.getDY());
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(50);
        }
        
        // Move paddle (simulated)
        if (i % 2 == 0) {
            paddle_.moveLeft();
        } else {
            paddle_.moveRight();
        }
        
        // Print game state
        std::cout << "Ball position: (" << ball_.getX() << ", " << ball_.getY() << ")" << std::endl;
        std::cout << "Paddle position: (" << paddle_.getX() << ", " << paddle_.getY() << ")" << std::endl;
        std::cout << "Brick alive: " << (brick_.isAlive() ? "true" : "false") << std::endl;
        std::cout << "Score: " << score_.getPoints() << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_.getPoints() << std::endl;
}
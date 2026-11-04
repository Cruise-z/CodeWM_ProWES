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
    std::cout << "Starting Pong game..." << std::endl;
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_.move();
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            // This is a simplified version - in a real game you'd calculate bounce angle
            ball_.move(); // Call move again to simulate bounce
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
        }
        
        // Display current state (simplified)
        std::cout << "Ball at (" << ball_.get_x() << ", " << ball_.get_y() 
                  << "), Score: " << score_.get_points() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_.get_points() << std::endl;
}
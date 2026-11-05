#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Game constructor - initialize all game components
Game::Game() 
    : ball_(Ball{})
    , paddle_(Paddle{})
    , brick_(Brick{})
    , collision_(Collision{})
    , score_(Score{}) {
    // Initialize game state
    ball_.setPosition(400, 300);
    ball_.setVelocityX(2.0f);
    ball_.setVelocityY(2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(200, 100);
}

// Game destructor
Game::~Game() = default;

// Run the main game loop
void Game::run() {
    // Simple game loop for demonstration purposes
    // In a real implementation, this would include proper game logic,
    // input handling, rendering, etc.
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse vertical velocity on paddle hit
            float new_vy = -ball_.getVelocityY();
            ball_.setVelocityY(new_vy);
            
            // Update score
            score_.update();
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update();
        }
        
        // Print simple debug info
        std::cout << "Ball position: (" << ball_.getX() << ", " << ball_.getY() << ")\n";
        std::cout << "Score: " << score_.getScore() << "\n";
        std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "yes" : "no") << "\n\n";
    }
}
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
    // Simple game loop for demonstration purposes
    // In a real implementation, this would contain proper game logic and rendering
    
    // Initialize game objects
    ball_.setPosition(400, 300);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Simulate a few game steps
    for (int i = 0; i < 5; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Handle paddle collision
            std::cout << "Ball hit paddle!" << std::endl;
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Handle brick collision
            brick_.destroy();
            score_.update(10);
            std::cout << "Brick destroyed! Score: " << score_.getPoints() << std::endl;
        }
        
        // Move the paddle (example movement)
        if (i % 2 == 0) {
            paddle_.moveRight();
        } else {
            paddle_.moveLeft();
        }
    }
}
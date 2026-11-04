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
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (Collision::detect(ball_, paddle_)) {
            // Simple bounce off paddle
            ball_.setX(ball_.getX() + 10); // Adjust ball position slightly
        }
        
        if (Collision::detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
            break; // End game after brick destruction for this test
        }
        
        // Simple game exit condition
        if (ball_.getY() > 500) { // Assuming screen height is 500
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
    }
}
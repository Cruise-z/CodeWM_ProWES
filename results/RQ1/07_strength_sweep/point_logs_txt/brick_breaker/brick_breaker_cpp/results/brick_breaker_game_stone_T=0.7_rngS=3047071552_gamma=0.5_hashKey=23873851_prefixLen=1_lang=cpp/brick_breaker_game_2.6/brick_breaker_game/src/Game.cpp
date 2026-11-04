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
    // Initialize game state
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
            ball_.setVelocity(ball_.getDx(), -ball_.getDy());
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
        }
        
        // Move the paddle (simple AI for demo purposes)
        if (i % 10 == 0) {
            paddle_.moveRight();
        } else if (i % 15 == 0) {
            paddle_.moveLeft();
        }
    }
}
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
    // Initialize game objects
    ball_.updatePosition(400.0f, 300.0f);
    ball_.updateVelocity(2.0f, -2.0f);
    paddle_.updatePosition(350.0f, 550.0f);
    brick_.updatePosition(300.0f, 100.0f);
    
    // Main game loop
    for (int i = 0; i < 100; ++i) {  // Simulate 100 game ticks
        // Move ball
        ball_.move();
        
        // Move paddle (simulated input)
        if (i % 10 == 0) {
            paddle_.moveRight();
        }
        
        // Check collisions
        if (collision_.detectBallWalls(ball_, 800.0f, 600.0f)) {
            // Reverse ball direction on wall collision
            ball_.updateVelocity(-ball_.getDX(), ball_.getDY());
        }
        
        if (collision_.detectBallPaddle(ball_, paddle_)) {
            // Reverse ball direction on paddle collision
            ball_.updateVelocity(ball_.getDX(), -ball_.getDY());
        }
        
        if (collision_.detectBallBrick(ball_, brick_)) {
            // Destroy brick and update score on collision
            brick_.destroy();
            score_.update(10);
        }
        
        // Check if brick is destroyed
        if (brick_.isDestroyed()) {
            std::cout << "Brick destroyed! Score: " << score_.getScore() << std::endl;
            break;
        }
    }
}
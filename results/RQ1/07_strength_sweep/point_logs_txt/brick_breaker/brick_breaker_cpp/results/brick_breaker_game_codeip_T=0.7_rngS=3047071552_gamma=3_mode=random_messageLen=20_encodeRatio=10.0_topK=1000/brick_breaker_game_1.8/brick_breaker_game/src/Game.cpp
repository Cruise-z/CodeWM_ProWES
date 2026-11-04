#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

void Game::run() {
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.setDx(-ball_.getDx());
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score when ball hits it
            brick_.destroy();
            score_.update(10);
        }
        
        // Move the paddle (simple AI for demo)
        if (ball_.getX() > paddle_.getX() + paddle_.getWidth() / 2) {
            paddle_.moveRight();
        } else {
            paddle_.moveLeft();
        }
        
        // Print game state for demonstration
        std::cout << "Ball at (" << ball_.getX() << ", " << ball_.getY() << ")\n";
        std::cout << "Paddle at (" << paddle_.getX() << ", " << paddle_.getY() << ")\n";
        std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "Yes" : "No") << "\n";
        std::cout << "Score: " << score_.getScore() << "\n\n";
    }
}
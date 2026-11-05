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
        ball_.move();
        
        // Simple paddle movement simulation
        if (i % 2 == 0) {
            paddle_.moveUp();
        } else {
            paddle_.moveDown();
        }
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseX();
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(50);
        }
        
        // Print current state for debugging
        std::cout << "Ball position: (" << ball_.getX() << ", " << ball_.getY() << ")\n";
        std::cout << "Paddle position: (" << paddle_.getX() << ", " << paddle_.getY() << ")\n";
        std::cout << "Brick destroyed: " << (brick_.isDestroyed() ? "yes" : "no") << "\n";
        std::cout << "Score: " << score_.getPoints() << "\n\n";
    }
}
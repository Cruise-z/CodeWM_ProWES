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
        paddle_.move_right();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.set_dy(-ball_.get_dy());
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score when ball hits it
            brick_.destroy();
            score_.update(10);
        }
        
        // Print game state
        std::cout << "Ball position: (" << ball_.get_x() << ", " << ball_.get_y() << ")\n";
        std::cout << "Paddle position: (" << paddle_.get_x() << ", " << paddle_.get_y() << ")\n";
        std::cout << "Brick destroyed: " << (brick_.is_destroyed() ? "Yes" : "No") << "\n";
        std::cout << "Score: " << score_.get_points() << "\n\n";
    }
}
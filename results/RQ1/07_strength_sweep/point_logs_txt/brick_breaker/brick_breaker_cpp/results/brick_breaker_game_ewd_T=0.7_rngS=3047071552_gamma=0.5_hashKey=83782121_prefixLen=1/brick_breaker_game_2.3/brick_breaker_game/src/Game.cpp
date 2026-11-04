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
    std::cout << "Game started!" << std::endl;
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        ball_.move();
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction
            ball_.set_dy(-ball_.get_dy());
            score_.update(10);
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(50);
        }
        
        std::cout << "Ball position: (" << ball_.get_x() << ", " << ball_.get_y() << ")" << std::endl;
        std::cout << "Score: " << score_.get_points() << std::endl;
    }
    
    std::cout << "Game ended!" << std::endl;
}
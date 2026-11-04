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

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball_.set_x(400.0f);
    ball_.set_y(300.0f);
    ball_.set_velocity_x(2.0f);
    ball_.set_velocity_y(2.0f);
    
    paddle_.set_x(370.0f);
    paddle_.set_y(550.0f);
    
    brick_.set_x(325.0f);
    brick_.set_y(100.0f);
    
    // Game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball and paddle
        ball_.move();
        paddle_.move_right(); // Simple movement for demo
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            ball_.set_velocity_y(-ball_.get_velocity_y());
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
        }
        
        // Check if ball hits bottom (game over condition)
        if (ball_.get_y() > 600.0f) {
            std::cout << "Game Over! Final Score: " << score_.get_score() << std::endl;
            break;
        }
        
        // Check if brick is destroyed
        if (brick_.is_destroyed()) {
            std::cout << "Brick destroyed! Score: " << score_.get_score() << std::endl;
            break;
        }
    }
}
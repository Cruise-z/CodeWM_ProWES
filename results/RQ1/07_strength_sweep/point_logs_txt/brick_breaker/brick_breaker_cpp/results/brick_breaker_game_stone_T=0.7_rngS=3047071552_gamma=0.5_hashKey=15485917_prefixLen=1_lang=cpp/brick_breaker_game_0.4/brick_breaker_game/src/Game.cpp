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
    
    paddle_.set_x(350.0f);
    paddle_.set_y(550.0f);
    
    brick_.set_x(300.0f);
    brick_.set_y(100.0f);
    
    // Game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Move paddle (for demonstration purposes)
        if (i % 20 == 0) {
            paddle_.move_right();
        }
        
        // Update positions
        ball_.update_position();
        paddle_.update_position();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical velocity when hitting paddle
            ball_.set_velocity_y(-ball_.get_velocity_y());
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick when hit
            brick_.destroy();
            // Update score
            score_.update(50);
        }
        
        // Print game state for debugging
        std::cout << "Ball position: (" << ball_.get_x() << ", " << ball_.get_y() << ")\n";
        std::cout << "Paddle position: (" << paddle_.get_x() << ", " << paddle_.get_y() << ")\n";
        std::cout << "Brick destroyed: " << (brick_.is_destroyed() ? "Yes" : "No") << "\n";
        std::cout << "Score: " << score_.get_score() << "\n";
        std::cout << "---\n";
    }
}
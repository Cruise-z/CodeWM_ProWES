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
    ball_.set_x(400.0);
    ball_.set_y(300.0);
    ball_.set_velocity_x(2.0);
    ball_.set_velocity_y(2.0);
    
    paddle_.set_x(50.0);
    paddle_.set_y(250.0);
    
    brick_.set_x(300.0);
    brick_.set_y(100.0);
    
    // Game loop
    bool running = true;
    while (running) {
        // Update game state
        ball_.move();
        paddle_.move_up(); // Example movement, in a real game this would be controlled by input
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.bounce_horizontal();
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(10);
        }
        
        // Check wall collisions
        if (collision_.detect_wall_collision(ball_, 800.0, 600.0)) {
            ball_.bounce_vertical();
        }
        
        // Simple exit condition for demo purposes
        if (brick_.is_destroyed()) {
            running = false;
        }
        
        // In a real game, this would be replaced with proper timing and rendering
        std::cout << "Ball position: (" << ball_.get_x() << ", " << ball_.get_y() << ")\n";
        std::cout << "Score: " << score_.get_score() << "\n";
        std::cout << "Brick destroyed: " << (brick_.is_destroyed() ? "Yes" : "No") << "\n";
        std::cout << "---\n";
    }
}
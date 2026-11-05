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
    
    // Simple game loop for demonstration
    // In a real implementation, this would be more complex with proper timing and event handling
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect_wall_collision(ball_)) {
            // Reverse ball direction on wall collision
            if (ball_.x() <= 0 || ball_.x() >= 800) {  // Assuming screen width is 800
                ball_.reverse_horizontal_direction();
            }
            if (ball_.y() <= 0) {  // Assuming screen height is 600
                ball_.reverse_vertical_direction();
            }
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverse_vertical_direction();
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(10);  // Add 10 points for destroying a brick
            ball_.reverse_vertical_direction();
        }
        
        // Display game state (simplified)
        std::cout << "Ball position: (" << ball_.x() << ", " << ball_.y() << ")" << std::endl;
        std::cout << "Score: " << score_.points() << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game over! Final score: " << score_.points() << std::endl;
}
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
    ball_.reset(400.0f, 300.0f);  // Reset ball to center
    paddle_.reset(370.0f, 550.0f); // Reset paddle to bottom center
    brick_.reset(200.0f, 100.0f);  // Reset brick to top center
    
    // Main game loop
    while (true) {
        // Move ball and paddle
        ball_.move();
        paddle_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            collision_.handle_paddle_collision(ball_, paddle_);
        }
        
        if (collision_.detect(ball_, brick_)) {
            collision_.handle_brick_collision(ball_, brick_);
            score_.update(10);  // Add points for hitting brick
        }
        
        // Check wall collisions
        if (collision_.detect_wall_collision(ball_)) {
            // Simple bounce off walls
            if (ball_.get_x() <= 0 || ball_.get_x() >= 800) {
                ball_.set_velocity_x(-ball_.get_velocity_x());
            }
            if (ball_.get_y() <= 0) {
                ball_.set_velocity_y(-ball_.get_velocity_y());
            }
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball_.get_y() > 600) {
            std::cout << "Game Over! Final Score: " << score_.get_points() << std::endl;
            break;
        }
        
        // Break condition for demo purposes - in real game this would be more complex
        // For now, we'll break after a few iterations to prevent infinite loop
        static int frame_count = 0;
        if (++frame_count > 1000) {
            break;
        }
    }
}
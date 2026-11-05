#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>
#include <vector>

void Game::run() {
    // Initialize game components
    const double window_width = 800.0;
    const double window_height = 600.0;
    
    // Set initial positions
    ball.set_x(400.0);
    ball.set_y(300.0);
    ball.set_velocity_x(2.0);
    ball.set_velocity_y(2.0);
    
    paddle.set_x(350.0);
    paddle.set_y(550.0);
    
    // Create some bricks
    std::vector<Brick> bricks;
    const int rows = 5;
    const int cols = 10;
    const double brick_width = 75.0;
    const double brick_height = 20.0;
    const double padding = 5.0;
    
    for (int row = 0; row < rows; ++row) {
        for (int col = 0; col < cols; ++col) {
            bricks.emplace_back(
                col * (brick_width + padding) + padding,
                row * (brick_height + padding) + padding + 50,
                brick_width,
                brick_height,
                false
            );
        }
    }
    
    // Main game loop
    bool running = true;
    while (running) {
        // Handle input (simplified for this example)
        // In a real implementation, this would read actual input
        
        // Update ball position
        ball.move();
        
        // Update paddle position (simplified)
        // In a real implementation, this would respond to input
        
        // Check collisions
        // Wall collisions
        if (Collision::detect_wall_collision(ball, window_width, window_height)) {
            // Reverse ball direction
            ball.set_velocity_x(-ball.get_velocity_x());
        }
        
        // Paddle collision
        if (Collision::detect_ball_paddle(ball, paddle)) {
            // Bounce ball off paddle
            ball.set_velocity_y(-ball.get_velocity_y());
        }
        
        // Brick collisions
        for (auto& brick : bricks) {
            if (!brick.is_destroyed() && Collision::detect_ball_brick(ball, brick)) {
                brick.destroy();
                ball.set_velocity_y(-ball.get_velocity_y());
                score.update(10);
                break;
            }
        }
        
        // Check win condition (all bricks destroyed)
        bool all_destroyed = true;
        for (const auto& brick : bricks) {
            if (!brick.is_destroyed()) {
                all_destroyed = false;
                break;
            }
        }
        
        if (all_destroyed) {
            std::cout << "Congratulations! You won!\n";
            running = false;
        }
        
        // Check lose condition (ball hits bottom wall)
        if (ball.get_y() > window_height) {
            std::cout << "Game Over! Final Score: " << score.get_points() << "\n";
            running = false;
        }
        
        // Simple delay to control game speed
        // In a real implementation, this would be replaced with proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
}
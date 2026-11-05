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
    ball.reset();
    paddle.reset();
    brick.reset();
    score.reset();
    
    // Game loop
    bool game_running = true;
    while (game_running) {
        // Move ball and paddle
        ball.move();
        paddle.move();
        
        // Check for collisions
        if (Collision::detect_ball_paddle(ball, paddle)) {
            // Reverse ball's vertical velocity on paddle hit
            double current_velocity_x = ball.get_velocity_x();
            double current_velocity_y = ball.get_velocity_y();
            ball.set_velocity(current_velocity_x, -current_velocity_y);
        }
        
        if (Collision::detect_ball_brick(ball, brick)) {
            // Destroy brick and update score
            brick.destroy();
            score.update();
            
            // Reverse ball's vertical velocity on brick hit
            double current_velocity_x = ball.get_velocity_x();
            double current_velocity_y = ball.get_velocity_y();
            ball.set_velocity(current_velocity_x, -current_velocity_y);
        }
        
        // Check wall collisions
        if (Collision::detect_wall_collision(ball, 0, 800, 0, 600)) {
            // Reverse appropriate velocity on wall hit
            double current_velocity_x = ball.get_velocity_x();
            double current_velocity_y = ball.get_velocity_y();
            
            // Simple bounce off walls
            if (ball.get_x() <= 0 || ball.get_x() >= 800) {
                ball.set_velocity(-current_velocity_x, current_velocity_y);
            }
            if (ball.get_y() <= 0 || ball.get_y() >= 600) {
                ball.set_velocity(current_velocity_x, -current_velocity_y);
            }
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.get_y() > 600) {
            game_running = false;
        }
        
        // Check if all bricks are destroyed (win condition)
        if (brick.is_destroyed()) {
            game_running = false;
        }
        
        // In a real implementation, we would have input handling here
        // For now, we'll just simulate a simple game loop
        break; // Break after one iteration for simplicity in this minimal implementation
    }
    
    // Display final score
    std::cout << "Game Over! Final Score: " << score.get_points() << std::endl;
}
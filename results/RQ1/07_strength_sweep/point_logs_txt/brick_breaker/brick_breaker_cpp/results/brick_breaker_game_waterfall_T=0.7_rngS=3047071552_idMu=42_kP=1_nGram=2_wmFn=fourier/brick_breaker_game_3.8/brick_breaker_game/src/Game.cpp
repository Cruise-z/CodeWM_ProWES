#include "Game.h"
#include <iostream>
#include <chrono>
#include <thread>

void Game::run() {
    const float window_width = 800.0f;
    const float window_height = 600.0f;
    
    // Game loop
    while (true) {
        // Move ball
        ball.move();
        
        // Move paddle (for now, just a placeholder - in a real implementation 
        // this might be controlled by input or AI)
        paddle.move_right();
        
        // Check collisions
        if (Collision::detect_ball_paddle(ball, paddle)) {
            // Simple bounce off paddle - reverse Y velocity
            float current_dx = ball.get_x();
            float current_dy = ball.get_y();
            ball.set_velocity(-current_dx, -current_dy);
            
            // Update score
            score.update();
        }
        
        if (Collision::detect_ball_brick(ball, brick)) {
            // Destroy brick and reverse ball direction
            brick.destroy();
            float current_dx = ball.get_x();
            float current_dy = ball.get_y();
            ball.set_velocity(-current_dx, -current_dy);
            
            // Update score
            score.update();
        }
        
        // Wall collision check
        if (Collision::detect_wall_collision(ball, window_width, window_height)) {
            // Reverse appropriate velocity
            float current_dx = ball.get_x();
            float current_dy = ball.get_y();
            if (ball.get_x() <= 0 || ball.get_x() >= window_width) {
                ball.set_velocity(-current_dx, current_dy);
            }
            if (ball.get_y() <= 0 || ball.get_y() >= window_height) {
                ball.set_velocity(current_dx, -current_dy);
            }
        }
        
        // Simple delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(16));
        
        // Break condition - for demonstration purposes
        if (score.get_points() >= 10) {
            break;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score.get_points() << std::endl;
}
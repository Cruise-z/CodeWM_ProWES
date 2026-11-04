#include "Game.h"
#include <iostream>
#include <chrono>
#include <thread>

void Game::run() {
    const float window_width = 800.0f;
    const float window_height = 600.0f;
    
    // Initialize game objects
    ball.set_position(400.0f, 300.0f);
    ball.set_velocity(2.0f, -2.0f);
    paddle.set_position(350.0f, 550.0f);
    paddle.set_size(100.0f, 20.0f);
    brick.set_position(350.0f, 100.0f);
    brick.set_size(100.0f, 20.0f);
    
    // Game loop
    while (true) {
        // Move ball
        ball.move();
        
        // Handle wall collisions
        Collision::handle_wall_collision(ball, window_width, window_height);
        
        // Check collision with paddle
        if (Collision::detect_ball_paddle(ball, paddle)) {
            // Reverse Y velocity when hitting paddle
            float current_dx = ball.get_x();
            float current_dy = ball.get_y();
            ball.set_velocity(current_dx, -current_dy);
            
            // Update score
            score.update();
        }
        
        // Check collision with brick
        if (Collision::detect_ball_brick(ball, brick)) {
            brick.destroy();
            // Reverse Y velocity when hitting brick
            float current_dx = ball.get_x();
            float current_dy = ball.get_y();
            ball.set_velocity(current_dx, -current_dy);
            
            // Update score
            score.update();
        }
        
        // Simple delay to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(16));
        
        // Break condition for demonstration (in a real game, this might be based on game state)
        if (brick.is_destroyed()) {
            break;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score.get_points() << std::endl;
}
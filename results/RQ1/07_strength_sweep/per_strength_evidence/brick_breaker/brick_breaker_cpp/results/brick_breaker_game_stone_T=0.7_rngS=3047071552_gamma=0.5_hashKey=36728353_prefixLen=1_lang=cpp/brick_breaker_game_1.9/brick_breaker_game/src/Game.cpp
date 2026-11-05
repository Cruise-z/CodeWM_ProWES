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
    ball.set_position(400.0, 300.0);
    ball.set_velocity(2.0, -2.0);
    paddle.set_position(350.0, 550.0);
    brick.set_position(300.0, 100.0);
    
    // Main game loop
    while (true) {
        // Move ball and paddle
        ball.move();
        paddle.move();
        
        // Check for collisions
        if (Collision::detect_ball_walls(ball, window_width, window_height)) {
            // Reverse ball direction when hitting walls
            ball.set_velocity(-ball.get_velocity_x(), ball.get_velocity_y());
        }
        
        if (Collision::detect_ball_paddle(ball, paddle)) {
            // Reverse ball direction when hitting paddle
            ball.set_velocity(ball.get_velocity_x(), -ball.get_velocity_y());
        }
        
        if (Collision::detect_ball_brick(ball, brick)) {
            // Destroy brick and update score
            brick.destroy();
            score.update(brick);
            
            // Reverse ball direction when hitting brick
            ball.set_velocity(ball.get_velocity_x(), -ball.get_velocity_y());
        }
        
        // Reset ball if it goes below paddle
        if (ball.get_y() > window_height) {
            ball.reset();
            paddle.reset();
        }
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with proper game state checking
        if (brick.is_destroyed()) {
            break;
        }
        
        // Simple frame rate control for demonstration
        // In a real implementation, you would use a proper timing mechanism
        // For now, we'll just add a small delay
        #ifdef _WIN32
            Sleep(10);
        #else
            usleep(10000); // 10ms delay
        #endif
    }
    
    // Print final score
    std::cout << "Game Over! Final Score: " << score.get_points() << std::endl;
}
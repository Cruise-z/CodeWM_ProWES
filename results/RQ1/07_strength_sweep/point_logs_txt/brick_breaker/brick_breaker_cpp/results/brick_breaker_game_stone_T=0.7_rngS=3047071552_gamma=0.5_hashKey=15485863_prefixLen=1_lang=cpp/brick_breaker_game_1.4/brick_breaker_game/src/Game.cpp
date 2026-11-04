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
    Ball ball(400, 300, 2.0, 2.0, 10.0);
    Paddle paddle(350, 550, 100.0, 20.0, 5.0);
    Brick brick(200, 100, 80.0, 30.0, false);
    Collision collision;
    Score score(0);
    
    // Main game loop
    bool game_running = true;
    while (game_running) {
        // Handle input (simplified for this example)
        // In a real implementation, this would check for keyboard input
        
        // Move ball
        ball.move();
        
        // Move paddle (simplified - in real game this would respond to input)
        paddle.move_right();
        
        // Check collisions
        if (collision.detect_wall_collision(ball)) {
            // Reverse ball velocity when hitting walls
            ball.reverse_horizontal_velocity();
            ball.reverse_vertical_velocity();
        }
        
        if (collision.detect(ball, paddle)) {
            // Reverse vertical velocity when hitting paddle
            ball.reverse_vertical_velocity();
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick and update score
            brick.destroy();
            score.update(10);
        }
        
        // Simple game over condition (ball falls below paddle)
        if (ball.get_y() > 600) {
            game_running = false;
        }
        
        // Display game state (simplified)
        std::cout << "Ball Position: (" << ball.get_x() << ", " << ball.get_y() << ")\n";
        std::cout << "Paddle Position: (" << paddle.get_x() << ", " << paddle.get_y() << ")\n";
        std::cout << "Brick Status: " << (brick.is_destroyed() ? "Destroyed" : "Active") << "\n";
        std::cout << "Score: " << score.get_points() << "\n";
        std::cout << "---\n";
        
        // Small delay to control game speed (simplified)
        // In a real implementation, this would use proper timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game Over! Final Score: " << score.get_points() << std::endl;
}
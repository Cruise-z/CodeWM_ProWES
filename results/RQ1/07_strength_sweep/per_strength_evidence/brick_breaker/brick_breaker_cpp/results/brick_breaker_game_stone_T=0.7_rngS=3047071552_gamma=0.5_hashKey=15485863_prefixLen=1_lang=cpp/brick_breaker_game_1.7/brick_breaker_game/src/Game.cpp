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
            // Handle wall collision
            if (ball.get_x() <= 0 || ball.get_x() >= 800) {
                ball.reverse_horizontal_velocity();
            }
            if (ball.get_y() <= 0) {
                ball.reverse_vertical_velocity();
            }
        }
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            ball.reverse_vertical_velocity();
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            brick.destroy();
            ball.reverse_vertical_velocity();
            score.update(10);
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.get_y() > 600) {
            game_running = false;
        }
        
        // Simple frame delay (in a real game, this would be more sophisticated)
        // For now, we'll just break after one iteration to demonstrate structure
        game_running = false;
    }
    
    // Display final score
    std::cout << "Game Over! Final Score: " << score.get_points() << std::endl;
}
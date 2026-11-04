#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>
#include <vector>

void Game::run() {
    const float screen_width = 800.0f;
    const float screen_height = 600.0f;
    
    // Initialize game objects
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Set initial positions
    ball.set_position(400.0f, 300.0f);
    ball.set_velocity(2.0f, -2.0f);
    paddle.set_position(350.0f, 550.0f);
    paddle.set_size(100.0f, 20.0f);
    brick.set_position(350.0f, 100.0f);
    brick.set_size(100.0f, 20.0f);
    
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball.move();
        
        // Move paddle (for demonstration, move left and right)
        if (i % 20 == 0) {
            paddle.move_left();
        } else if (i % 20 == 10) {
            paddle.move_right();
        }
        
        // Check collisions
        if (collision.detect_ball_paddle(ball, paddle)) {
            // Reverse ball direction
            float current_dx = ball.get_x() - paddle.get_x();
            ball.set_velocity(-current_dx * 0.1f, -ball.get_y() * 0.1f);
            score.update(10);
        }
        
        if (collision.detect_ball_brick(ball, brick)) {
            brick.destroy();
            score.update(50);
        }
        
        if (collision.detect_wall_collision(ball, screen_width, screen_height)) {
            // Reverse ball direction on wall collision
            ball.set_velocity(-ball.get_x(), -ball.get_y());
        }
        
        // Reset ball if it goes off screen
        if (ball.get_y() > screen_height) {
            ball.reset();
        }
        
        // Display score
        std::cout << "Score: " << score.get_points() << std::endl;
    }
    
    std::cout << "Game Over! Final Score: " << score.get_points() << std::endl;
}
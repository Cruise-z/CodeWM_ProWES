#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>
#include <vector>

void Game::run() {
    // Initialize game objects
    Ball ball(400, 300, 2.0, 2.0, 10.0);
    Paddle paddle(350, 550, 100.0, 20.0, 5.0);
    Brick brick(200, 100, 80.0, 30.0, false);
    Collision collision;
    Score score(0);
    
    // Game loop variables
    const double window_width = 800.0;
    const double window_height = 600.0;
    bool game_running = true;
    
    std::cout << "Starting Pong Game...\n";
    
    // Simple game loop
    while (game_running) {
        // Move ball
        ball.move();
        
        // Check collisions
        if (Collision::detect_ball_walls(ball, window_width, window_height)) {
            // Handle wall collision - reverse velocity
            ball.set_velocity_x(-ball.get_velocity_x());
            ball.set_velocity_y(-ball.get_velocity_y());
        }
        
        // Check collision with paddle
        if (Collision::detect_ball_paddle(ball, paddle)) {
            // Handle paddle collision - reverse Y velocity
            ball.set_velocity_y(-ball.get_velocity_y());
        }
        
        // Check collision with brick
        if (Collision::detect_ball_brick(ball, brick) && !brick.is_destroyed()) {
            // Handle brick collision - reverse Y velocity
            ball.set_velocity_y(-ball.get_velocity_y());
            brick.destroy();
            score.update(10);
        }
        
        // Simple exit condition
        if (ball.get_y() > window_height) {
            game_running = false;
        }
        
        // Display current score
        std::cout << "Score: " << score.get_points() << "\n";
        
        // Break loop for demo purposes
        break;
    }
    
    std::cout << "Game Over! Final Score: " << score.get_points() << "\n";
}
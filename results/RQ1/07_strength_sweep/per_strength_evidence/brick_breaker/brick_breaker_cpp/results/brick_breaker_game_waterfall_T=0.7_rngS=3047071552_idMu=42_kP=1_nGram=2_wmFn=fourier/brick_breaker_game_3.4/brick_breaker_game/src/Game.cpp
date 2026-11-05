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
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Game loop
    bool running = true;
    while (running) {
        // Move ball
        ball.move();
        
        // Move paddle (for simplicity, we'll just move it left/right)
        // In a real implementation, this would be controlled by input
        static bool move_right = true;
        if (move_right) {
            paddle.move_right();
        } else {
            paddle.move_left();
        }
        // Toggle direction periodically
        static int counter = 0;
        counter++;
        if (counter > 100) {  // Change direction every 100 iterations
            move_right = !move_right;
            counter = 0;
        }
        
        // Detect collisions
        if (collision.detect_ball_paddle(ball, paddle)) {
            // Reverse ball's vertical velocity on paddle hit
            float current_dx = ball.get_x();
            float current_dy = ball.get_y();
            ball.set_velocity(-current_dx, -current_dy);
            score.update(10);  // Update score when ball hits paddle
        }
        
        if (collision.detect_ball_brick(ball, brick)) {
            brick.destroy();  // Destroy brick on hit
            score.update(50);  // Update score when brick is destroyed
        }
        
        if (collision.detect_wall_collision(ball)) {
            // Reverse ball's horizontal velocity on wall collision
            float current_dx = ball.get_x();
            float current_dy = ball.get_y();
            ball.set_velocity(-current_dx, current_dy);
        }
        
        // Simple win condition: if brick is destroyed
        if (brick.is_destroyed()) {
            std::cout << "Level complete! Final score: " << score.get_points() << std::endl;
            running = false;
        }
        
        // Simple quit condition: if ball goes too far down
        if (ball.get_y() > 600) {  // Assuming screen height is 600
            std::cout << "Game Over! Final score: " << score.get_points() << std::endl;
            running = false;
        }
        
        // For demonstration purposes, break after a few iterations
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 200) {
            running = false;
        }
    }
}
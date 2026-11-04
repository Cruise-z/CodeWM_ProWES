#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>
#include <chrono>
#include <thread>

void Game::run() {
    // Game loop
    while (true) {
        // Move ball
        ball.move();
        
        // Move paddle (for now, just a placeholder - real implementation would handle input)
        paddle.move_right();
        
        // Detect collisions
        if (collision.detect_ball_wall(ball)) {
            // Reverse ball direction
            ball.set_velocity(-ball.get_x(), ball.get_y());
        }
        
        if (collision.detect_ball_paddle(ball, paddle)) {
            // Reverse ball direction
            ball.set_velocity(ball.get_x(), -ball.get_y());
        }
        
        // Simple brick collision check (assuming one brick)
        if (collision.detect_ball_brick(ball, brick)) {
            brick.destroy();
            score.update(10);
        }
        
        // Simple game over condition (ball goes below paddle)
        if (ball.get_y() > 600) {  // Assuming screen height is 600
            std::cout << "Game Over! Final Score: " << score.get_points() << std::endl;
            break;
        }
        
        // Brief pause to control game speed
        std::this_thread::sleep_for(std::chrono::milliseconds(16));  // ~60 FPS
    }
}
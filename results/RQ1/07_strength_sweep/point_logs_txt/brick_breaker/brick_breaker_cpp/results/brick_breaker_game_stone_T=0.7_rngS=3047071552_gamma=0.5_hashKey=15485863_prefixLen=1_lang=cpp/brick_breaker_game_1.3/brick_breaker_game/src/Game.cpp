#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>
#include <chrono>
#include <thread>

Game::Game() {
    // Initialize game components with default values
    // The actual initialization of positions and properties happens in the run() method
}

Game::~Game() {
    // Destructor - currently empty as all components are stack-allocated
    // If dynamic allocation was used, cleanup would happen here
}

void Game::run() {
    // Game loop variables
    const float deltaTime = 0.016f; // Assume 60 FPS (1/60 seconds)
    const int screenWidth = 800;
    const int screenHeight = 600;
    
    // Initialize game objects
    ball.set_x(screenWidth / 2.0f);
    ball.set_y(screenHeight / 2.0f);
    ball.set_velocity_x(200.0f);
    ball.set_velocity_y(200.0f);
    
    paddle.set_x(50.0f);
    paddle.set_y(screenHeight / 2.0f - paddle.get_height() / 2.0f);
    paddle.set_velocity(300.0f);
    
    // Initialize bricks in a grid pattern
    const int rows = 5;
    const int cols = 10;
    const float brickWidth = 75.0f;
    const float brickHeight = 20.0f;
    const float padding = 5.0f;
    
    for (int row = 0; row < rows; ++row) {
        for (int col = 0; col < cols; ++col) {
            float x = col * (brickWidth + padding) + padding;
            float y = row * (brickHeight + padding) + padding + 50;
            bricks[row][col].reset(x, y, brickWidth, brickHeight);
        }
    }
    
    // Main game loop
    while (true) {
        // Update game objects
        ball.update_position(deltaTime);
        paddle.update_position(deltaTime);
        
        // Handle collisions
        // Ball with walls
        if (ball.get_y() <= 0 || ball.get_y() >= screenHeight - ball.get_radius()) {
            ball.bounce_y();
        }
        
        // Ball with paddle
        if (collision.detect(ball, paddle)) {
            ball.bounce_x();
            // Add some angle based on where the ball hits the paddle
            float hitPosition = (ball.get_y() - paddle.get_y()) / paddle.get_height();
            ball.set_velocity_y((hitPosition - 0.5f) * 400.0f); // Adjust vertical speed based on hit position
        }
        
        // Ball with bricks
        for (int row = 0; row < rows; ++row) {
            for (int col = 0; col < cols; ++col) {
                if (!bricks[row][col].is_destroyed() && collision.detect(ball, bricks[row][col])) {
                    bricks[row][col].destroy();
                    ball.bounce_y();
                    score.update(10); // Award points for destroying a brick
                }
            }
        }
        
        // Check win condition
        bool allDestroyed = true;
        for (int row = 0; row < rows; ++row) {
            for (int col = 0; col < cols; ++col) {
                if (!bricks[row][col].is_destroyed()) {
                    allDestroyed = false;
                    break;
                }
            }
            if (!allDestroyed) break;
        }
        
        if (allDestroyed) {
            std::cout << "Congratulations! You won with " << score.get_points() << " points!" << std::endl;
            break;
        }
        
        // Check lose condition (ball goes below screen)
        if (ball.get_y() > screenHeight) {
            std::cout << "Game Over! Final score: " << score.get_points() << std::endl;
            break;
        }
        
        // Small delay to control frame rate
        std::this_thread::sleep_for(std::chrono::milliseconds(16));
    }
}
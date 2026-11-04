#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation - initialize references to game components
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

// Run method - main game loop
void Game::run() {
    // Initialize game components
    ball_.reset();
    paddle_.reset();
    brick_.reset();
    score_.reset();
    
    // Main game loop
    bool game_running = true;
    while (game_running) {
        // Move game objects
        ball_.move();
        paddle_.move();
        
        // Check for collisions
        if (Collision::detect_ball_paddle(ball_, paddle_)) {
            Collision::handle_ball_paddle_collision(ball_, paddle_);
        }
        
        if (Collision::detect_ball_brick(ball_, brick_)) {
            Collision::handle_ball_brick_collision(ball_, brick_);
            score_.update(10); // Award points for breaking a brick
        }
        
        // Check for wall collisions
        if (Collision::detect_ball_walls(ball_)) {
            // Handle wall collision (bounce)
            // In a real implementation, this would change ball velocity
        }
        
        // Check win/lose conditions
        if (brick_.is_destroyed()) {
            std::cout << "Congratulations! You broke the brick!" << std::endl;
            game_running = false;
        }
        
        // Simple frame rate control for demo purposes
        // In a real game, you'd want proper timing
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 1000) { // Just a demo condition
            game_running = false;
        }
    }
    
    // Display final score
    std::cout << "Final Score: " << score_.get_points() << std::endl;
}
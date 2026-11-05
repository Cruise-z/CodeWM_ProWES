#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball),
      paddle_(paddle),
      brick_(brick),
      collision_(collision),
      score_(score) {}

// Run method implementation
int Game::run() {
    // Initialize game state
    ball_.setPosition(400, 300);  // Center the ball
    paddle_.setPosition(350, 550); // Position paddle at bottom center
    brick_.setPosition(350, 100);  // Position brick at top center
    
    // Set initial velocities
    ball_.setVelocity(2.0f, -2.0f);
    
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Main game loop
    for (int i = 0; i < 100; ++i) {  // Simulate 100 frames for testing purposes
        // Move the ball
        ball_.move();
        
        // Move the paddle (simple AI for testing)
        if (i % 10 == 0) {
            paddle_.move(2.0f);  // Move right every 10 frames
        }
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse Y velocity on paddle hit
            float new_dy = -ball_.getDY();
            ball_.setVelocity(ball_.getDX(), new_dy);
            
            // Update score
            score_.update(10);
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick
            brick_.destroy();
            
            // Reverse Y velocity on brick hit
            float new_dy = -ball_.getDY();
            ball_.setVelocity(ball_.getDX(), new_dy);
            
            // Update score
            score_.update(50);
        }
        
        // Simple boundary checking (bounce off walls)
        float ball_x = ball_.getX();
        float ball_y = ball_.getY();
        float ball_radius = ball_.getRadius();
        
        if (ball_x <= ball_radius || ball_x >= 800 - ball_radius) {
            ball_.setVelocity(-ball_.getDX(), ball_.getDY());
        }
        
        if (ball_y <= ball_radius) {
            ball_.setVelocity(ball_.getDX(), -ball_.getDY());
        }
        
        // Check if ball falls below paddle (game over condition)
        if (ball_y > 600) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
    }
    
    std::cout << "Game finished. Final Score: " << score_.getPoints() << std::endl;
    return 0;
}
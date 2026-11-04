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
    brick_.setPosition(360, 100);  // Position brick at top center
    
    // Set initial ball velocity
    ball_.setVelocity(2.0f, -2.0f);
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Move the paddle (in a real game, this would be controlled by input)
        // For simplicity, we'll just move it slightly each frame
        static float paddle_direction = 1.0f;
        paddle_.move(paddle_direction * 2.0f);
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's Y velocity on paddle hit
            ball_.setVelocity(ball_.getDX(), -ball_.getDY());
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
            
            // Reverse ball's Y velocity on brick hit
            ball_.setVelocity(ball_.getDX(), -ball_.getDY());
        }
        
        // Simple boundary checking - bounce off walls
        if (ball_.getX() <= 0 || ball_.getX() >= 800) {
            ball_.setVelocity(-ball_.getDX(), ball_.getDY());
        }
        if (ball_.getY() <= 0) {
            ball_.setVelocity(ball_.getDX(), -ball_.getDY());
        }
        
        // Check if ball went below paddle (game over condition)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // Check if brick is destroyed (win condition)
        if (brick_.isDestroyed()) {
            std::cout << "Level Complete! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // In a real implementation, we would have proper timing here
        // For this example, we'll just simulate a simple frame delay
        // This is a placeholder - in practice, you'd use sleep or a timer
        // usleep(16000); // ~60 FPS
    }
    
    return 0;
}
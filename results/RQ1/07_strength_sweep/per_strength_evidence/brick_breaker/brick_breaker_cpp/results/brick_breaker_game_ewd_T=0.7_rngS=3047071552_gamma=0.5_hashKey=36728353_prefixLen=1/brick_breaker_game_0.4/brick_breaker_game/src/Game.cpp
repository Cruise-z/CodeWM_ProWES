#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 * 
 * @param ball Reference to the game ball
 * @param paddle Reference to the game paddle
 * @param brick Reference to a game brick
 * @param collision Reference to collision detection system
 * @param score Reference to score tracking system
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball),
      paddle_(paddle),
      brick_(brick),
      collision_(collision),
      score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game logic including:
 * - Updating ball position
 * - Updating paddle position
 * - Detecting collisions
 * - Handling brick destruction
 * - Updating score
 * 
 * @return int Exit code indicating success or failure
 */
int Game::run() {
    try {
        // Initialize game objects
        ball_.setPosition(400, 300);  // Center the ball
        paddle_.setPosition(350, 550); // Position paddle at bottom
        brick_.setPosition(300, 100);  // Position brick at top
        
        // Set initial velocities
        ball_.setVelocity(2.0f, -2.0f);
        
        // Main game loop
        while (true) {
            // Move the ball
            ball_.move();
            
            // Move the paddle (in a real game this would be controlled by input)
            // For this test, we'll just move it slightly
            paddle_.moveUp();
            
            // Check for collisions
            if (collision_.detect(ball_, paddle_)) {
                // Reverse ball's Y velocity on paddle hit
                float new_dy = -ball_.getDy();
                ball_.setVelocity(ball_.getDx(), new_dy);
            }
            
            if (collision_.detect(ball_, brick_)) {
                // Destroy brick and update score
                brick_.destroy();
                score_.update(10);
                
                // Reset ball position after brick hit
                ball_.setPosition(400, 300);
                ball_.setVelocity(2.0f, -2.0f);
            }
            
            // Simple exit condition for testing purposes
            // In a real game, this would be replaced with proper game state management
            if (brick_.isDestroyed()) {
                break;
            }
        }
        
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Game error: " << e.what() << std::endl;
        return 1;
    }
}
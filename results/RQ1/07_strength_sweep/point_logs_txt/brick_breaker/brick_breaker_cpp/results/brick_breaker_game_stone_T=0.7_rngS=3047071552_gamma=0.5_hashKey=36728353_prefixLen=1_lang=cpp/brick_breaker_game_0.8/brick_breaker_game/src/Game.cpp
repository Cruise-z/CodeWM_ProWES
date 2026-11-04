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
 * @param brick Reference to the game brick
 * @param collision Reference to the collision detector
 * @param score Reference to the score tracker
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop which handles ball movement,
 * paddle control, collision detection, and score updates.
 * 
 * @return int Exit code indicating success or failure
 */
int Game::run() {
    try {
        // Initialize game objects
        ball_.reset();
        paddle_.reset();
        brick_.reset();
        
        // Main game loop
        while (true) {
            // Move the ball
            ball_.move();
            
            // Check for collisions
            if (collision_.detect(ball_, paddle_)) {
                // Handle paddle collision
                ball_.bounceY();
            }
            
            if (collision_.detect(ball_, brick_)) {
                // Handle brick collision
                brick_.destroy();
                score_.update(10);
                ball_.bounceY();
            }
            
            // Check for boundary collisions
            if (collision_.detectBoundary(ball_)) {
                // Handle boundary collision
                if (ball_.getY() <= 0) {
                    ball_.bounceY(); // Top boundary
                } else if (ball_.getY() >= 600) {
                    // Bottom boundary - game over condition
                    break;
                }
                if (ball_.getX() <= 0 || ball_.getX() >= 800) {
                    ball_.bounceX(); // Side boundaries
                }
            }
            
            // Simple game logic - in a real implementation, this would be more complex
            // For now, just continue the loop until game over
        }
        
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Game error: " << e.what() << std::endl;
        return 1;
    }
}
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
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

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
    // Initialize game state
    const float screenWidth = 800.0f;
    const float screenHeight = 600.0f;
    
    // Main game loop
    while (true) {
        // In a real implementation, this would handle input, update game state,
        // check for collisions, and render the scene
        
        // For now, we'll simulate a simple game loop with basic operations
        
        // Move the ball
        ball_.move();
        
        // Check for wall collisions
        if (collision_.detectWallCollision(ball_, screenWidth, screenHeight)) {
            // Handle wall collision (reverse ball direction)
            float currentDx = ball_.getDx();
            float currentDy = ball_.getDy();
            ball_.setVelocity(-currentDx, currentDy);
        }
        
        // Check for paddle collision
        if (collision_.detect(ball_, paddle_)) {
            // Handle paddle collision (reverse ball direction vertically)
            float currentDx = ball_.getDx();
            float currentDy = ball_.getDy();
            ball_.setVelocity(currentDx, -currentDy);
        }
        
        // Check for brick collision
        if (collision_.detect(ball_, brick_) && !brick_.isDestroyed()) {
            // Handle brick collision
            brick_.destroy();
            score_.update(10); // Add 10 points for destroying a brick
            
            // Reverse ball direction when hitting a brick
            float currentDx = ball_.getDx();
            float currentDy = ball_.getDy();
            ball_.setVelocity(currentDx, -currentDy);
        }
        
        // In a real game, we would have proper exit conditions here
        // For this minimal implementation, we'll just break after one iteration
        // to demonstrate the core mechanics
        break;
    }
    
    return 0;
}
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
 * Executes the game loop which handles updating game state,
 * checking for collisions, and managing the score.
 * 
 * @return int Exit code of the game
 */
int Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);  // Center the ball
    paddle_.setPosition(350, 550); // Position paddle at bottom
    brick_.setPosition(300, 100);  // Position brick at top
    
    const float screenWidth = 800;
    const float screenHeight = 600;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {  // Simulate 100 game steps
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detectWallCollision(ball_, screenWidth, screenHeight)) {
            // Handle wall collision
            if (ball_.getX() <= ball_.getRadius() || ball_.getX() >= screenWidth - ball_.getRadius()) {
                ball_.reverseDx();
            }
            if (ball_.getY() <= ball_.getRadius()) {
                ball_.reverseDy();
            }
            // If ball hits bottom, reset position
            if (ball_.getY() >= screenHeight - ball_.getRadius()) {
                ball_.setPosition(400, 300);
            }
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseDy();  // Bounce off paddle
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_) && !brick_.isDestroyed()) {
            brick_.destroy();  // Destroy brick on hit
            score_.update(10); // Add points
            ball_.reverseDy(); // Bounce off brick
        }
    }
    
    return 0;
}
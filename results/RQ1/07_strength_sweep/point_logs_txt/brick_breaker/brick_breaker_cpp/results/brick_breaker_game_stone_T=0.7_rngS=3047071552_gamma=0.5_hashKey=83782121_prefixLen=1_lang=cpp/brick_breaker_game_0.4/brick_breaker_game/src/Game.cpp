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
 * @param collision Reference to the collision handler
 * @param score Reference to the score tracker
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, 
           Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), 
      collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * Executes the game loop until the game ends.
 * Handles ball movement, paddle control, collision detection,
 * and score updates.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's Y velocity on paddle hit
            ball_.reverseVelocityY();
            
            // Add score for hitting paddle
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick on collision
            brick_.destroy();
            
            // Reverse ball's Y velocity on brick hit
            ball_.reverseVelocityY();
            
            // Add score for destroying brick
            score_.update(50);
        }
        
        // Check for wall collisions
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            // Reverse appropriate velocity on wall hit
            if (ball_.getX() <= ball_.getRadius() || 
                ball_.getX() >= 800 - ball_.getRadius()) {
                ball_.reverseVelocityX();
            }
            if (ball_.getY() <= ball_.getRadius()) {
                ball_.reverseVelocityY();
            }
        }
        
        // Check if brick is destroyed to end game or reset
        if (brick_.isDestroyed()) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // Simple delay to control game speed (in a real implementation, 
        // this would be replaced with proper timing)
        // For now, just a simple loop to simulate time passing
        for (int i = 0; i < 1000000; ++i) {}
    }
    
    return 0;
}
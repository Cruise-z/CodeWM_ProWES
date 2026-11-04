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
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, 
           Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), 
      collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * Executes the primary game logic including updating game state,
 * checking for collisions, and managing score.
 * 
 * @return int Exit code indicating success or failure
 */
int Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    brick_.reset();
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for wall collisions
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            // Reverse ball direction on wall collision
            if (ball_.getX() <= ball_.getRadius() || 
                ball_.getX() >= 800 - ball_.getRadius()) {
                ball_.reverseX();
            }
            if (ball_.getY() <= ball_.getRadius()) {
                ball_.reverseY();
            }
        }
        
        // Check for paddle collision
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseY();
        }
        
        // Check for brick collision
        if (collision_.detect(ball_, brick_) && !brick_.isDestroyed()) {
            brick_.destroy();
            ball_.reverseY();
            score_.update(10);
        }
        
        // Simple win condition: break when brick is destroyed
        if (brick_.isDestroyed()) {
            std::cout << "Game won! Final score: " << score_.getScore() << std::endl;
            break;
        }
        
        // Simple lose condition: ball falls below paddle
        if (ball_.getY() > 600) {
            std::cout << "Game over! Final score: " << score_.getScore() << std::endl;
            break;
        }
        
        // In a real implementation, this would be replaced with actual game loop timing
        // For now, just a simple pause to allow visualization
        // usleep(10000); // 10ms delay
        
        // Break condition for demo purposes
        static int frameCount = 0;
        frameCount++;
        if (frameCount > 1000) {
            break;
        }
    }
    
    return 0;
}
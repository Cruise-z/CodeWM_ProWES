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
 * This method executes the primary game logic loop,
 * including updating game state and handling collisions.
 * 
 * @return int Exit code indicating success or failure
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
            collision_.respondToPaddleCollision(ball_, paddle_);
        }
        
        if (collision_.detect(ball_, brick_)) {
            collision_.respondToBrickCollision(ball_, brick_);
            score_.update(10);
        }
        
        // Simple game over condition (ball goes below paddle)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            break;
        }
        
        // In a real implementation, this would be replaced with proper game loop timing
        // For now, just a simple delay to make the game visible
        // This is a placeholder - in practice, you'd use a timer or sleep function
        // For the purpose of this exercise, we'll simulate a few iterations
        static int frameCount = 0;
        frameCount++;
        if (frameCount > 1000) {  // Stop after some frames for demo purposes
            break;
        }
    }
    
    return 0;
}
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
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            // Handle wall collision
            if (ball_.getX() <= ball_.getRadius() || 
                ball_.getX() >= 800 - ball_.getRadius()) {
                ball_.reverseVelocityX();
            }
            if (ball_.getY() <= ball_.getRadius()) {
                ball_.reverseVelocityY();
            }
            // Game over condition (ball hits bottom)
            if (ball_.getY() >= 600 - ball_.getRadius()) {
                break;
            }
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseVelocityY();
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_) && !brick_.isDestroyed()) {
            brick_.destroy();
            ball_.reverseVelocityY();
            score_.update(10);
        }
        
        // Simple game logic: move paddle with keyboard input
        // In a real implementation, this would be handled by input system
        
        // For demo purposes, we'll just simulate some movement
        paddle_.moveRight();
        if (paddle_.getX() > 700) {
            paddle_.setX(700);
        }
        
        // Break condition for demo
        if (brick_.isDestroyed()) {
            break;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
    return 0;
}
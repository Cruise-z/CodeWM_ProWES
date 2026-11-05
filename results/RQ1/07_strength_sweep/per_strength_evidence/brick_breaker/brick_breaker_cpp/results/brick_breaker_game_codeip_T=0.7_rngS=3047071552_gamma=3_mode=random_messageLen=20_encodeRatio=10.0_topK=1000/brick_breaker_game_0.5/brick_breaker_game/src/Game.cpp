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
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game execution logic including
 * updating game objects and handling collisions.
 * 
 * @return int Exit code of the game
 */
int Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setDx(2.0f);
    ball_.setDy(2.0f);
    
    paddle_.setPosition(350, 550);
    paddle_.setY(550);
    
    brick_.setPosition(300, 100);
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            // Handle wall collision
            if (ball_.getY() <= ball_.getRadius() || ball_.getY() >= 600 - ball_.getRadius()) {
                ball_.reverseDy();
            }
            if (ball_.getX() <= ball_.getRadius() || ball_.getX() >= 800 - ball_.getRadius()) {
                ball_.reverseDx();
            }
        }
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseDy();
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.reverseDy();
            score_.update(10);
        }
        
        // Simple game over condition (ball goes below paddle)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            break;
        }
        
        // In a real implementation, this would be replaced with actual game loop timing
        // For now, just a simple delay to control the game speed
        // This is a placeholder for actual game loop timing logic
        // In a real application, you'd use something like std::this_thread::sleep_for()
        // or a proper game loop timing mechanism
        
        // Break condition for demo purposes
        static int frameCount = 0;
        frameCount++;
        if (frameCount > 1000) { // Just for demo - exit after some frames
            break;
        }
    }
    
    return 0;
}
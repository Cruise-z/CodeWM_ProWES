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
 * This method controls the game execution flow,
 * including updating game objects and handling collisions.
 */
void Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(5, -5);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Simple game loop for demonstration
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball_.move();
        
        // Move the paddle (simple AI for demo)
        if (i % 10 == 0) {
            paddle_.moveLeft();
        }
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseDY();
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(10);
            ball_.reverseDY();
        }
        
        // Check wall collisions
        if (collision_.detectWallCollision(ball_, 800, 600)) {
            ball_.reverseDX();
            ball_.reverseDY();
        }
        
        // Simple game over condition
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getPoints() << std::endl;
            break;
        }
        
        // Check if brick is destroyed
        if (!brick_.isAlive()) {
            std::cout << "Brick destroyed! Score: " << score_.getPoints() << std::endl;
            break;
        }
    }
}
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
 * @param ball Reference to the ball instance
 * @param paddle Reference to the paddle instance
 * @param brick Reference to the brick instance
 * @param collision Reference to the collision detection system
 * @param score Reference to the score tracking system
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, 
           Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), 
      collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game logic loop,
 * updating game state and handling user input.
 * 
 * @return int Exit code of the game
 */
int Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Simple game loop for demonstration
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball_.move();
        
        // Move the paddle (simple AI for demo)
        if (i % 10 == 0) {
            paddle_.move(1.0f);
        }
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction
            ball_.setVelocity(ball_.getDx(), -ball_.getDy());
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.setVelocity(ball_.getDx(), -ball_.getDy());
            score_.update(50);
        }
        
        // Check if ball goes out of bounds
        if (ball_.getY() > 600 || ball_.getY() < 0) {
            ball_.setVelocity(ball_.getDx(), -ball_.getDy());
        }
        
        // Check if ball goes off screen horizontally
        if (ball_.getX() > 800 || ball_.getX() < 0) {
            ball_.setVelocity(-ball_.getDx(), ball_.getDy());
        }
        
        // Check if brick is destroyed
        if (brick_.isDestroyed()) {
            break;
        }
    }
    
    std::cout << "Final score: " << score_.getScore() << std::endl;
    return 0;
}
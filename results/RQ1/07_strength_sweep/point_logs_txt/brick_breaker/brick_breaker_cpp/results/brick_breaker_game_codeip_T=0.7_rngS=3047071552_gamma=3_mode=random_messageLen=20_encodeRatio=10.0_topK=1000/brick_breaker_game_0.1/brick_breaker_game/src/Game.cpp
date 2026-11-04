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
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical direction
            ball_.setDy(-ball_.getDy());
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            // Reverse ball's vertical direction
            ball_.setDy(-ball_.getDy());
            // Destroy brick
            brick_.destroy();
            // Update score
            score_.update(10);
        }
        
        // Simple boundary checking (bounce off walls)
        if (ball_.getX() <= 0 || ball_.getX() >= 800) {
            ball_.setDx(-ball_.getDx());
        }
        if (ball_.getY() <= 0) {
            ball_.setDy(-ball_.getDy());
        }
        
        // Check if ball falls below paddle
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            return 1;
        }
    }
    
    std::cout << "Game completed! Final Score: " << score_.getScore() << std::endl;
    return 0;
}
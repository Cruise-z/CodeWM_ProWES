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
 * @param ball Reference to the ball object
 * @param paddle Reference to the paddle object
 * @param brick Reference to the brick object
 * @param collision Reference to the collision detector
 * @param score Reference to the score manager
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game loop logic,
 * updating game objects and handling game events.
 * 
 * @return int Exit status of the game
 */
int Game::run() {
    // Initialize game components
    ball.reset();
    paddle.reset();
    brick.reset();
    
    // Game loop
    bool running = true;
    while (running) {
        // In a real implementation, this would handle input, update game state,
        // check collisions, and render graphics. For this simplified version,
        // we'll just demonstrate the basic flow.
        
        // Move the ball
        ball.move();
        
        // Check for collisions
        // Wall collision
        if (collision.detectWallCollision(ball, 800, 600)) {
            // Handle wall collision (bounce off walls)
            if (ball.getX() <= 0 || ball.getX() >= 800) {
                ball.reverseX();
            }
            if (ball.getY() <= 0 || ball.getY() >= 600) {
                ball.reverseY();
            }
        }
        
        // Paddle collision
        if (collision.detect(ball, paddle)) {
            ball.reverseY();
        }
        
        // Brick collision
        if (collision.detect(ball, brick)) {
            brick.destroy();
            ball.reverseY();
            score.update(10);
        }
        
        // Simple exit condition for demonstration
        // In a real game, this might be based on player input or game state
        if (brick.isDestroyed()) {
            running = false;
        }
    }
    
    std::cout << "Game Over! Final score: " << score.getPoints() << std::endl;
    return 0;
}
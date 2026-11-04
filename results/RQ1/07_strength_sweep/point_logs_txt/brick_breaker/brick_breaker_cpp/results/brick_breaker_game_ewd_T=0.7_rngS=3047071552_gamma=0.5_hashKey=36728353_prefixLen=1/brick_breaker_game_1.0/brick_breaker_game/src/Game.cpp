#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

/**
 * @brief Construct a new Game object
 * 
 * @param ball Reference to the game ball
 * @param paddle Reference to the game paddle
 * @param brick Reference to a game brick
 * @param collision Reference to the collision detector
 * @param score Reference to the score tracker
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by calling
 * the appropriate methods on game entities and handling
 * game logic such as collision detection and score updates.
 * 
 * @return int Exit status of the game
 */
int Game::run() {
    // Initialize game entities
    ball.setPosition(400, 300);
    ball.setVelocity(2, -2);
    paddle.setPosition(350, 550);
    brick.setPosition(200, 100);
    
    // Main game loop
    while (true) {
        // Move the ball
        ball.move();
        
        // Move the paddle (in a real implementation, this would be controlled by input)
        // For testing purposes, we'll just move it slightly
        paddle.moveRight();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball's Y velocity on paddle hit
            int new_y_vel = -ball.getVelocityY();
            ball.setVelocity(ball.getVelocityX(), new_y_vel);
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy the brick and update score
            brick.destroy();
            score.update(10);
        }
        
        // Simple exit condition for testing
        if (brick.isDestroyed()) {
            break;
        }
    }
    
    return 0;
}
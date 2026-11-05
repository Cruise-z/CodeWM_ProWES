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
 * @param collision Reference to collision handler
 * @param score Reference to score manager
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method controls the game execution flow,
 * handling ball movement, collision detection,
 * and score updates.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Initialize game objects
    ball.setPosition(400, 300);  // Center the ball
    ball.setVelocity(2, -2);     // Set initial velocity
    
    paddle.setPosition(350, 550); // Position paddle at bottom center
    
    brick.setPosition(200, 100);  // Position brick at top
    
    // Main game loop
    while (true) {
        // Move the ball
        ball.move();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse vertical velocity on paddle hit
            ball.reverseYVelocity();
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick and reverse vertical velocity
            brick.destroy();
            ball.reverseYVelocity();
            
            // Update score
            score.update(10);
        }
        
        // Simple boundary checking (in a real game this would be more complex)
        auto pos = ball.getPosition();
        if (pos.first <= 0 || pos.first >= 800) {
            ball.reverseXVelocity();
        }
        if (pos.second <= 0) {
            ball.reverseYVelocity();
        }
        
        // Check if ball fell below paddle (game over condition)
        if (pos.second > 600) {
            break; // End game
        }
        
        // Move paddle (in a real implementation, this would be controlled by input)
        paddle.moveRight();
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with proper game state management
        break;
    }
    
    return 0;
}
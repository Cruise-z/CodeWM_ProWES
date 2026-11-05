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
            // Reverse ball's vertical velocity on paddle hit
            ball.reverseYVelocity();
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick on collision
            brick.destroy();
            
            // Reverse ball's vertical velocity on brick hit
            ball.reverseYVelocity();
            
            // Update score
            score.update(10);
        }
        
        // Simple boundary checking for ball (bounce off walls)
        auto ballPos = ball.getPosition();
        if (ballPos.first <= 0 || ballPos.first >= 800) {
            ball.reverseXVelocity();
        }
        if (ballPos.second <= 0) {
            ball.reverseYVelocity();
        }
        
        // Check if ball falls below paddle (game over condition)
        if (ballPos.second > 600) {
            break; // End game
        }
        
        // Move paddle (in a real implementation, this would be controlled by input)
        // For simplicity, we'll just move it left/right periodically
        static int paddleMoveCounter = 0;
        paddleMoveCounter++;
        if (paddleMoveCounter % 50 == 0) {
            paddle.moveRight();
        } else if (paddleMoveCounter % 50 == 25) {
            paddle.moveLeft();
        }
        
        // Break condition for demo purposes - in a real game this would be more complex
        if (brick.isDestroyed()) {
            break; // End game when brick is destroyed
        }
    }
    
    return 0;
}
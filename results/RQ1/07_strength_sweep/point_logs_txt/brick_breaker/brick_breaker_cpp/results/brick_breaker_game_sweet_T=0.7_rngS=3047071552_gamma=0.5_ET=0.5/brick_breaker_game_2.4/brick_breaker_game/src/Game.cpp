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
 * @param collision Reference to the collision handler
 * @param score Reference to the score manager
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game loop logic that
 * updates game state, handles collisions, and manages
 * the overall game progression.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    paddle_.setPosition(360, 550);
    brick_.setPosition(300, 100);
    
    // Game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Move the paddle (in a real implementation, this would be controlled by input)
        paddle_.moveRight();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            int currentDx = ball_.getX() - 400;  // Simplified calculation
            int currentDy = ball_.getY() - 300;  // Simplified calculation
            ball_.setVelocity(-currentDx, -currentDy);
            
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick when hit
            brick_.destroy();
            
            // Update score
            score_.update(50);
        }
        
        // Simple exit condition for demo purposes
        if (ball_.getY() > 600) {
            break;
        }
    }
    
    return 0;
}
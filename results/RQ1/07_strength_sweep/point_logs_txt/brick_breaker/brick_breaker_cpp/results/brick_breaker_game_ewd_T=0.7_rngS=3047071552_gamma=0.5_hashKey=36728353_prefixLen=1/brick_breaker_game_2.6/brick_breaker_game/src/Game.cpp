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
 * @param paddle Reference to the player paddle
 * @param brick Reference to a brick
 * @param collision Reference to collision detector
 * @param score Reference to score manager
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game execution, handling
 * ball movement, paddle control, collision detection,
 * and score updates.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Initialize game state
    ball_.setPosition(400, 300);
    paddle_.setPosition(350, 550);
    brick_.setPosition(200, 100);
    
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Handle paddle collision - simple bounce
            // In a real implementation, this would involve changing ball direction
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Handle brick collision
            brick_.destroy();
            score_.update(10);
        }
        
        // Break condition for test purposes - in a real game this would be more complex
        if (brick_.isDestroyed()) {
            break;
        }
    }
    
    return 0;
}
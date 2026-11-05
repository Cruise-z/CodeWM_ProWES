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
 * @param score Reference to the score manager
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game logic loop
 * that updates game state and handles interactions
 * between game entities.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Simple game loop for demonstration
    // In a real implementation, this would contain proper game loop logic
    // with timing, input handling, rendering, etc.
    
    // Move the ball
    ball_.move();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
        // Handle paddle collision - simple bounce logic
        // In a full implementation, this would change ball direction
    }
    
    if (collision_.detect(ball_, brick_)) {
        // Handle brick collision
        brick_.destroy();
        score_.update(10); // Add points for destroying brick
    }
    
    // Return success exit code
    return 0;
}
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
 * @param collision Reference to collision detection system
 * @param score Reference to score tracking system
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method orchestrates the game flow by updating game entities
 * and handling collisions.
 */
void Game::run() {
    // In a real implementation, this would contain the main game loop
    // with updates, rendering, and input processing
    // For this simplified version, we'll just demonstrate the basic flow
    
    // Move the ball
    ball_.move();
    
    // Check for collisions
    if (collision_.detect(ball_, paddle_)) {
        // Reverse ball direction on paddle hit
        ball_.reverseDY();
    }
    
    if (collision_.detect(ball_, brick_)) {
        // Destroy brick and update score on ball-brick collision
        brick_.destroy();
        score_.update(10);
    }
}
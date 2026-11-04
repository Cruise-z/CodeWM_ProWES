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
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction on paddle hit
            ball_.reverseVerticalDirection();
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score on collision
            brick_.destroy();
            score_.update(10);
        }
        
        // Move the paddle (simple AI - move towards ball)
        if (ball_.getX() < paddle_.getX()) {
            paddle_.moveLeft();
        } else {
            paddle_.moveRight();
        }
    }
    
    return 0;
}
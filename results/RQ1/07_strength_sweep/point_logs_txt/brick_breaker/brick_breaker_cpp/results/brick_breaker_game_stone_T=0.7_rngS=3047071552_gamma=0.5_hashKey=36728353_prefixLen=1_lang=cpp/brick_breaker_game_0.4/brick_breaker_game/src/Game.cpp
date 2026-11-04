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
 * @param brick Reference to a game brick
 * @param collision Reference to collision detection system
 * @param score Reference to score tracking system
 */
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

/**
 * @brief Run the main game loop
 * 
 * This method executes the primary game logic including:
 * - Updating ball position
 * - Updating paddle position
 * - Detecting collisions
 * - Handling brick destruction
 * - Updating score
 * 
 * @return int Exit code indicating success or failure
 */
int Game::run() {
    try {
        // Initialize game objects
        ball_.setPosition(400, 300);
        ball_.setVelocity(2.0f, 2.0f);
        paddle_.setPosition(350, 550);
        brick_.setPosition(300, 100);
        
        // Simple game loop
        for (int i = 0; i < 100; ++i) {
            // Move ball
            ball_.move();
            
            // Move paddle (simple AI for demo)
            if (i % 20 == 0) {
                paddle_.moveUp();
            } else if (i % 20 == 10) {
                paddle_.moveDown();
            }
            
            // Check collision with paddle
            if (collision_.detect(ball_, paddle_)) {
                // Reverse ball direction
                float new_dx = -ball_.getDx();
                float new_dy = -ball_.getDy();
                ball_.setVelocity(new_dx, new_dy);
            }
            
            // Check collision with brick
            if (collision_.detect(ball_, brick_)) {
                // Destroy brick
                brick_.destroy();
                
                // Update score
                score_.update(10);
                
                // Reverse ball direction
                float new_dx = -ball_.getDx();
                float new_dy = -ball_.getDy();
                ball_.setVelocity(new_dx, new_dy);
            }
            
            // Check if ball went out of bounds (simple boundary check)
            if (ball_.getY() < 0 || ball_.getY() > 600) {
                // Reset ball position
                ball_.setPosition(400, 300);
                ball_.setVelocity(2.0f, 2.0f);
            }
        }
        
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Game error: " << e.what() << std::endl;
        return 1;
    }
}
/*
 * Game.cpp
 *
 * Implementation of the Game class which orchestrates the Pong game.
 * This file contains the main game loop and coordinates between game components.
 */

#include "Game.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game() : ball(0.0f, 0.0f, 2.0f, -1.0f), paddle(50.0f, 200.0f, 10.0f, 50.0f) {
    // Initialize bricks
    for (int i = 0; i < 10; ++i) {
        bricks[i] = Brick(100.0f + i * 50.0f, 50.0f, 1);
    }
}

/**
 * @brief Run the main game loop
 *
 * This method starts the game loop where all game components are updated
 * and rendered until the game ends.
 */
void Game::run() {
    std::cout << "Starting Pong game..." << std::endl;
    
    // Simple game loop - in a real implementation this would have proper game loop timing
    // and rendering logic
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball.move();
        
        // Move the paddle (for demonstration purposes)
        if (i % 2 == 0) {
            paddle.moveUp(5.0f);
        } else {
            paddle.moveDown(5.0f);
        }
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball's Y velocity on paddle hit
            ball.setDy(-ball.getDy());
        }
        
        // Check if ball hits any bricks
        for (int j = 0; j < 10; ++j) {
            if (bricks[j].isAlive() && collision.detect(ball, bricks[j])) {
                // Destroy the brick
                bricks[j].destroy();
                
                // Update score
                score.update(10);
                
                // Reverse ball's Y velocity on brick hit
                ball.setDy(-ball.getDy());
                break;
            }
        }
        
        // Print current game state (for demonstration)
        std::cout << "Ball at (" << ball.getX() << ", " << ball.getY() 
                  << "), Score: " << score.getPoints() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score.getPoints() << std::endl;
}
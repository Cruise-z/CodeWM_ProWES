/*
 * Game.cpp
 *
 * Implementation file for the Game class which orchestrates the Pong game.
 * This file contains the main game loop and coordinates between game components.
 */

#include "Game.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game() : ball(100, 100, 2, -1), paddle(200, 200, 10, 50), score(0) {
    // Initialize bricks
    for (int i = 0; i < 10; ++i) {
        bricks[i] = Brick(50 + i * 60, 50, 1);
    }
}

/**
 * @brief Run the main game loop
 *
 * This method starts the game loop where all game components are updated
 * and rendered. The loop continues until the game ends.
 */
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Simple game loop - in a real implementation this would have proper game state management
    // and rendering logic
    while (true) {
        // Move the ball
        ball.move();
        
        // Move the paddle (for demonstration, move it slightly each frame)
        paddle.moveUp(0.1f);
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            // Reverse ball's Y velocity on collision with paddle
            ball.setDy(-ball.getDy());
        }
        
        // Check collision with bricks
        for (int i = 0; i < 10; ++i) {
            if (bricks[i].isAlive() && collision.detect(ball, bricks[i])) {
                // Destroy the brick
                bricks[i].destroy();
                
                // Update score
                score.update(10);
                
                // Reverse ball's Y velocity on collision with brick
                ball.setDy(-ball.getDy());
                break;
            }
        }
        
        // Simple end condition for demo purposes
        if (ball.getY() > 400) {  // Ball falls below screen
            std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
            break;
        }
        
        // Break loop for demo purposes - in a real implementation this would run continuously
        // or until some end condition is met
        break;
    }
}
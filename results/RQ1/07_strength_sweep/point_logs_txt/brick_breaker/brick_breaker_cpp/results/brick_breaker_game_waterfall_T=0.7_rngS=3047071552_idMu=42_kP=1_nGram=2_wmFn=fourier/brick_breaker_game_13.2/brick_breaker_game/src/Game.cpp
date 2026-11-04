/*
 * Game.cpp
 *
 * Implementation of the Game class that orchestrates the Pong game.
 * This file contains the main game loop and coordinates interactions
 * between game entities.
 */

#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

#include <iostream>
#include <vector>

/**
 * @brief Run the main game loop.
 *
 * Initializes the game state and enters the main loop where game updates
 * and rendering occur. The loop continues until the game is over.
 */
void Game::run() {
    // Initialize game entities
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Game loop
    bool running = true;
    while (running) {
        // Update ball position
        ball.move();
        
        // Update paddle position (for demonstration, we'll just move it up and down)
        static bool moveUp = true;
        if (moveUp) {
            paddle.moveUp();
        } else {
            paddle.moveDown();
        }
        // Toggle direction periodically
        static int counter = 0;
        counter++;
        if (counter > 100) {  // Change direction every 100 frames
            moveUp = !moveUp;
            counter = 0;
        }
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball's Y velocity on paddle hit
            float newDy = -ball.getDy();
            ball.setDy(newDy);
            
            // Update score
            score.update(10);
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick on collision
            brick.destroy();
            
            // Update score
            score.update(50);
        }
        
        // Simple win condition: if score reaches 100
        if (score.getPoints() >= 100) {
            std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
            running = false;
        }
        
        // For this simple demo, we'll just print the current state
        std::cout << "Ball at (" << ball.getX() << ", " << ball.getY() 
                  << "), Score: " << score.getPoints() << std::endl;
    }
}
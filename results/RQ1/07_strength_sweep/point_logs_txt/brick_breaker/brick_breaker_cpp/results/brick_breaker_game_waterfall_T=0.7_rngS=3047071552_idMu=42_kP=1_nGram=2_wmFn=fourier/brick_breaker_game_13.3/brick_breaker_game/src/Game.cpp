/*
 * Game.cpp
 *
 * Implementation of the Game class that orchestrates the Pong game.
 * This file implements the game lifecycle and coordinates between
 * all game components.
 */

#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"

#include <iostream>

/**
 * Run the main game loop.
 *
 * Initializes the game components and executes the main game loop
 * until the game ends. This method coordinates between the Ball,
 * Paddle, Brick, Collision, and Score components.
 *
 * @return int Exit status of the game execution
 */
int Game::run() {
    // Initialize game components
    Ball ball;
    Paddle paddle;
    Brick brick;
    Collision collision;
    Score score;
    
    // Set initial positions and properties
    ball.setX(400.0f);  // Center the ball horizontally
    ball.setY(300.0f);  // Center the ball vertically
    ball.setDx(2.0f);   // Move right
    ball.setDy(2.0f);   // Move down
    ball.setSpeed(2.0f);
    
    paddle.setX(50.0f);  // Position paddle on left side
    paddle.setY(250.0f); // Center paddle vertically
    paddle.setWidth(10.0f);
    paddle.setHeight(100.0f);
    paddle.setSpeed(5.0f);
    
    brick.setX(700.0f);  // Position brick on right side
    brick.setY(250.0f);  // Center brick vertically
    brick.setWidth(20.0f);
    brick.setHeight(20.0f);
    brick.setDestroyed(false);
    
    // Game loop
    bool running = true;
    while (running) {
        // Move the ball
        ball.move();
        
        // Move the paddle (for demonstration, move it up and down)
        static float paddleDirection = 1.0f;
        if (paddle.getY() <= 0 || paddle.getY() >= 500) {  // Boundary check
            paddleDirection *= -1.0f;
        }
        paddle.move(paddleDirection);
        
        // Detect collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball's horizontal direction on paddle hit
            ball.setDx(-ball.getDx());
            // Add some vertical velocity variation
            ball.setDy(ball.getDy() + 0.1f);
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy the brick
            brick.destroy();
            // Reverse ball's vertical direction
            ball.setDy(-ball.getDy());
            // Update score
            score.update(10);
        }
        
        // Wall collision detection
        if (collision.detectWallCollision(ball, 800.0f, 600.0f)) {
            // Reverse vertical direction on top/bottom wall collision
            ball.setDy(-ball.getDy());
        }
        
        // Check if ball went past paddle (game over condition)
        if (ball.getX() < 0) {
            std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
            running = false;
        }
        
        // Break loop for demonstration purposes (in a real game, this would run continuously)
        // This is just a simplified demonstration loop
        break;
    }
    
    return 0;
}
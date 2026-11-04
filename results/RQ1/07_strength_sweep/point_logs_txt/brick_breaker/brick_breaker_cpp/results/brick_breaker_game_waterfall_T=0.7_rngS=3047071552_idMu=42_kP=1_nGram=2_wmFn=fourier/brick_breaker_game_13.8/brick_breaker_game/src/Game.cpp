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
 * Initializes the game components and executes the main
 * game loop until the game ends.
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
    
    // Set initial positions
    ball.set_position(400, 300);
    ball.set_velocity(2.0f, 2.0f);
    paddle.set_position(50, 250);
    brick.set_position(300, 100);
    
    std::cout << "Starting Pong game..." << std::endl;
    
    // Simple game loop - in a real implementation this would be more sophisticated
    // with proper game state management, input handling, etc.
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball.move();
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            ball.reverse_x_velocity();
            std::cout << "Ball hit paddle!" << std::endl;
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            brick.destroy();
            ball.reverse_y_velocity();
            score.update(10);
            std::cout << "Ball hit brick! Score: " << score.get_score() << std::endl;
        }
        
        // Display current state (for demonstration purposes)
        std::cout << "Ball at (" << ball.get_x() << ", " << ball.get_y() << ")" << std::endl;
        std::cout << "Brick destroyed: " << (brick.is_destroyed() ? "yes" : "no") << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score.get_score() << std::endl;
    
    return 0;
}
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

int Game::run() {
    // Main game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            collision_.handlePaddleCollision(ball_);
        }
        
        if (collision_.detect(ball_, brick_)) {
            collision_.handleBrickCollision(ball_, brick_);
            score_.update(10); // Add points for destroying a brick
        }
        
        // Simple game over condition (ball falls below paddle)
        if (ball_.getY() > 600) { // Assuming window height is 600
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            break;
        }
        
        // In a real implementation, you would have proper game loop timing here
        // For this exercise, we'll just simulate a few iterations
        static int frameCount = 0;
        if (++frameCount > 1000) { // Stop after 1000 frames for demo purposes
            std::cout << "Game ended normally. Final Score: " << score_.getScore() << std::endl;
            break;
        }
    }
    
    return 0;
}
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, 
           Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), 
      collision_(collision), score_(score) {}

int Game::run() {
    // Initialize game objects
    ball_.reset();
    paddle_.reset();
    brick_.reset();
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Move paddle (in a real game, this would be controlled by user input)
        // For testing purposes, we'll just move it slightly
        paddle_.moveUp();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            collision_.respondToPaddleCollision(ball_, paddle_);
        }
        
        if (collision_.detect(ball_, brick_)) {
            collision_.respondToBrickCollision(ball_, brick_);
            score_.update(10); // Add points for destroying a brick
        }
        
        // Simple exit condition for testing - when ball goes off screen
        if (ball_.getY() > 600) { // Assuming screen height is 600
            break;
        }
    }
    
    return 0;
}
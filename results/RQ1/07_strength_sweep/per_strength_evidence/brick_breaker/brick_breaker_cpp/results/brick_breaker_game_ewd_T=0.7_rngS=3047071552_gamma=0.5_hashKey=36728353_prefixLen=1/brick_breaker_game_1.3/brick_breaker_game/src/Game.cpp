#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball_.reset(5, 5);
    paddle_.reset();
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.setDy(-ball_.getDy());
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick and update score when ball hits it
            brick_.destroy();
            score_.update(50);
        }
        
        // Simple boundary checking for ball
        if (ball_.getX() <= 0 || ball_.getX() >= 800) {
            ball_.setDx(-ball_.getDx());
        }
        
        if (ball_.getY() <= 0) {
            ball_.setDy(-ball_.getDy());
        }
        
        // Check if ball goes below paddle (game over condition)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            break;
        }
        
        // For demonstration purposes, we'll just run a few iterations
        // In a real game, this would be replaced with proper game loop logic
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 100) {
            break;
        }
    }
}
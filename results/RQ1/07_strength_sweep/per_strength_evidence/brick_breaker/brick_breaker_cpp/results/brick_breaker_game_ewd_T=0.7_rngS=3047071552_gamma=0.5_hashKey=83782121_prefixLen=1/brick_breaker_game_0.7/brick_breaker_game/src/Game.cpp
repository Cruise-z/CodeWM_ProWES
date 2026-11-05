#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

void Game::run() {
    std::cout << "Starting Pong game..." << std::endl;
    
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(2.0f, -2.0f);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    
    // Main game loop
    while (true) {
        // Move ball
        ball_.move();
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseYVelocity();
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.reverseYVelocity();
            score_.update(50);
        }
        
        // Simple boundary checking for ball
        if (ball_.getX() <= 0 || ball_.getX() >= 800) {
            ball_.reverseXVelocity();
        }
        
        if (ball_.getY() <= 0) {
            ball_.reverseYVelocity();
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball_.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score_.getScore() << std::endl;
            break;
        }
        
        // For demonstration purposes, we'll just run a few iterations
        // In a real implementation, this would be replaced with proper game loop timing
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 1000) {
            std::cout << "Game running... Score: " << score_.getScore() << std::endl;
            frame_count = 0;
        }
    }
}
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
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_.move();
        
        // Check collision with paddle
        if (collision_.detect(ball_, paddle_)) {
            ball_.reverseY();
            score_.update(10);
        }
        
        // Check collision with brick
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            ball_.reverseY();
            score_.update(50);
        }
        
        // Check if ball goes out of bounds
        if (ball_.getY() > 600 || ball_.getY() < 0) {
            ball_.reverseY();
        }
        
        // Check if ball goes left or right
        if (ball_.getX() > 800 || ball_.getX() < 0) {
            ball_.reverseX();
        }
        
        // Move paddle (for demonstration purposes)
        if (i % 10 == 0) {
            paddle_.moveRight();
        }
        if (i % 20 == 0) {
            paddle_.moveLeft();
        }
        
        // Display current score
        std::cout << "Score: " << score_.getPoints() << std::endl;
    }
    
    std::cout << "Game over! Final score: " << score_.getPoints() << std::endl;
}
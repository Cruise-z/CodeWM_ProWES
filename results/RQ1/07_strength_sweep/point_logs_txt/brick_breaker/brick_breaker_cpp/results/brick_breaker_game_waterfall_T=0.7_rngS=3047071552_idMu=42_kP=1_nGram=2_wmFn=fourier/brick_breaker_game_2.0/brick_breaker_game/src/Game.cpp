#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

void Game::run() {
    // Initialize game entities
    Ball ball(100, 100, 5, 5);
    Paddle paddle(100, 150, 100, 20);
    Brick brick(50, 50, 20, 20);
    Collision collision;
    Score score;
    
    // Simple game loop for demonstration
    std::cout << "Starting game...\n";
    
    // Move ball and check for collisions
    ball.move();
    
    // Check collision between ball and paddle
    if (collision.detect(ball, paddle)) {
        std::cout << "Ball hit paddle!\n";
    }
    
    // Check collision between ball and brick
    if (collision.detect(ball, brick)) {
        std::cout << "Ball hit brick!\n";
        brick.destroy();
        score.update(10);
    }
    
    // Display current score
    std::cout << "Current score: " << score.getPoints() << "\n";
    
    std::cout << "Game ended.\n";
}
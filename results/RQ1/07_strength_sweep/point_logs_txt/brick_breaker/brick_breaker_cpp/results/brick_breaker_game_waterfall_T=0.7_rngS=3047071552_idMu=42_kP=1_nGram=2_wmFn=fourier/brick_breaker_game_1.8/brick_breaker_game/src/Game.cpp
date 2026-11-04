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
    Brick brick(200, 100, 50, 20);
    Collision collision;
    Score score;
    
    // Game loop
    std::cout << "Starting game..." << std::endl;
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball.move();
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            std::cout << "Ball hit paddle!" << std::endl;
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            std::cout << "Ball hit brick!" << std::endl;
            brick.destroy();
            score.update(10);
        }
        
        // Update score display
        std::cout << "Current score: " << score.getPoints() << std::endl;
    }
    
    std::cout << "Game over!" << std::endl;
}
#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& b, Paddle& p, Brick& br, Collision& c, Score& s)
    : ball(b), paddle(p), brick(br), collision(c), score(s) {}

// Destructor implementation
Game::~Game() = default;

// Run method implementation
void Game::run() {
    // Initialize game objects
    ball.setPosition(400, 300);
    ball.setVelocity(2.0f, -2.0f);
    paddle.setPosition(370, 550);
    brick.setPosition(325, 100);
    
    std::cout << "Game started!" << std::endl;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball.move();
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            ball.reverseY();
            score.update(10);
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            brick.destroy();
            ball.reverseY();
            score.update(20);
        }
        
        // Check if ball goes out of bounds
        if (ball.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score.getScore() << std::endl;
            break;
        }
        
        // Print current score
        std::cout << "Score: " << score.getScore() << std::endl;
    }
}
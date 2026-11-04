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
    paddle.setPosition(350, 550);
    paddle.setSize(100, 10);
    paddle.setSpeed(5.0f);
    brick.setPosition(300, 100);
    brick.setSize(80, 20);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball.move();
        
        // Check collision between ball and paddle
        if (collision.detect(ball, paddle)) {
            // Reverse ball's vertical direction
            ball.setVelocity(ball.getDX(), -ball.getDY());
        }
        
        // Check collision between ball and brick
        if (collision.detect(ball, brick)) {
            // Reverse ball's vertical direction
            ball.setVelocity(ball.getDX(), -ball.getDY());
            // Destroy brick
            brick.destroy();
            // Update score
            score.update(10);
        }
        
        // Move paddle (simple AI for demo purposes)
        if (i % 10 == 0) {
            paddle.moveRight();
        } else if (i % 15 == 0) {
            paddle.moveLeft();
        }
        
        // Print current score for demonstration
        std::cout << "Score: " << score.getScore() << std::endl;
    }
}
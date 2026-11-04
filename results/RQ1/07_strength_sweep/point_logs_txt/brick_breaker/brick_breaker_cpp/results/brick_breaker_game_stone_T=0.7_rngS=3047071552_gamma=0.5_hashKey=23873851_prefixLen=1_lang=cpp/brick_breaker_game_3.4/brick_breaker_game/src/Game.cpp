#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

// Game loop implementation
void Game::run() {
    // Initialize game components
    ball.setPosition(400, 300);
    ball.setVelocity(2.0f, -2.0f);
    paddle.setPosition(350, 550);
    brick.setPosition(300, 100);
    
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball.move();
        
        // Check for collisions
        if (Collision::detect(ball, paddle)) {
            ball.reverseYDirection();
            score.update(10);
        }
        
        if (Collision::detect(ball, brick)) {
            brick.destroy();
            ball.reverseYDirection();
            score.update(50);
        }
        
        // Move the paddle (simple AI for demo purposes)
        if (i % 20 == 0) {
            paddle.moveLeft();
        } else if (i % 20 == 10) {
            paddle.moveRight();
        }
        
        // Check if ball goes out of bounds
        if (ball.getY() > 600 || ball.getY() < 0) {
            break;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score.getScore() << std::endl;
}
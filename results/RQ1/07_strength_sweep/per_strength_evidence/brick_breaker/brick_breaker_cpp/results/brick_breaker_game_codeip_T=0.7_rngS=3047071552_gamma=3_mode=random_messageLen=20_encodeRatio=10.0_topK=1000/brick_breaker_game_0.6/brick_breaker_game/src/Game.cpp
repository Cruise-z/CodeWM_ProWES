#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball(ball), paddle(paddle), brick(brick), collision(collision), score(score) {}

int Game::run() {
    // Initialize game objects
    ball.setPosition(400, 300);
    ball.setVelocity(2.0f, -2.0f);
    paddle.setPosition(350, 550);
    brick.setPosition(300, 100);
    
    // Main game loop
    while (true) {
        // Move ball
        ball.move();
        
        // Check for collisions
        if (collision.detectWallCollision(ball, 800, 600)) {
            // Handle wall collision
            if (ball.getX() <= ball.getRadius() || ball.getX() >= 800 - ball.getRadius()) {
                ball.reverseX();
            }
            if (ball.getY() <= ball.getRadius()) {
                ball.reverseY();
            }
            // Ball hits bottom - game over
            if (ball.getY() >= 600 - ball.getRadius()) {
                std::cout << "Game Over! Final Score: " << score.getScore() << std::endl;
                break;
            }
        }
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            ball.reverseY();
            // Add some angle based on where ball hits paddle
            float hitPosition = (ball.getX() - paddle.getX()) / paddle.getWidth();
            ball.setVelocity(4.0f * (hitPosition - 0.5f), -std::abs(ball.getVy()));
        }
        
        // Check collision with brick
        if (!brick.isDestroyed() && collision.detect(ball, brick)) {
            brick.destroy();
            ball.reverseY();
            score.update(10);
        }
        
        // Simple game logic - move paddle based on user input (simulated)
        // In a real implementation, this would be handled by input system
        
        // For demo purposes, we'll just simulate paddle movement
        static int paddleMoveCounter = 0;
        paddleMoveCounter++;
        if (paddleMoveCounter % 10 == 0) {
            paddle.moveRight();
        }
        if (paddleMoveCounter % 20 == 0) {
            paddle.moveLeft();
        }
        
        // Break condition for demo
        if (score.getScore() >= 100) {
            std::cout << "You Win! Final Score: " << score.getScore() << std::endl;
            break;
        }
    }
    
    return 0;
}
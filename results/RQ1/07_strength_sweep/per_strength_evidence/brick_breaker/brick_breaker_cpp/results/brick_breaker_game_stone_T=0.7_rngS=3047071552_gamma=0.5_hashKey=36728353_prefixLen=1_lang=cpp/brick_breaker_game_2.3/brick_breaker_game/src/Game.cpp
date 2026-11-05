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
    brick.setPosition(200, 100);
    
    // Main game loop
    while (true) {
        // Move the ball
        ball.move();
        
        // Check for collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball direction on paddle hit
            ball.setVelocity(ball.getVelocityX(), -ball.getVelocityY());
        }
        
        if (collision.detect(ball, brick)) {
            // Destroy brick and update score
            brick.destroy();
            score.update(10);
            
            // Reverse ball direction on brick hit
            ball.setVelocity(ball.getVelocityX(), -ball.getVelocityY());
        }
        
        // Simple boundary checking for ball
        if (ball.getX() <= 0 || ball.getX() >= 800) {
            ball.setVelocity(-ball.getVelocityX(), ball.getVelocityY());
        }
        
        if (ball.getY() <= 0) {
            ball.setVelocity(ball.getVelocityX(), -ball.getVelocityY());
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball.getY() > 600) {
            std::cout << "Game Over! Final Score: " << score.getPoints() << std::endl;
            break;
        }
        
        // Break condition for demo purposes
        // In a real game, this would be replaced with proper game state management
        if (score.getPoints() >= 100) {
            std::cout << "You Win! Final Score: " << score.getPoints() << std::endl;
            break;
        }
    }
}
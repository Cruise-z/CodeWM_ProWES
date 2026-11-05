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
Game::~Game() {}

// Run method implementation
void Game::run() {
    std::cout << "Starting Pong game..." << std::endl;
    
    // Game loop
    while (true) {
        // Move the ball
        ball.move();
        
        // Move the paddle (for demonstration, we'll just move it left/right)
        // In a real implementation, this would be controlled by input
        static bool moving_right = true;
        if (moving_right) {
            paddle.moveRight();
        } else {
            paddle.moveLeft();
        }
        moving_right = !moving_right;
        
        // Check for collisions
        if (Collision::detectBallPaddle(ball, paddle)) {
            Collision::handleBallPaddleCollision(ball, paddle);
        }
        
        if (Collision::detectBallBrick(ball, brick)) {
            Collision::handleBallBrickCollision(ball, brick);
            score.update(10); // Update score when brick is hit
        }
        
        // Break condition for demo purposes
        if (score.getPoints() >= 100) {
            break;
        }
        
        // Simple delay for demonstration
        // In a real implementation, this would be replaced with proper game timing
        for (volatile int i = 0; i < 1000000; ++i) {}
    }
    
    std::cout << "Game ended! Final score: " << score.getPoints() << std::endl;
}
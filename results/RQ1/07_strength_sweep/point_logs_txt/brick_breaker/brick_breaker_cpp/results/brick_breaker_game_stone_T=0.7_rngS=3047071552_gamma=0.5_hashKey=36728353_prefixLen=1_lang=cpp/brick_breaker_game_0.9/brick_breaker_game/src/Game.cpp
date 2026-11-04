#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>
#include <vector>

// Constructor implementation
Game::Game() : ball(), paddle(), brick(), collision(), score() {}

// Destructor implementation
Game::~Game() = default;

// Main game loop
void Game::run() {
    const float screenWidth = 800.0f;
    const float screenHeight = 600.0f;
    
    // Initialize game objects
    ball.updatePosition(400.0f, 300.0f);
    ball.updateVelocity(2.0f, -2.0f);
    paddle.updatePosition(350.0f, 550.0f);
    brick.updatePosition(360.0f, 100.0f);
    
    std::cout << "Starting Pong game...\n";
    
    // Simple game loop for demonstration
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball.move();
        
        // Check collisions
        if (Collision::detectBallWall(ball, screenWidth, screenHeight)) {
            // Reverse ball direction on wall collision
            ball.updateVelocity(-ball.getDX(), ball.getDY());
        }
        
        if (Collision::detectBallPaddle(ball, paddle)) {
            // Reverse ball direction on paddle collision
            ball.updateVelocity(ball.getDX(), -ball.getDY());
        }
        
        if (Collision::detectBallBrick(ball, brick)) {
            // Destroy brick and update score
            brick.destroy();
            score.update(10);
            std::cout << "Brick destroyed! Score: " << score.getPoints() << "\n";
        }
        
        // Move paddle (simple AI for demo)
        if (i % 20 == 0) {
            paddle.moveLeft();
        }
        
        // Print game state
        std::cout << "Ball position: (" << ball.getX() << ", " << ball.getY() << ")\n";
        std::cout << "Paddle position: (" << paddle.getX() << ", " << paddle.getY() << ")\n";
        std::cout << "Brick destroyed: " << (brick.isDestroyed() ? "yes" : "no") << "\n";
        std::cout << "Score: " << score.getPoints() << "\n\n";
        
        // Break if brick is destroyed
        if (brick.isDestroyed()) {
            break;
        }
    }
    
    std::cout << "Game ended. Final score: " << score.getPoints() << "\n";
}
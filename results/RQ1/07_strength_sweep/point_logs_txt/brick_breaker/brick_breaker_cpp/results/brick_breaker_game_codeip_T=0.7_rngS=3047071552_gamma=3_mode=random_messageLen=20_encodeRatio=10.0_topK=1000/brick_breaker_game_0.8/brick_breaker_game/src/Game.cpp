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
    // Initialize game components
    ball.setPosition(400, 300);
    ball.setVelocity(2, -2);
    paddle.setPosition(350, 550);
    brick.setPosition(200, 100);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball.move();
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            // Reverse ball's vertical velocity
            int new_dy = -ball.getVelocityY();
            ball.setVelocity(ball.getVelocityX(), new_dy);
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            // Destroy brick
            brick.destroy();
            
            // Update score
            score.update(10);
            
            // Reverse ball's vertical velocity
            int new_dy = -ball.getVelocityY();
            ball.setVelocity(ball.getVelocityX(), new_dy);
        }
        
        // Move paddle (simple AI for demo)
        if (i % 10 == 0) {
            paddle.moveRight();
        }
        
        // Print game state for debugging
        std::cout << "Ball position: (" << ball.getPositionX() << ", " << ball.getPositionY() << ")\n";
        std::cout << "Paddle position: (" << paddle.getPositionX() << ", " << paddle.getPositionY() << ")\n";
        std::cout << "Brick destroyed: " << (brick.isDestroyed() ? "Yes" : "No") << "\n";
        std::cout << "Score: " << score.getScore() << "\n\n";
    }
}
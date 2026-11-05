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

// Game run method implementation
void Game::run() {
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Initialize game objects
    ball.setPosition(400, 300);
    ball.setVelocity(2, -2);
    paddle.setPosition(350, 550);
    brick.setPosition(200, 100);
    
    // Game loop
    bool running = true;
    while (running) {
        // Move ball
        ball.move();
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            // Reverse ball's vertical direction
            int newDy = -ball.getDy();
            ball.setVelocity(ball.getDx(), newDy);
            
            // Update score
            score.update(10);
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            // Destroy brick
            brick.destroy();
            
            // Reverse ball's vertical direction
            int newDy = -ball.getDy();
            ball.setVelocity(ball.getDx(), newDy);
            
            // Update score
            score.update(50);
        }
        
        // Simple win condition: if brick is destroyed
        if (brick.isDestroyed()) {
            std::cout << "Brick destroyed! Final score: " << score.getPoints() << std::endl;
            running = false;
        }
        
        // Simple boundary check (for demonstration)
        if (ball.getY() <= 0 || ball.getY() >= 600) {
            int newDy = -ball.getDy();
            ball.setVelocity(ball.getDx(), newDy);
        }
        
        // Break condition for demo purposes
        if (ball.getY() > 600) {
            std::cout << "Game Over! Final score: " << score.getPoints() << std::endl;
            running = false;
        }
    }
}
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
    ball.setVelocity(3, -3);
    paddle.setPosition(350, 550);
    brick.setPosition(300, 100);
    brick.setSize(100, 20);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball.move();
        
        // Move paddle (simple AI)
        if (ball.getX() > paddle.getX() + paddle.getWidth() / 2) {
            paddle.move(5);
        } else if (ball.getX() < paddle.getX() + paddle.getWidth() / 2) {
            paddle.move(-5);
        }
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            // Reverse ball direction
            ball.setVelocity(ball.getDX(), -ball.getDY());
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            brick.destroy();
            // Reverse ball direction
            ball.setVelocity(ball.getDX(), -ball.getDY());
            // Update score
            score.update(10);
        }
        
        // Check if ball goes out of bounds
        if (ball.getY() > 600 || ball.getY() < 0) {
            ball.setVelocity(ball.getDX(), -ball.getDY());
        }
        
        // Check if ball goes out of horizontal bounds
        if (ball.getX() > 800 || ball.getX() < 0) {
            ball.setVelocity(-ball.getDX(), ball.getDY());
        }
        
        // Check if brick is destroyed
        if (brick.isDestroyed()) {
            break;
        }
    }
}
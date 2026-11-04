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

// Game run method implementation
void Game::run() {
    // Initialize game objects
    ball.setPosition(400, 300);
    ball.setVelocity(2.0f, -2.0f);
    paddle.setPosition(350, 550);
    brick.setPosition(100, 100);
    brick.setDestroyed(false);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball.move();
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            // Reverse ball direction
            auto velocity = ball.getVelocity();
            ball.setVelocity(velocity.first, -velocity.second);
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick) && !brick.isDestroyed()) {
            // Destroy brick
            brick.setDestroyed(true);
            
            // Update score
            score.update(10);
            
            // Reverse ball direction
            auto velocity = ball.getVelocity();
            ball.setVelocity(velocity.first, -velocity.second);
        }
        
        // Move paddle (simple AI)
        if (i % 10 == 0) {
            paddle.moveRight();
        }
    }
}
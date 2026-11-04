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
    ball.setVelocity(5, 5);
    paddle.setPosition(350, 550);
    brick.setPosition(300, 100);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball.move();
        
        // Check collision with paddle
        if (collision.detect(ball, paddle)) {
            // Reverse ball's vertical velocity on paddle hit
            ball.setVelocity(ball.getDX(), -ball.getDY());
        }
        
        // Check collision with brick
        if (collision.detect(ball, brick)) {
            // Destroy brick
            brick.destroy();
            
            // Update score
            score.update(10);
            
            // Reverse ball's vertical velocity on brick hit
            ball.setVelocity(ball.getDX(), -ball.getDY());
        }
        
        // Check if ball goes below paddle
        if (ball.getY() > 600) {
            std::cout << "Game Over!" << std::endl;
            break;
        }
        
        // Check if brick is destroyed
        if (!brick.isAlive()) {
            std::cout << "Brick destroyed! Score: " << score.getValue() << std::endl;
            break;
        }
    }
}
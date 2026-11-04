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
    std::cout << "Starting Pong game..." << std::endl;
    
    // Initialize game objects
    ball.updatePosition(400.0f, 300.0f);
    ball.updateVelocity(2.0f, -2.0f);
    paddle.updatePosition(350.0f, 550.0f);
    brick.updatePosition(300.0f, 100.0f);
    
    // Main game loop
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball.move();
        
        // Move paddle (simulate user input)
        if (i % 2 == 0) {
            paddle.moveRight();
        } else {
            paddle.moveLeft();
        }
        
        // Check collisions
        if (collision.detect(ball, paddle)) {
            // Reverse ball direction when hitting paddle
            ball.updateVelocity(ball.getDx(), -ball.getDy());
            score.update(10);
        }
        
        if (collision.detect(ball, brick)) {
            brick.destroy();
            score.update(50);
        }
        
        // Print current state
        std::cout << "Ball position: (" << ball.getX() << ", " << ball.getY() << ")" << std::endl;
        std::cout << "Paddle position: (" << paddle.getX() << ", " << paddle.getY() << ")" << std::endl;
        std::cout << "Brick destroyed: " << (brick.isDestroyed() ? "yes" : "no") << std::endl;
        std::cout << "Score: " << score.getPoints() << std::endl;
        std::cout << "---" << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score.getPoints() << std::endl;
}
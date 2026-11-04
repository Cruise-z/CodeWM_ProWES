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
    std::cout << "Starting Pong Game..." << std::endl;
    
    // Simple game loop for demonstration
    for (int i = 0; i < 5; ++i) {
        // Move the ball
        ball.move();
        
        // Move the paddle (simple example)
        if (i % 2 == 0) {
            paddle.moveRight();
        } else {
            paddle.moveLeft();
        }
        
        // Check collision between ball and paddle
        if (collision.detect(ball, paddle)) {
            std::cout << "Ball hit paddle!" << std::endl;
        }
        
        // Check collision between ball and brick
        if (collision.detect(ball, brick)) {
            std::cout << "Ball hit brick!" << std::endl;
            brick.destroy();
            score.update(10);
        }
    }
    
    std::cout << "Game ended. Final score: " << score.getPoints() << std::endl;
}
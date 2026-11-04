#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

Game::~Game() = default;

void Game::run() {
    // Game loop
    while (true) {
        // Move the ball
        ball_.move();
        
        // Move the paddle (in a real game, this would be controlled by user input)
        // For this test, we'll just move it manually
        paddle_.moveRight();
        
        // Check for collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_.setDx(-ball_.getDx());
            // Update score
            score_.update(10);
        }
        
        if (collision_.detect(ball_, brick_)) {
            // Destroy brick when hit
            brick_.destroy();
            // Update score
            score_.update(50);
        }
        
        // Simple exit condition for testing
        if (ball_.getY() > 400) {  // Ball goes below screen
            break;
        }
    }
}
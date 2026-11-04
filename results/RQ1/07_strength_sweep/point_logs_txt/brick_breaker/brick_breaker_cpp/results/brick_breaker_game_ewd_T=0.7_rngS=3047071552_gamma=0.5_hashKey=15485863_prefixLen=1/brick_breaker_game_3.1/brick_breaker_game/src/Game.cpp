#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball), paddle_(paddle), brick_(brick), collision_(collision), score_(score) {}

// Destructor implementation
Game::~Game() = default;

// Game run method implementation
void Game::run() {
    // Initialize game objects
    ball_.setPosition(400, 300);
    ball_.setVelocity(3, -3);
    paddle_.setPosition(350, 550);
    brick_.setPosition(300, 100);
    brick_.restore();
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball_.move();
        
        // Move the paddle (simple AI - always move towards ball)
        if (paddle_.getX() + paddle_.getWidth()/2 < ball_.getX()) {
            paddle_.moveRight(800);
        } else if (paddle_.getX() + paddle_.getWidth()/2 > ball_.getX()) {
            paddle_.moveLeft();
        }
        
        // Check collisions
        if (collision_.detect(ball_, paddle_)) {
            // Reverse ball's vertical direction
            ball_.setVelocity(ball_.getDx(), -ball_.getDy());
        }
        
        if (collision_.detect(ball_, brick_)) {
            brick_.destroy();
            score_.update(10);
            // Reset ball position after hit
            ball_.setPosition(400, 300);
            ball_.setVelocity(3, -3);
        }
        
        // Simple boundary checking for ball
        if (ball_.getX() <= 0 || ball_.getX() >= 800) {
            ball_.setVelocity(-ball_.getDx(), ball_.getDy());
        }
        if (ball_.getY() <= 0) {
            ball_.setVelocity(ball_.getDx(), -ball_.getDy());
        }
        if (ball_.getY() >= 600) {
            // Reset ball position if it goes below screen
            ball_.setPosition(400, 300);
            ball_.setVelocity(3, -3);
        }
        
        // Break condition for demo purposes
        if (brick_.isDestroyed()) {
            break;
        }
    }
}
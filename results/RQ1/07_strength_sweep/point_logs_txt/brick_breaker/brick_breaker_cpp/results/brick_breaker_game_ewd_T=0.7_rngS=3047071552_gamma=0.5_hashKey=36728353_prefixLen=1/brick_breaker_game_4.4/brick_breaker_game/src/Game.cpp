#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score)
    : ball_(ball),
      paddle_(paddle),
      brick_(brick),
      collision_(collision),
      score_(score) {}

Game::~Game() = default;

void Game::run() {
    // Initialize game objects
    ball_.reset();
    paddle_.reset();
    brick_.reset();
    score_.update(0);
    
    // Game loop
    bool running = true;
    while (running) {
        // Handle input (placeholder for actual input handling)
        // For this implementation, we'll just move the paddle up and down
        static bool moveUp = true;
        if (moveUp) {
            paddle_.moveUp();
        } else {
            paddle_.moveDown();
        }
        moveUp = !moveUp;
        
        // Move ball
        ball_.move();
        
        // Check collisions
        if (collision_.detectBallPaddle(ball_, paddle_)) {
            // Reverse ball direction
            ball_.setDx(-ball_.getDx());
        }
        
        if (collision_.detectBallBrick(ball_, brick_)) {
            // Destroy brick and update score
            brick_.destroy();
            score_.update(10);
        }
        
        if (collision_.detectBallWall(ball_, 800.0f, 600.0f)) {
            // Reverse ball direction when hitting wall
            if (ball_.getY() <= 0 || ball_.getY() >= 600.0f) {
                ball_.setDy(-ball_.getDy());
            }
            if (ball_.getX() <= 0 || ball_.getX() >= 800.0f) {
                ball_.setDx(-ball_.getDx());
            }
        }
        
        // Check if game should end (placeholder for game over condition)
        if (brick_.isDestroyed()) {
            running = false;
        }
        
        // For demonstration purposes, break after a few iterations
        static int frameCount = 0;
        frameCount++;
        if (frameCount > 100) {
            running = false;
        }
    }
    
    std::cout << "Final score: " << score_.getScore() << std::endl;
}
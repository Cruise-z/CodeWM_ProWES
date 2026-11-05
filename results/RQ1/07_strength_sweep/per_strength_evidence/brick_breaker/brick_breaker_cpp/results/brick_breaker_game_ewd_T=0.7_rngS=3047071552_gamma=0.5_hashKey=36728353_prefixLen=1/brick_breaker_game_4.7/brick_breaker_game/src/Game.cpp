#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

void Game::run() {
    // Basic game loop - in a real implementation this would be more complex
    // and handle input, timing, rendering, etc.
    
    // Initialize game state
    ball_->setX(400.0f);  // Center the ball horizontally
    ball_->setY(300.0f);  // Center the ball vertically
    ball_->setVelocityX(2.0f);  // Set initial horizontal velocity
    ball_->setVelocityY(2.0f);  // Set initial vertical velocity
    
    paddle_->setX(50.0f);   // Position paddle on left side
    paddle_->setY(250.0f);  // Center paddle vertically
    
    brick_->setX(700.0f);   // Position brick on right side
    brick_->setY(250.0f);   // Center brick vertically
    
    // Simulate a few game ticks
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detectBallWalls(*ball_, 600.0f)) {
            ball_->reverseYVelocity();
        }
        
        if (collision_->detectBallPaddle(*ball_, *paddle_)) {
            ball_->reverseXVelocity();
        }
        
        if (collision_->detectBallBrick(*ball_, *brick_)) {
            brick_->destroy();
            score_->update(10);
            // Reset ball position after brick is hit
            ball_->setX(400.0f);
            ball_->setY(300.0f);
        }
    }
}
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
      score_(new Score()),
      is_running_(true) {
    // Initialize game objects with default positions
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(350, 550);
    brick_->setPosition(200, 100);
}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Main game loop
    while (is_running_) {
        // Update game objects
        ball_->move();
        paddle_->moveRight(); // Example movement, in real game this would be controlled by input
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float dx = ball_->getDx();
            float dy = ball_->getDy();
            ball_->setVelocity(dx, -dy);
            
            // Update score
            score_->update(10);
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            // Destroy brick and reverse ball's vertical velocity
            brick_->destroy();
            float dx = ball_->getDx();
            float dy = ball_->getDy();
            ball_->setVelocity(dx, -dy);
            
            // Update score
            score_->update(50);
        }
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            // Reverse ball's horizontal velocity on side wall collision
            float dx = ball_->getDx();
            float dy = ball_->getDy();
            ball_->setVelocity(-dx, dy);
        }
        
        // Check if ball is out of bounds (game over condition)
        if (ball_->getY() > 600) {
            is_running_ = false;
            std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
        }
        
        // Break the loop for this example - in a real implementation this would be replaced with proper timing
        break;
    }
    
    return 0;
}
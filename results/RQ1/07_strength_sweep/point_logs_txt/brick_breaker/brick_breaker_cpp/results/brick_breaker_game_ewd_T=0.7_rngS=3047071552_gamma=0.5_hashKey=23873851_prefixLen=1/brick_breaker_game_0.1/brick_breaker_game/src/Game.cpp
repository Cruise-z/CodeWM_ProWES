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
      is_running_(false) {
}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Initialize game objects
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(350, 550);
    brick_->setPosition(200, 100);
    
    is_running_ = true;
    
    // Simple game loop
    while (is_running_) {
        // Move ball
        ball_->move();
        
        // Check collisions
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            float dx = ball_->getDx();
            float dy = ball_->getDy();
            ball_->setVelocity(dx, -dy);
            
            // Update score
            score_->update(10);
        }
        
        // Check brick collision
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            // Reverse ball's vertical velocity on brick hit
            float dx = ball_->getDx();
            float dy = ball_->getDy();
            ball_->setVelocity(dx, -dy);
            
            // Update score
            score_->update(50);
        }
        
        // Check boundary collision
        if (collision_->detectBoundary(*ball_, 800, 600)) {
            // Reverse ball's horizontal velocity on side boundary hit
            float dx = ball_->getDx();
            float dy = ball_->getDy();
            ball_->setVelocity(-dx, dy);
        }
        
        // Break condition for demo purposes
        if (score_->getPoints() >= 100) {
            is_running_ = false;
        }
        
        // In a real game, this would be replaced with actual game loop timing
        // For now, just break after a few iterations to prevent infinite loop
        static int frame_count = 0;
        frame_count++;
        if (frame_count > 100) {
            is_running_ = false;
        }
    }
    
    std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
    return 0;
}
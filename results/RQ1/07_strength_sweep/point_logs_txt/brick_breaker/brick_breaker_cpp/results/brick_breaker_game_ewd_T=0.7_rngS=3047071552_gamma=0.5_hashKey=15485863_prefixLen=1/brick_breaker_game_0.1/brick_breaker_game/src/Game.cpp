#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

// Constructor implementation
Game::Game() : ball_(new Ball()), paddle_(new Paddle()), brick_(new Brick()),
               collision_(new Collision()), score_(new Score()) {
}

// Destructor implementation
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

// Run method implementation
int Game::run() {
    // Initialize game objects
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, 2.0f);
    paddle_->setPosition(50, 250);
    brick_->setPosition(300, 100);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_->move();
        
        // Check collisions
        if (collision_->detectWallCollision(*ball_, 600)) {
            ball_->reverseVelocityY();
        }
        
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVelocityX();
        }
        
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            score_->update(10);
        }
        
        // Move paddle (simple AI for demo purposes)
        if (i % 20 == 0) {
            paddle_->moveDown();
        } else if (i % 20 == 10) {
            paddle_->moveUp();
        }
    }
    
    return 0;
}
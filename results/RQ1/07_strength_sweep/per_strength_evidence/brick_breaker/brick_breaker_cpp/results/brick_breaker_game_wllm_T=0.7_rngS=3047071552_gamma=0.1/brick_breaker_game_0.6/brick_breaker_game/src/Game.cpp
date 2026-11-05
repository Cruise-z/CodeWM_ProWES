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
      brick_(new Brick(100.0f, 100.0f)),
      collision_(new Collision()),
      score_(new Score()) {
}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Simple game loop for demonstration
    std::cout << "Starting Pong game..." << std::endl;
    
    // Initialize game state
    ball_->setPosition(400.0f, 300.0f);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(350.0f);
    
    // Simulate a few game steps
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_->move();
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseDY();
            score_->update(10);
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            ball_->reverseDY();
            score_->update(50);
        }
        
        // Check wall collision
        if (collision_->detectWallCollision(*ball_, 800.0f, 600.0f)) {
            ball_->reverseDX();
        }
        
        std::cout << "Ball position: (" << ball_->getX() << ", " << ball_->getY() << ")" << std::endl;
        std::cout << "Score: " << score_->getPoints() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->getPoints() << std::endl;
    return 0;
}
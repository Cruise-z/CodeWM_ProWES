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
      score_(new Score()) {
}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

void Game::run() {
    // Initialize game state
    ball_->setPosition(400, 300);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(350, 550);
    brick_->setPosition(200, 100);
    
    std::cout << "Starting Pong game..." << std::endl;
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move ball
        ball_->move();
        
        // Check collisions
        if (collision_->detectBallPaddle(*ball_, *paddle_)) {
            collision_->handleBallPaddleCollision(*ball_, *paddle_);
        }
        
        if (collision_->detectBallBrick(*ball_, *brick_)) {
            collision_->handleBallBrickCollision(*ball_, *brick_);
            score_->update();
        }
        
        if (collision_->detectWallCollision(*ball_, 800, 600)) {
            collision_->handleWallCollision(*ball_, 800, 600);
        }
        
        // Move paddle (for demonstration purposes)
        if (i % 20 == 0) {
            paddle_->moveLeft();
        }
        if (i % 25 == 0) {
            paddle_->moveRight();
        }
        
        // Print current state (for demonstration)
        std::cout << "Ball at (" << ball_->getX() << ", " << ball_->getY() 
                  << "), Score: " << score_->getScore() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->getScore() << std::endl;
}
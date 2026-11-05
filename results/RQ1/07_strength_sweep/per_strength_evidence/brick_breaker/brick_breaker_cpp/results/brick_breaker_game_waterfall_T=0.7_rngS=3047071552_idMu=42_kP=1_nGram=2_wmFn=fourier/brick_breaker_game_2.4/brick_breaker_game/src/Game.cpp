#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game() : ball_(new Ball()), paddle_(new Paddle()), brick_(new Brick(200.0f, 100.0f)), 
               collision_(new Collision()), score_(new Score()) {}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Initialize game components
    ball_->setPosition(200.0f, 200.0f);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(150.0f, 300.0f);
    brick_->setPosition(200.0f, 100.0f);
    
    std::cout << "Starting game loop..." << std::endl;
    
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        // Move ball
        ball_->move();
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            collision_->handleResponse(*ball_, *paddle_);
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            collision_->handleResponse(*ball_, *brick_);
            brick_->destroy();
            score_->update(10);
        }
        
        // Print game state
        std::cout << "Ball at (" << ball_->getX() << ", " << ball_->getY() 
                  << "), Score: " << score_->getPoints() << std::endl;
    }
    
    std::cout << "Game ended. Final score: " << score_->getPoints() << std::endl;
    return 0;
}
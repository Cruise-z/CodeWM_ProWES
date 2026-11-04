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
      brick_(new Brick(100, 100)),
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
    // In a real implementation, this would contain more complex game logic
    // and potentially input handling, rendering, etc.
    
    // Move the ball
    ball_->move();
    
    // Check for collisions
    if (collision_->detect(*ball_, *paddle_)) {
        ball_->reverseVerticalVelocity();
        score_->update(10);
    }
    
    if (collision_->detect(*ball_, *brick_)) {
        brick_->destroy();
        ball_->reverseVerticalVelocity();
        score_->update(50);
    }
    
    // Print current score for demonstration
    std::cout << "Current Score: " << score_->getPoints() << std::endl;
    
    return 0;
}
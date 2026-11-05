#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game() 
    : ball_(new Ball(100, 100, 5, 5)),
      paddle_(new Paddle(100, 200, 100, 20)),
      brick_(new Brick(100, 100, 50, 20, false)),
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
    // Simple game loop for demonstration
    std::cout << "Starting game..." << std::endl;
    
    // Move ball and paddle
    ball_->move();
    paddle_->moveRight();
    
    // Check collision
    if (collision_->detect(*ball_, *paddle_)) {
        // Reverse ball direction when colliding with paddle
        ball_->setDy(-ball_->getDy());
        score_->update(10);
    }
    
    // Check if ball hits the bottom
    if (ball_->getY() > 400) {
        std::cout << "Game Over! Final Score: " << score_->getPoints() << std::endl;
        return;
    }
    
    std::cout << "Score: " << score_->getPoints() << std::endl;
}
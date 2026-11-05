#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

Game::Game()
    : ball_(new Ball(400, 300, 5, 5)),
      paddle_(new Paddle(350, 550, 100, 20)),
      brick_(new Brick(300, 100, 50, 20)),
      collision_(new Collision()),
      score_(new Score()) {}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

int Game::run() {
    // Simple game loop for demonstration
    for (int i = 0; i < 10; ++i) {
        ball_->move();
        paddle_->move_up(); // Move paddle up for testing
        
        // Check for collision
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball direction when hitting paddle
            ball_->set_dy(-ball_->get_dy());
            score_->update(10);
        }
        
        // Check for brick collision
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            score_->update(50);
        }
        
        // Print current score for testing
        std::cout << "Score: " << score_->get_points() << std::endl;
    }
    
    return 0;
}
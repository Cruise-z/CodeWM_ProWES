#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <memory>

Game::Game()
    : ball_(std::make_unique<Ball>()),
      paddle_(std::make_unique<Paddle>()),
      brick_(std::make_unique<Brick>()),
      collision_(std::make_unique<Collision>()),
      score_(std::make_unique<Score>()) {}

Game::~Game() = default;

int Game::run() {
    // Main game loop
    while (true) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detectWallCollision(*ball_)) {
            // Handle wall collision
            if (ball_->getX() <= 0 || ball_->getX() >= 800) {
                ball_->reverseHorizontalVelocity();
            }
            if (ball_->getY() <= 0) {
                ball_->reverseVerticalVelocity();
            }
        }
        
        // Check collision with paddle
        if (collision_->detect(*ball_, *paddle_)) {
            ball_->reverseVerticalVelocity();
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            ball_->reverseVerticalVelocity();
            score_->update(10);
        }
        
        // Simple game end condition (example)
        if (ball_->getY() > 600) {
            break; // Game over condition
        }
    }
    
    return 0;
}
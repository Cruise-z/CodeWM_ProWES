#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>

/**
 * @brief Construct a new Game object
 */
Game::Game() : ball_(new Ball()), paddle_(new Paddle()), brick_(new Brick(200.0f, 100.0f)), 
               collision_(new Collision()), score_(new Score()) {}

/**
 * @brief Destroy the Game object
 */
Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

/**
 * @brief Run the main game loop
 * 
 * This method contains the primary game loop that updates game state,
 * handles collisions, and manages the overall game flow.
 * 
 * @return int Exit code
 */
int Game::run() {
    // Initialize game objects
    ball_->setPosition(400.0f, 300.0f);
    ball_->setVelocity(2.0f, -2.0f);
    paddle_->setPosition(350.0f, 550.0f);
    
    // Simple game loop
    for (int i = 0; i < 100; ++i) {
        // Move the ball
        ball_->move();
        
        // Check for collisions
        if (collision_->detect(*ball_, *paddle_)) {
            // Reverse ball's vertical velocity on paddle hit
            ball_->setVelocity(ball_->getDx(), -ball_->getDy());
        }
        
        // Check wall collisions
        if (collision_->detectWallCollision(*ball_, 800.0f, 600.0f)) {
            // Reverse appropriate velocity on wall hit
            if (ball_->getX() <= 0 || ball_->getX() >= 800.0f) {
                ball_->setVelocity(-ball_->getDx(), ball_->getDy());
            }
            if (ball_->getY() <= 0) {
                ball_->setVelocity(ball_->getDx(), -ball_->getDy());
            }
        }
        
        // Check collision with brick
        if (collision_->detect(*ball_, *brick_)) {
            brick_->destroy();
            ball_->setVelocity(ball_->getDx(), -ball_->getDy());
            score_->update(10);
        }
    }
    
    return 0;
}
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
    
    std::cout << "Game started!" << std::endl;
    
    // Simple game loop - in a real implementation this would be more complex
    // with proper timing and input handling
    for (int i = 0; i < 10; ++i) {
        // Move the ball
        ball_->move();
        
        // Move the paddle (for demonstration purposes)
        if (i % 2 == 0) {
            paddle_->moveUp();
        } else {
            paddle_->moveDown();
        }
        
        // Check for collisions
        // Ball and paddle collision
        if (collision_->detectBallPaddle(
                ball_->getX(), ball_->getY(), 10.0f,  // ball info
                paddle_->getX(), paddle_->getY(), 
                paddle_->getWidth(), paddle_->getHeight())) {
            
            // Handle collision response
            float new_dx = ball_->getDx();
            float new_dy = ball_->getDy();
            collision_->handleBallPaddleCollision(
                ball_->getDx(), ball_->getDy(),
                paddle_->getX(), paddle_->getY(),
                paddle_->getWidth(), paddle_->getHeight(),
                10.0f,  // ball radius
                0,      // hit side (simplified)
                new_dx, new_dy);
            
            ball_->setVelocity(new_dx, new_dy);
            score_->update(10);
        }
        
        // Ball and brick collision
        if (collision_->detectBallBrick(
                ball_->getX(), ball_->getY(), 10.0f,  // ball info
                brick_->getX(), brick_->getY(), 
                brick_->getWidth(), brick_->getHeight())) {
            
            // Handle collision response
            float new_dx = ball_->getDx();
            float new_dy = ball_->getDy();
            collision_->handleBallBrickCollision(
                ball_->getDx(), ball_->getDy(),
                brick_->getX(), brick_->getY(),
                brick_->getWidth(), brick_->getHeight(),
                10.0f,  // ball radius
                0,      // hit side (simplified)
                new_dx, new_dy);
            
            ball_->setVelocity(new_dx, new_dy);
            brick_->destroy();
            score_->update(50);
        }
        
        // Ball and wall collision
        if (collision_->detectWallCollision(
                ball_->getX(), ball_->getY(), 10.0f,  // ball info
                800.0f, 600.0f)) {  // screen size
                
            // Handle collision response
            float new_dx = ball_->getDx();
            float new_dy = ball_->getDy();
            collision_->handleWallCollision(
                ball_->getDx(), ball_->getDy(),
                10.0f,  // ball radius
                800.0f, 600.0f,  // screen size
                0,      // hit side (simplified)
                new_dx, new_dy);
            
            ball_->setVelocity(new_dx, new_dy);
        }
        
        // Display current game state (for demonstration)
        std::cout << "Ball at (" << ball_->getX() << ", " << ball_->getY() 
                  << "), Score: " << score_->getScore() << std::endl;
    }
    
    std::cout << "Game ended! Final score: " << score_->getScore() << std::endl;
}
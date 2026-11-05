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
    initializeGame();
}

Game::~Game() {
    delete ball_;
    delete paddle_;
    delete brick_;
    delete collision_;
    delete score_;
}

std::string Game::run() {
    while (!isGameOver()) {
        updateGameState();
        render();
    }
    return "Game Over";
}

void Game::initializeGame() {
    // Initialize game state
    ball_->setX(400.0f);  // Center the ball
    ball_->setY(300.0f);
    ball_->setVelocityX(2.0f);
    ball_->setVelocityY(2.0f);
    
    paddle_->setX(350.0f);
    paddle_->setY(550.0f);
    paddle_->setWidth(100.0f);
    paddle_->setHeight(20.0f);
    
    brick_->setX(100.0f);
    brick_->setY(100.0f);
    brick_->setWidth(80.0f);
    brick_->setHeight(30.0f);
    brick_->setHeight(30.0f);
}

void Game::updateGameState() {
    // Move the ball
    ball_->move();
    
    // Move the paddle (in a real game, this would be controlled by input)
    paddle_->move();
    
    // Check collisions
    std::string collision_result = collision_->detectBallPaddleCollision(*ball_, *paddle_);
    if (collision_result != "No collision") {
        // Handle paddle collision
        ball_->setVelocityY(-ball_->getVelocityY());
    }
    
    collision_result = collision_->detectBallBrickCollision(*ball_, *brick_);
    if (collision_result != "No collision") {
        // Handle brick collision
        brick_->destroy();
        score_->update(10);
        ball_->setVelocityY(-ball_->getVelocityY());
    }
    
    // Check wall collisions
    collision_->detectWallCollision(*ball_);
}

void Game::render() {
    // In a real implementation, this would render the game state
    // For now, we'll just print some debug info
    std::cout << "Ball Position: (" << ball_->getX() << ", " << ball_->getY() << ")\n";
    std::cout << "Paddle Position: (" << paddle_->getX() << ", " << paddle_->getY() << ")\n";
    std::cout << "Brick Destroyed: " << (brick_->isDestroyed() ? "Yes" : "No") << "\n";
    std::cout << "Score: " << score_->getScore() << "\n";
}

bool Game::isGameOver() const {
    // Simple game over condition - if brick is destroyed
    return brick_->isDestroyed();
}
/*
 * Copyright 2023 Your Name
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Game.h"
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"
#include "Collision.h"
#include "Score.h"
#include <iostream>
#include <vector>

/*
 * @brief Construct a new Game object
 */
Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {
  // Initialize game components
  ball_->setPosition(400, 300);
  ball_->setVelocity(2.0f, -2.0f);
  paddle_->setPosition(350, 550);
  brick_->setPosition(200, 100);
}

/*
 * @brief Destroy the Game object
 */
Game::~Game() {
  delete ball_;
  delete paddle_;
  delete brick_;
  delete collision_;
  delete score_;
}

/*
 * @brief Run the main game loop
 *
 * This method initializes the game state and runs the main loop
 * until the game ends.
 */
void Game::run() {
  const float kScreenWidth = 800.0f;
  const float kScreenHeight = 600.0f;

  std::cout << "Starting Pong Game..." << std::endl;
  
  // Simple game loop
  for (int i = 0; i < 100; ++i) {  // For demo purposes, limit iterations
    // Move the ball
    ball_->move();
    
    // Check for collisions
    if (collision_->detectWallCollision(*ball_, kScreenWidth, kScreenHeight)) {
      collision_->handleWallCollision(*ball_, kScreenWidth, kScreenHeight);
    }
    
    if (collision_->detectBallPaddle(*ball_, *paddle_)) {
      collision_->handleBallPaddleCollision(*ball_, *paddle_);
    }
    
    if (collision_->detectBallBrick(*ball_, *brick_)) {
      collision_->handleBallBrickCollision(*ball_, *brick_);
      score_->update();
    }
    
    // Display current state (for demonstration)
    std::cout << "Ball at (" << ball_->getX() << ", " << ball_->getY() 
              << "), Score: " << score_->getScore() << std::endl;
    
    // Break condition for demo
    if (score_->getScore() >= 1) {
      break;
    }
  }
  
  std::cout << "Game Over! Final Score: " << score_->getScore() << std::endl;
}
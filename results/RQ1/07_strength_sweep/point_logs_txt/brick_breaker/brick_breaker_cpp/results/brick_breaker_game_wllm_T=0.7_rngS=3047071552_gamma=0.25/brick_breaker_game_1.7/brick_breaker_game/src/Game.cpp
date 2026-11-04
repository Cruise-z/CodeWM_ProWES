/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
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

// Constructor initializes all game entities and rules
Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {}

// Destructor cleans up dynamically allocated memory
Game::~Game() {
  delete ball_;
  delete paddle_;
  delete brick_;
  delete collision_;
  delete score_;
}

// Main game loop that orchestrates game flow
std::string Game::run() {
  // Initialize game state
  ball_->setPosition(400, 300);
  ball_->setVelocity(2, 2);
  paddle_->setPosition(350, 550);
  brick_->setPosition(200, 100);
  
  // Simple game loop - in a real implementation this would be more complex
  // and handle input, rendering, etc.
  for (int i = 0; i < 100; ++i) {
    // Move the ball
    ball_->move();
    
    // Move the paddle (simple AI for demo)
    paddle_->move();
    
    // Check for collisions
    if (collision_->detect(*ball_, *paddle_)) {
      // Reverse ball direction on paddle hit
      int current_dx = ball_->getDX();
      int current_dy = ball_->getDY();
      ball_->setVelocity(-current_dx, -current_dy);
      
      // Update score
      score_->update(10);
    }
    
    // Check brick collision
    if (collision_->detect(*ball_, *brick_)) {
      // Destroy brick
      brick_->destroy();
      
      // Update score
      score_->update(50);
    }
    
    // Check wall collisions
    if (collision_->detectWallCollision(*ball_, 800, 600)) {
      // Reverse ball direction on wall hit
      int current_dx = ball_->getDX();
      int current_dy = ball_->getDY();
      ball_->setVelocity(-current_dx, -current_dy);
    }
    
    // Simple exit condition for demo
    if (score_->getPoints() >= 100) {
      break;
    }
  }
  
  return "Game ended with score: " + std::to_string(score_->getPoints());
}
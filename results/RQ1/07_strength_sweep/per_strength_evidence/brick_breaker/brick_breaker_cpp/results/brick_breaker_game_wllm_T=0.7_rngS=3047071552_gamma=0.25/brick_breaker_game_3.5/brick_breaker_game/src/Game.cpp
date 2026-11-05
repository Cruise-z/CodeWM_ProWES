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

/**
 * @brief Construct a new Game object
 */
Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {}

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
 * @return std::string Status message of the game execution
 */
std::string Game::run() {
  // Simple game loop simulation
  // In a real implementation, this would contain the actual game loop logic
  // with input handling, update logic, and rendering
  
  // Move the ball
  ball_->move();
  
  // Move the paddle
  paddle_->move();
  
  // Check for collision
  if (collision_->detect(*ball_, *brick_)) {
    // Destroy the brick if collision occurs
    brick_->destroy();
    
    // Update the score
    score_->update();
  }
  
  return "Game running";
}
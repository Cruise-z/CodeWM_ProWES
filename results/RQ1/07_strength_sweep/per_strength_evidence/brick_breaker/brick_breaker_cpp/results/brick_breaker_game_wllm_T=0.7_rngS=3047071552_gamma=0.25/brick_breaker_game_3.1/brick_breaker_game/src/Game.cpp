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

// Constructor implementation
Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick(100.0f, 100.0f)),  // Default brick position
      collision_(new Collision()),
      score_(new Score()),
      is_running_(true) {}

// Destructor implementation
Game::~Game() {
  delete ball_;
  delete paddle_;
  delete brick_;
  delete collision_;
  delete score_;
}

// Main game loop implementation
std::string Game::run() {
  // Simple game loop simulation
  // In a real implementation, this would contain proper game loop logic
  // with input handling, state updates, and rendering
  
  // Move ball and paddle
  ball_->move();
  paddle_->move_right();  // Simple movement for demo
  
  // Check for collision
  if (collision_->detect(*ball_, *brick_)) {
    brick_->destroy();
    score_->update(10);  // Add points for destroying brick
  }
  
  // Return success status
  return "Game running successfully";
}
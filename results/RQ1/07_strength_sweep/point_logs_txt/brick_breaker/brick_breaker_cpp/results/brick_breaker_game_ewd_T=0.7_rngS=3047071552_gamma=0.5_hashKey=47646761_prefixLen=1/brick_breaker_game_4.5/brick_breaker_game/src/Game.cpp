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

Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()),
      game_over_(false) {}

Game::~Game() {
  delete ball_;
  delete paddle_;
  delete brick_;
  delete collision_;
  delete score_;
}

std::string Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would contain more complex game logic
  // including input handling, rendering, and game state management
  
  // Move the ball
  ball_->move();
  
  // Move the paddle
  paddle_->move(0);  // Move by 0 for now, could be controlled by input
  
  // Check for collisions
  if (collision_->detect(*ball_, *paddle_)) {
    // Handle paddle collision - simple bounce
    // In a real implementation, this would change ball velocity
  }
  
  if (collision_->detect(*ball_, *brick_)) {
    // Handle brick collision
    brick_->destroy();
    score_->update(10);
  }
  
  // In a real implementation, this would check for game over conditions
  // and return appropriate status messages
  
  return "Game running";
}
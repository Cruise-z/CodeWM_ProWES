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
#include <string>

Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {}

Game::~Game() {
  delete ball_;
  delete paddle_;
  delete brick_;
  delete collision_;
  delete score_;
}

std::string Game::run() {
  // Initialize game components
  ball_->setPosition(400, 300);
  ball_->setVelocity(2.0f, 2.0f);
  paddle_->setPosition(350, 550);
  brick_->setPosition(200, 100);
  
  // Simple game loop for testing purposes
  // In a real implementation, this would contain more complex game logic
  // and potentially a windowing system for rendering
  
  // Move ball and paddle
  ball_->move();
  paddle_->move(10.0f);
  
  // Check for collisions
  if (collision_->detect(*ball_, *paddle_)) {
    // Handle paddle collision - reverse vertical direction
    auto velocity = ball_->getVelocity();
    ball_->setVelocity(velocity.first, -velocity.second);
  }
  
  if (collision_->detect(*ball_, *brick_)) {
    // Handle brick collision - destroy brick and update score
    brick_->destroy();
    score_->update(10);
  }
  
  // Return status
  return "Game running";
}
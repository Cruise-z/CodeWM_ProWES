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
  // Initialize game entities
  ball_->setPosition(400, 300);
  ball_->setVelocity(5, 5);
  paddle_->setPosition(350, 550);
  brick_->setPosition(360, 100);
  
  // Simple game loop simulation
  for (int i = 0; i < 10; ++i) {
    // Move ball and paddle
    ball_->move();
    paddle_->move();
    
    // Check for collisions
    if (collision_->detect(*ball_, *paddle_)) {
      collision_->handlePaddleCollision(*ball_, *paddle_);
      score_->update(10);
    }
    
    if (collision_->detect(*ball_, *brick_)) {
      collision_->handleBrickCollision(*ball_, *brick_);
      score_->update(50);
    }
    
    // Check if brick is destroyed
    if (brick_->isDestroyed()) {
      break;
    }
  }
  
  return "Game completed";
}
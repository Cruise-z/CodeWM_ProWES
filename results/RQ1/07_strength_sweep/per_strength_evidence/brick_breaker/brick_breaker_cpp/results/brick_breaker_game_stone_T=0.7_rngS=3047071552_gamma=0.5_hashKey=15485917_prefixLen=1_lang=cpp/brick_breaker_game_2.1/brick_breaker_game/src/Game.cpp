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
  // Initialize game components
  ball_->setPosition(100, 100);
  ball_->setVelocity(2, 3);
  paddle_->setPosition(50, 90);
  brick_->setPosition(100, 50);
  
  // Simple game loop simulation
  for (int i = 0; i < 10; ++i) {
    // Move ball
    ball_->move();
    
    // Check for collision with paddle
    if (collision_->detect(*ball_, *paddle_)) {
      // Reverse ball's vertical velocity on paddle hit
      int new_vy = -ball_->getVelocityY();
      ball_->setVelocity(ball_->getVelocityX(), new_vy);
      
      // Update score
      score_->update(10);
    }
    
    // Check for collision with brick
    if (collision_->detect(*ball_, *brick_)) {
      // Destroy brick
      brick_->destroy();
      
      // Reverse ball's vertical velocity on brick hit
      int new_vy = -ball_->getVelocityY();
      ball_->setVelocity(ball_->getVelocityX(), new_vy);
      
      // Update score
      score_->update(50);
    }
  }
  
  return "Game completed successfully";
}
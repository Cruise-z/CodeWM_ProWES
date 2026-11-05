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
      score_(new Score()) {
}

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
  ball_->setVelocity(2.0f, -2.0f);
  paddle_->setPosition(350, 550);
  brick_->setPosition(200, 100);
  
  // Simple game loop for testing purposes
  // In a real implementation, this would have proper game loop timing
  for (int i = 0; i < 10; ++i) {
    // Move ball
    ball_->move();
    
    // Check collision with paddle
    if (collision_->detect(*ball_, *paddle_)) {
      // Reverse y velocity on paddle hit
      auto velocity = ball_->getVelocity();
      ball_->setVelocity(velocity.first, -velocity.second);
      // Update score
      score_->update(10);
    }
    
    // Check collision with brick
    if (collision_->detect(*ball_, *brick_)) {
      // Destroy brick and update score
      brick_->destroy();
      score_->update(50);
    }
    
    // Move paddle (simple AI - follow ball)
    auto ball_pos = ball_->getPosition();
    auto paddle_pos = paddle_->getPosition();
    
    if (ball_pos.first > paddle_pos.first) {
      paddle_->move(5.0f);
    } else if (ball_pos.first < paddle_pos.first) {
      paddle_->move(-5.0f);
    }
    
    // Simple boundary check - bounce off walls
    auto pos = ball_->getPosition();
    auto vel = ball_->getVelocity();
    
    if (pos.first <= 0 || pos.first >= 800) {
      ball_->setVelocity(-vel.first, vel.second);
    }
    
    if (pos.second <= 0) {
      ball_->setVelocity(vel.first, -vel.second);
    }
    
    // Check if ball goes below paddle (game over condition)
    if (pos.second > 600) {
      return "Game Over";
    }
  }
  
  return "Game Running";
}
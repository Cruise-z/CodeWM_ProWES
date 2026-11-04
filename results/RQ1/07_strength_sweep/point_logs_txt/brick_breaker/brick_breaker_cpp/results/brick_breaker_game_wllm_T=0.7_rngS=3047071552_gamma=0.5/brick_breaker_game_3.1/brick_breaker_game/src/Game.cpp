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

Game::Game()
    : ball_(),
      paddle_(),
      brick_(),
      collision_(),
      score_() {}

void Game::run() {
  // Initialize game entities
  ball_.setPosition(100.0f, 100.0f);
  ball_.setVelocity(2.0f, 2.0f);
  paddle_.setPosition(100.0f, 50.0f);
  paddle_.setVelocity(3.0f);
  brick_.setPosition(105.0f, 105.0f);
  
  // Simple game loop
  for (int i = 0; i < 10; ++i) {
    // Move ball and paddle
    ball_.move();
    paddle_.move();
    
    // Check for collisions
    if (collision_.detect(ball_, brick_)) {
      brick_.destroy();
      score_.update(10);
    }
    
    if (collision_.detect(ball_, paddle_)) {
      // Reverse ball direction on paddle hit
      float dx, dy;
      ball_.getVelocity(&dx, &dy);
      ball_.setVelocity(dx, -dy);
    }
  }
}
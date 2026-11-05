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
    : ball_(0, 0, 1, 1),
      paddle_(0, 0, 20, 10),
      brick_(0, 0, 10, 10),
      collision_(),
      score_() {}

void Game::run() {
  // Simple game loop simulation
  // In a real implementation, this would contain the actual game logic
  // and loop until the game ends
  
  // Move the ball
  ball_.move();
  
  // Move the paddle
  paddle_.move(5);
  
  // Check for collisions
  if (collision_.detect(ball_, brick_)) {
    brick_.destroy();
    score_.update(10);
  }
  
  // Check for ball and paddle collision
  if (collision_.detect(ball_, paddle_)) {
    // Reverse ball direction when hitting paddle
    ball_.move(); // Simplified - real implementation might reverse dy_
  }
}
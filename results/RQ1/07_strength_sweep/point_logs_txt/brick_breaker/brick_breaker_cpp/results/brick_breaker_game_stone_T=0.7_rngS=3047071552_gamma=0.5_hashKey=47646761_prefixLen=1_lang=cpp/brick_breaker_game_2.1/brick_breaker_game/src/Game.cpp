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
#include <iostream>

Game::Game()
    : ball_(),
      paddle_(),
      brick_(),
      collision_(),
      score_() {}

std::string Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would contain game logic
  // and interaction between components
  
  // Move ball
  ball_.move();
  
  // Move paddle (for testing purposes)
  paddle_.move(5.0f);
  
  // Check collision between ball and paddle
  if (collision_.detect(ball_, paddle_)) {
    // Handle paddle collision
    // In a full implementation, this might change ball direction
  }
  
  // Check collision between ball and brick
  if (collision_.detect(ball_, brick_)) {
    // Handle brick collision
    brick_.destroy();
    score_.update(10);
  }
  
  // Return success status
  return "Game ran successfully";
}
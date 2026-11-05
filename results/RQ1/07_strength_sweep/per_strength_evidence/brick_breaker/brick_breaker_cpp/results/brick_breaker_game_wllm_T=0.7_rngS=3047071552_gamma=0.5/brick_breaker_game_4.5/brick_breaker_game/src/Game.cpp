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

void Game::run() {
  // Initialize game state
  std::cout << "Starting Pong Game..." << std::endl;
  
  // Simple game loop simulation
  // In a real implementation, this would contain actual game logic
  // and continuous updates until game over condition
  
  // For now, we'll just demonstrate that the components work together
  ball_.move();
  paddle_.move(1.0f);  // Move up
  
  // Check for collisions
  if (collision_.detectBallPaddleCollision(ball_, paddle_)) {
    std::cout << "Ball collided with paddle!" << std::endl;
  }
  
  // Destroy brick if collision occurs
  if (collision_.detectBallBrickCollision(ball_, brick_)) {
    brick_.destroy();
    score_.update(10);
    std::cout << "Brick destroyed! Score: " << score_.getScore() << std::endl;
  }
  
  // Check boundary collision
  if (collision_.detectBoundaryCollision(ball_)) {
    std::cout << "Ball hit boundary!" << std::endl;
  }
  
  std::cout << "Game loop completed." << std::endl;
}
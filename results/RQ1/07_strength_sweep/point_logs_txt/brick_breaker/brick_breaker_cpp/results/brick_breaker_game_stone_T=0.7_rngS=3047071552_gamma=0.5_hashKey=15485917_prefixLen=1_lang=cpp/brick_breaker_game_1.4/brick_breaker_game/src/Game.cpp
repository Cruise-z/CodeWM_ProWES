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
    : ball_(),
      paddle_(),
      brick_(),
      collision_(),
      score_() {
  // Constructor initializes all game components
}

std::string Game::run() {
  // Simple game loop for demonstration
  // In a real implementation, this would handle input, update game state,
  // check collisions, render, etc.
  
  // Move the ball
  std::string ball_status = ball_.move();
  
  // Move the paddle (example: move right)
  std::string paddle_status = paddle_.move(1);
  
  // Check for collision between ball and paddle
  if (collision_.detect(ball_, paddle_)) {
    // Handle collision - for now just print a message
    std::cout << "Ball hit paddle!" << std::endl;
  }
  
  // Check for collision between ball and brick
  if (collision_.detect(ball_, brick_)) {
    // Handle collision - destroy brick and update score
    brick_.destroy();
    score_.update(10);
    std::cout << "Ball hit brick! Score: " << score_.getPoints() << std::endl;
  }
  
  // Return success status
  return "Game running successfully";
}
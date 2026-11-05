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

// Constructor initializes all game entities and systems
Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {}

// Destructor cleans up dynamically allocated memory
Game::~Game() {
  delete ball_;
  delete paddle_;
  delete brick_;
  delete collision_;
  delete score_;
}

// Main game loop that orchestrates game flow
std::string Game::run() {
  // Initialize game state
  ball_->setPosition(400, 300);
  paddle_->setPosition(350, 550);
  brick_->setPosition(300, 100);
  
  // Simple game loop simulation
  // In a real implementation, this would handle input, update game state,
  // check collisions, and render the game
  
  // Move ball
  ball_->move();
  
  // Move paddle (example movement)
  paddle_->moveRight();
  
  // Check collision between ball and paddle
  if (collision_->detect(*ball_, *paddle_)) {
    collision_->respond(*ball_, *paddle_);
  }
  
  // Check collision between ball and brick
  if (collision_->detect(*ball_, *brick_)) {
    collision_->respond(*ball_, *brick_);
    brick_->destroy();
    score_->update(10);
  }
  
  // Return success status
  return "Game running";
}
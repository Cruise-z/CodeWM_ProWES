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

// Constructor implementation
Game::Game()
    : ball_(new Ball()),
      paddle_(new Paddle()),
      brick_(new Brick()),
      collision_(new Collision()),
      score_(new Score()) {}

// Destructor implementation
Game::~Game() {
  delete ball_;
  delete paddle_;
  delete brick_;
  delete collision_;
  delete score_;
}

// Run method implementation
std::string Game::run() {
  // In a more complete implementation, this would contain the main game loop
  // For this simplified version, we just return a success message
  return "Game running successfully";
}
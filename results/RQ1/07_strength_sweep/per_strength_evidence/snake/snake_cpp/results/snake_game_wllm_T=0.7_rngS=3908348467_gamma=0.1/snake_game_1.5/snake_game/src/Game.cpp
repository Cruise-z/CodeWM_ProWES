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
    : snake_(std::make_pair(10, 10)),
      food_(std::make_pair(15, 15)),
      map_(20, 20),
      rules_() {}

void Game::Run() {
  std::cout << "Starting Snake Game..." << std::endl;
  map_.Draw();
  
  // Simple game loop for demonstration
  // In a real implementation, this would be more complex
  // and handle input, timing, etc.
  while (rules_.UpdateGameState(snake_, food_, map_)) {
    // Game continues
    map_.Draw();
    // In a real implementation, we'd handle input here
    // and potentially add a delay
  }
  
  std::cout << "Game Over!" << std::endl;
}
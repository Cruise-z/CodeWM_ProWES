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
#include <chrono>
#include <thread>

Game::Game()
    : snake_(std::pair<int, int>(5, 5)),
      food_(std::pair<int, int>(8, 8)),
      map_(10, 10),
      rules_() {}

void Game::run() {
  // Initialize food position
  food_.generate(map_.get_width(), map_.get_height());
  
  // Game loop
  while (rules_.update_game_state(snake_, food_, map_)) {
    // Draw the current game state
    map_.draw();
    snake_.move(Direction::RIGHT);  // Default movement for demo
    
    // Small delay to control game speed
    std::this_thread::sleep_for(std::chrono::milliseconds(500));
  }
  
  std::cout << "Game Over!" << std::endl;
}
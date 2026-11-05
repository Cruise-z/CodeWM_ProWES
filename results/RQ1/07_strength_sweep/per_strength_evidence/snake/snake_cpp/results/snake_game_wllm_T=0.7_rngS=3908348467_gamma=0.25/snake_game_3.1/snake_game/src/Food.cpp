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

#include "Food.h"
#include <algorithm>
#include <stdexcept>

Food::Food() : position_{0, 0}, consumed_(true), rng_(std::random_device{}()) {}

void Food::Generate(const Snake& snake, const Map& map) {
  // If food is not consumed, don't generate new food
  if (!consumed_) {
    return;
  }

  // Create a set of all possible positions
  std::vector<Position> possible_positions;
  for (uint32_t x = 0; x < map.GetWidth(); ++x) {
    for (uint32_t y = 0; y < map.GetHeight(); ++y) {
      Position pos{x, y};
      possible_positions.push_back(pos);
    }
  }

  // Remove positions occupied by the snake
  possible_positions.erase(
      std::remove_if(possible_positions.begin(), possible_positions.end(),
                     [&snake](const Position& pos) {
                       // Check if any segment of the snake is at this position
                       for (const auto& segment : snake.segments_) {
                         if (segment == pos) {
                           return true;
                         }
                       }
                       return false;
                     }),
      possible_positions.end());

  // If there are no valid positions, throw an exception
  if (possible_positions.empty()) {
    throw std::runtime_error("No valid position for food generation");
  }

  // Choose a random valid position
  std::uniform_int_distribution<size_t> dist(0, possible_positions.size() - 1);
  position_ = possible_positions[dist(rng_)];
  consumed_ = false;
}

void Food::Consume() {
  consumed_ = true;
}

bool Food::IsConsumed() const {
  return consumed_;
}

Position Food::GetPosition() const {
  return position_;
}
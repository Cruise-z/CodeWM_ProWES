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

namespace snake_game {

Food::Food(std::mt19937& rng) : consumed_(false) {
  // Generate initial food position
  Generate({}, rng);
}

void Food::Generate(const Snake& snake, std::mt19937& rng) {
  // Reset consumed flag
  consumed_ = false;
  
  // Simple approach: generate random positions until we find one not occupied by snake
  // In a real implementation, you might want to use a more efficient algorithm
  // such as maintaining a set of available positions
  
  // For now, we'll limit the number of attempts to prevent infinite loops
  const int max_attempts = 1000;
  int attempts = 0;
  
  // Generate a new position
  std::uniform_int_distribution<int> x_dist(0, 19);  // Assuming map size is 20x20
  std::uniform_int_distribution<int> y_dist(0, 19);
  
  bool valid_position = false;
  
  while (!valid_position && attempts < max_attempts) {
    Position new_pos = {x_dist(rng), y_dist(rng)};
    
    // Check if this position is already occupied by the snake
    auto snake_body = snake.GetBody();
    auto it = std::find(snake_body.begin(), snake_body.end(), new_pos);
    
    if (it == snake_body.end()) {
      // Position is not occupied by snake, use it
      position_ = new_pos;
      valid_position = true;
    }
    
    attempts++;
  }
  
  if (!valid_position) {
    // If we couldn't find a valid position, throw an exception
    // This shouldn't happen in normal circumstances but prevents infinite loops
    throw std::runtime_error("Unable to generate valid food position after maximum attempts");
  }
}

const Position& Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}

}  // namespace snake_game
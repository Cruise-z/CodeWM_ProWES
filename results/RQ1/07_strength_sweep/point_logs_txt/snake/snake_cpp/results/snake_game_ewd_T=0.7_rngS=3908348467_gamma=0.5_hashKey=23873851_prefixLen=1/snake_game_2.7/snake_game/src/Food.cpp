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
#include <cassert>

namespace snake_game {

Food::Food(std::mt19937& rng) : consumed_(false) {
  // Generate initial food position
  Generate({}, rng);
}

void Food::Generate(const Snake& snake, std::mt19937& rng) {
  // Reset consumed flag
  consumed_ = false;
  
  // Simple approach: generate random positions until we find one not occupied by the snake
  // In a more sophisticated implementation, you might want to avoid infinite loops
  // or use a more efficient method like maintaining a set of available positions
  
  // For now, we'll assume a reasonable maximum number of attempts
  const int max_attempts = 100;
  int attempts = 0;
  
  // Generate a new position for the food
  std::uniform_int_distribution<int> x_dist(0, 19);  // Assuming map size is 20x20
  std::uniform_int_distribution<int> y_dist(0, 19);
  
  Position new_position;
  
  do {
    new_position = {x_dist(rng), y_dist(rng)};
    attempts++;
  } while (attempts < max_attempts && 
           std::find_if(snake.GetBody().begin(), snake.GetBody().end(),
                        [&new_position](const Position& pos) {
                          return pos.first == new_position.first && 
                                 pos.second == new_position.second;
                        }) != snake.GetBody().end());
  
  // Set the food position
  position_ = new_position;
}

const Position& Food::GetPosition() const {
  return position_;
}

bool Food::IsConsumed() const {
  return consumed_;
}

}  // namespace snake_game
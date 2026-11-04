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

#include "Rules.h"
#include <algorithm>
#include <stdexcept>

Rules::Rules()
    : moves_without_progress_(0) {
  // Initialize the rules engine with default settings
}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head collides with map boundaries
  Position head = snake.get_head();
  if (!map.is_inside_bounds(head)) {
    return true;
  }
  
  // Check if snake head collides with its own body
  std::vector<Position> body = snake.get_body();
  // Skip the head (index 0) as it's always at the collision point
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head.x && body[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  Position head = snake.get_head();
  return food.is_at_position(head);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Placeholder for any additional game state updates
  // For now, we just increment the moves counter
  moves_without_progress_++;
}
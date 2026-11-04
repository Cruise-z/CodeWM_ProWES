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

Rules::Rules() : move_count_(0) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is outside map boundaries
  Position head = snake.get_position();
  if (!map.is_valid_position(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We compare all segments except the head (which is at the front)
  const auto& body = snake.get_body();
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_active()) {
    return false;
  }
  
  Position snake_head = snake.get_position();
  Position food_pos = food.get_position();
  
  return snake_head == food_pos;
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Increment move counter
  move_count_++;
  
  // Check if maximum moves reached (for demonstration purposes)
  if (move_count_ >= kMaxMoves) {
    // In a real implementation, this would trigger game over
    // For now, we'll just reset the counter to prevent overflow
    move_count_ = 0;
  }
}
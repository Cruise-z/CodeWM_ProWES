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

Rules::Rules() : move_count_(0) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is outside map boundaries
  Position head_pos = snake.get_position();
  if (!map.is_valid_position(head_pos)) {
    return true;
  }
  
  // In a more complete implementation, we would also check for self-collision
  // For now, we assume no self-collision logic is implemented in this simplified version
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  Position snake_head = snake.get_position();
  Position food_pos = food.get_position();
  
  return (snake_head.first == food_pos.first && 
          snake_head.second == food_pos.second);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Increment move counter
  move_count_++;
  
  // Check if maximum moves reached (for demonstration purposes)
  if (move_count_ > kMaxMoves) {
    // In a real implementation, this would trigger game over
    // For now, we'll just reset the counter
    move_count_ = 0;
  }
}
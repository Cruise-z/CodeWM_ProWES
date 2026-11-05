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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::check_collision(const Snake& snake) const {
  // Check if snake head collides with any body segment (excluding head itself)
  auto head_position = snake.get_head_position();
  
  // Check if head position is within map boundaries
  if (!map_.is_within_bounds(head_position)) {
    return true;
  }
  
  // Check if head collides with any body segment
  for (size_t i = 1; i < snake.get_length(); ++i) {
    if (snake.get_head_position() == snake.get_body_segment(i)) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (food.is_consumed()) {
    return false;
  }
  
  return snake.get_head_position() == food.get_position();
}

void Rules::update_game_state(Snake& snake, Food& food, bool food_consumed) const {
  if (food_consumed) {
    // Grow the snake when food is consumed
    snake.grow();
    // Mark food as consumed
    food.consume();
    // Generate new food at a different position
    food.generate(map_.get_width() - 1, map_.get_height() - 1);
  }
}
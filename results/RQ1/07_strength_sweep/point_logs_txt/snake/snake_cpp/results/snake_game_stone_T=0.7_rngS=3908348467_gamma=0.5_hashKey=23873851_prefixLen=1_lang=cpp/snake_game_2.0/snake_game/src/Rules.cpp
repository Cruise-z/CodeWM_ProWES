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

Rules::Rules() : is_running_(true) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of map bounds
  auto head = snake.get_head();
  if (!map.is_valid_position(head)) {
    return true;
  }

  // Check if snake collides with itself
  auto segments = snake.get_segments();  // Assuming this method exists
  // Find if head position matches any other segment
  auto head_it = std::find(segments.begin(), segments.end(), head);
  // If head is found and it's not the first element (head itself)
  if (head_it != segments.end() && 
      std::distance(segments.begin(), head_it) > 0) {
    return true;
  }

  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_active()) {
    return false;
  }
  
  auto head = snake.get_head();
  auto food_pos = food.get_position();
  
  return (head.first == food_pos.first && head.second == food_pos.second);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (check_collision(snake, map)) {
    is_running_ = false;
    return;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Grow snake
    snake.grow();
    // Consume food
    food.consume();
    // Generate new food
    food.generate(map.get_width(), map.get_height());
  }
}
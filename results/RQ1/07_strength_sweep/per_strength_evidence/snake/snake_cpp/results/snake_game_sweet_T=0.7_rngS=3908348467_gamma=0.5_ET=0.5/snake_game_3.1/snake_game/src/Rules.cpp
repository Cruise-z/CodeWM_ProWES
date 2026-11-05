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
  // Get the snake's head position
  auto snake_pos = snake.get_position();
  auto head = snake_pos[0];
  
  // Check if head collides with any part of the snake's body
  // Skip the head in the comparison since it's always at index 0
  for (size_t i = 1; i < snake_pos.size(); ++i) {
    if (head.first == snake_pos[i].first && head.second == snake_pos[i].second) {
      return true;
    }
  }
  
  // Check if head is outside map boundaries
  return !map.is_within_bounds(head.first, head.second);
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // If food is already consumed, no consumption can occur
  if (food.is_consumed()) {
    return false;
  }
  
  // Get the snake's head position
  auto snake_pos = snake.get_position();
  auto head = snake_pos[0];
  
  // Get the food position
  auto food_pos = food.get_position();
  
  // Check if snake head occupies the same position as food
  return (head.first == food_pos.first && head.second == food_pos.second);
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (check_collision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Consume the food
    food.consume();
    
    // Grow the snake
    snake.grow();
  }
  
  return is_running_;
}
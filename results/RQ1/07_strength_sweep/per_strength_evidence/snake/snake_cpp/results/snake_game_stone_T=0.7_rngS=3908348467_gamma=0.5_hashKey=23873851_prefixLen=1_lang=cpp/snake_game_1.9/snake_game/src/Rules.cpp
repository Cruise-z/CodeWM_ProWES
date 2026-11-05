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

Rules::Rules()
    : is_running_(true) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head = snake.get_head();
  
  // Check if head is within map boundaries
  if (!map.is_within_boundaries(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the first segment (head) since it's allowed to be at the same position
  auto segments = snake.get_segments();
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if food has been consumed
  if (food.is_consumed()) {
    return false;
  }
  
  // Check if snake head is at the same position as food
  return snake.get_head() == food.get_position();
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map, int& score) const {
  // Check for collisions
  if (check_collision(snake, map)) {
    return false;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Increase score
    score++;
    
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food
    food.generate(map.get_width(), map.get_height());
  }
  
  return true;
}
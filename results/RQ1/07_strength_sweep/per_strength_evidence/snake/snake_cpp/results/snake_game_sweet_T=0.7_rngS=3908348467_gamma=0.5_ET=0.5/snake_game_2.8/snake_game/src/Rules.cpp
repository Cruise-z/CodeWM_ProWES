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

Rules::Rules() : game_running_(true) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto head_position = snake.get_position()[0];
  
  // Check if head is out of bounds
  if (!map.is_within_bounds(head_position.first, head_position.second)) {
    return true;
  }
  
  // Check if snake collides with itself
  // We skip the first element (head) as it would always match with itself
  auto segments = snake.get_position();
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i] == head_position) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (food.is_consumed()) {
    return false;
  }
  
  auto snake_head = snake.get_position()[0];
  auto food_position = food.get_position();
  
  return snake_head == food_position;
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (check_collision(snake, map)) {
    game_running_ = false;
    return false;
  }
  
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    // Consume the food
    food.consume();
    
    // Grow the snake
    snake.grow();
  }
  
  return game_running_;
}
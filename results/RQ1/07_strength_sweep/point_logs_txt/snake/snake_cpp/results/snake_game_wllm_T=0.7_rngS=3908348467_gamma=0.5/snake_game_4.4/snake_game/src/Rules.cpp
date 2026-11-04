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

Rules::Rules() = default;

bool Rules::check_self_collision(const Snake& snake) const {
  auto body = snake.get_body();
  auto head = snake.get_head();
  
  // Check if head collides with any part of the body (excluding head itself)
  // We start from index 1 to skip the head position
  for (std::size_t i = 1; i < body.size(); ++i) {
    if (body[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_boundary_collision(const Snake& snake, const Map& map) const {
  auto head = snake.get_head();
  return !map.is_inside_bounds(head);
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (food.is_consumed()) {
    return false;
  }
  
  auto head = snake.get_head();
  auto food_pos = food.get_position();
  
  return head == food_pos;
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (check_self_collision(snake) || check_boundary_collision(snake, map)) {
    return false; // Game over
  }
  
  // Check if food is consumed
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food
    food.generate(snake, map.get_width(), map.get_height());
  }
  
  // Check if snake reached maximum length
  if (snake.get_length() > kMaxSnakeLength) {
    return false; // Game over due to max length
  }
  
  return true; // Game continues
}
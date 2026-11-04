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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

Rules::Rules() : game_running_(true) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is out of bounds
  if (!map.is_within_bounds(snake.get_head_position())) {
    return true;
  }
  
  // Check if snake head collides with any part of its body
  auto head = snake.get_head_position();
  auto positions = snake.get_positions();
  
  // Remove head from positions to avoid self-collision check
  positions.erase(positions.begin());
  
  return std::find(positions.begin(), positions.end(), head) != positions.end();
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (food.is_consumed()) {
    return false;
  }
  
  return snake.get_head_position() == food.get_position();
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (check_collision(snake, map)) {
    game_running_ = false;
    return false;
  }
  
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food
    food.generate(map.get_width() - 1, map.get_height() - 1);
  }
  
  return game_running_;
}
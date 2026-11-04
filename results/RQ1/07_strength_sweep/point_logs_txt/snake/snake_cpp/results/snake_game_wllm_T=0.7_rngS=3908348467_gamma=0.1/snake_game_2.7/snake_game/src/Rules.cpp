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
    : move_count_(0) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check for self-collision
  if (snake.check_self_collision()) {
    return true;
  }
  
  // Check for boundary collision
  Point head = snake.get_head();
  if (!map.is_within_bounds(head)) {
    return true;
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.exists()) {
    return false;
  }
  
  Point head = snake.get_head();
  Point food_pos = food.get_position();
  
  return head.x == food_pos.x && head.y == food_pos.y;
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Increment move counter
  move_count_++;
  
  // Check for collisions
  if (check_collision(snake, map)) {
    return false;  // Game over due to collision
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Consume the food
    food.consume();
    
    // Grow the snake
    snake.grow();
    
    // Generate new food
    food.generate(map);
  }
  
  // Check if maximum moves reached
  if (move_count_ > kMaxMoves) {
    return false;  // Game over due to max moves
  }
  
  return true;  // Continue game
}
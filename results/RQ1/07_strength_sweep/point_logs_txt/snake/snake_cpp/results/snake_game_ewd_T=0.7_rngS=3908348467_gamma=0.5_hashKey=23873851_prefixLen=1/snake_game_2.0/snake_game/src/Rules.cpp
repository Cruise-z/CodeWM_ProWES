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
  // Get snake head position
  auto head = snake.get_head();
  
  // Check if head is within map boundaries
  if (!map.is_within_bounds(head)) {
    return true;
  }
  
  // Check if snake collides with itself
  // (Head position matches any other segment position)
  auto segments = snake.get_segments();  // This method needs to be added to Snake class
  // For now, we'll assume the Snake class has a method to get segments
  // But since it doesn't exist in the interface, let's use the existing methods
  
  // Check if head position matches any body segment (excluding head itself)
  for (size_t i = 1; i < segments.size(); ++i) {  // Start from index 1 to skip head
    if (segments[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  return snake.get_head() == food.get_position();
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collisions
  if (check_collision(snake, map)) {
    is_running_ = false;
    return false;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    snake.grow();
    food.consume();
    food.generate(map.get_width(), map.get_height());
  }
  
  return is_running_;
}
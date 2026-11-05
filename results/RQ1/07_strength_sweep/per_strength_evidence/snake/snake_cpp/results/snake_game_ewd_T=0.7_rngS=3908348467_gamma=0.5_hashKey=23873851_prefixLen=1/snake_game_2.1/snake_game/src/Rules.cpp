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
  auto head = snake.get_head();
  
  // Check if head is outside map boundaries
  if (!map.is_within_bounds(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  auto segments = snake.get_segments();  // This method needs to be added to Snake class
  // For now, assuming we can access segments directly for collision check
  // In practice, this would need proper encapsulation handling
  for (size_t i = 1; i < segments.size(); ++i) {
    if (segments[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_active()) {
    return false;
  }
  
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
    // Grow the snake
    snake.grow();
    
    // Generate new food
    food.generate(map.get_width(), map.get_height());
  }
  
  // Move the snake
  // Note: In a more complete implementation, we'd want to pass a direction
  // For now, we'll assume movement logic is handled elsewhere or use a default
  // In a real implementation, this would likely be called from Game::run()
  
  return is_running_;
}
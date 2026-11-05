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

Rules::Rules() {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Get the snake's head position
  auto snake_body = snake.get_body();
  if (snake_body.empty()) {
    return false;
  }
  
  auto head = snake_body.front();
  
  // Check if head is outside the map boundaries
  if (!map.is_inside(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding the head itself)
  // We start from index 1 to skip the head segment
  for (size_t i = 1; i < snake_body.size(); ++i) {
    if (snake_body[i] == head) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  auto snake_body = snake.get_body();
  if (snake_body.empty()) {
    return false;
  }
  
  auto head = snake_body.front();
  auto food_position = food.get_position();
  
  // Check if snake head occupies the same position as food
  return head == food_position;
}

bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collision
  if (check_collision(snake, map)) {
    return false;  // Game over due to collision
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Generate new food
    food.generate();
  }
  
  // Check win condition (optional)
  if (snake.get_body().size() >= kMaxSnakeLength) {
    // In a real game, you might want to handle win condition differently
    // For now, we'll just end the game
    return false;
  }
  
  return true;  // Continue game
}
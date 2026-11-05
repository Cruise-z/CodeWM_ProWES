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

namespace snake_game {

Rules::Rules()
    : is_running_(true) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  if (snake.get_length() == 0) {
    return false;
  }
  
  // Get the snake's head position
  Point head = snake.get_head_position();
  
  // Check if head collides with boundaries
  if (map.is_boundary_collision(head)) {
    return true;
  }
  
  // Check if head collides with any body segment (excluding head itself)
  const auto& body = snake.get_body();
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head.x && body[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_active()) {
    return false;
  }
  
  Point head = snake.get_head_position();
  Point food_pos = food.get_position();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collision and end game if needed
  if (check_collision(snake, map)) {
    is_running_ = false;
    return;
  }
  
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food
    food.generate(snake);
  }
}

void Rules::set_running(bool running) {
  is_running_ = running;
}

bool Rules::is_running() const {
  return is_running_;
}

}  // namespace snake_game
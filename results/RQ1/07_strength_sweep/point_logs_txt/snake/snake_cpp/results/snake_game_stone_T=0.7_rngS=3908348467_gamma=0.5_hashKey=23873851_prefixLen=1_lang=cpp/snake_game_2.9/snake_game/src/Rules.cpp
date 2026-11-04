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

namespace snake_game {

Rules::Rules() : is_running_(true) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check collision with map boundaries
  auto head_position = snake.get_head_position();
  if (map.check_collision(head_position)) {
    return true;
  }
  
  // Check collision with self (snake body)
  // Get all body segments except the head
  auto body_segments = snake.get_body();
  if (body_segments.empty()) {
    return false;
  }
  
  // Remove head segment since we're checking for collision with the body
  body_segments.erase(body_segments.begin());
  
  // Check if head position matches any body segment
  return std::find(body_segments.begin(), body_segments.end(), head_position) != body_segments.end();
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if snake head is at the same position as food
  return snake.get_head_position() == food.get_position();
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
  }
  
  // Game continues if not running
  return is_running_;
}

}  // namespace snake_game
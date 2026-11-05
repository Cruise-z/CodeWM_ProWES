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

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check collision with walls
  Point head = snake.get_head_position();
  if (!map.is_within_bounds({head.x, head.y})) {
    return true;
  }
  
  // Check self collision
  return check_self_collision(snake);
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_active()) {
    return false;
  }
  
  Point head = snake.get_head_position();
  Point food_pos = food.get_position();
  
  return (head.x == food_pos.x && head.y == food_pos.y);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const {
  // This function could be extended to handle more complex game state updates
  // For now, it just checks for collisions which sets game_over
  if (check_collision(snake, map)) {
    game_over = true;
  }
}

bool Rules::check_self_collision(const Snake& snake) const {
  Point head = snake.get_head_position();
  const std::vector<Point>& body = snake.get_body();
  
  // Start from index 1 to skip the head
  for (size_t i = 1; i < body.size(); ++i) {
    if (body[i].x == head.x && body[i].y == head.y) {
      return true;
    }
  }
  
  return false;
}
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

Rules::Rules(const Map& map) : map_(map) {}

bool Rules::check_boundary_collision(const Snake& snake) const {
  auto head_position = snake.get_head_position();
  return map_.is_collision(head_position);
}

bool Rules::check_self_collision(const Snake& snake) const {
  auto head_position = snake.get_head_position();
  auto body = snake.get_body();  // This method needs to be added to Snake class
  
  // Check if head collides with any body segment (excluding the head itself)
  return std::any_of(body.begin(), body.end(), 
                     [&head_position](const std::pair<int, int>& segment) {
                       return segment == head_position;
                     });
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  auto head_position = snake.get_head_position();
  auto food_position = food.get_position();
  return head_position == food_position;
}

void Rules::update_game_state(Snake& snake, Food& food, bool& game_over) const {
  // Check for boundary collision
  if (check_boundary_collision(snake)) {
    game_over = true;
    return;
  }
  
  // Check for self collision
  if (check_self_collision(snake)) {
    game_over = true;
    return;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    snake.grow();
    food.generate(map_.get_width() - 1, map_.get_height() - 1);
  }
}
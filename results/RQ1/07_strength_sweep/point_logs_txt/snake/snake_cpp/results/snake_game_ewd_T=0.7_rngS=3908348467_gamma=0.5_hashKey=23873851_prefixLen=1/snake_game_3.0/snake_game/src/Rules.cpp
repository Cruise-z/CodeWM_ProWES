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
  // Check collision with map boundaries
  if (!map.is_within_bounds(snake.get_position())) {
    return true;
  }
  
  // Check self-collision
  return check_self_collision(snake);
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  if (!food.is_active()) {
    return false;
  }
  
  return snake.get_position() == food.get_position();
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    snake.grow();
    food.consume();
    food.generate(snake);
  }
  
  // Move snake
  snake.move();
}

bool Rules::check_self_collision(const Snake& snake) const {
  const auto& body = snake.get_body();
  if (body.size() < 2) {
    return false;
  }
  
  // Check if head collides with any body segment
  const Position& head = body.front();
  return std::any_of(body.begin() + 1, body.end(),
                     [&head](const Position& pos) { return pos == head; });
}
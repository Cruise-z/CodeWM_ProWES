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

Rules::Rules() = default;

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head is outside the map boundaries
  return !map.is_within_bounds(snake.get_position());
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  return positions_equal(snake.get_position(), food.get_position());
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check if food was consumed
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    // Consume the food
    food.consume();
    // Generate new food
    food.generate();
  }
}

bool Rules::positions_equal(const Position& pos1, const Position& pos2) const {
  return (pos1.first == pos2.first && pos1.second == pos2.second);
}
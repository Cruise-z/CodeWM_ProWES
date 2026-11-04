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

namespace snake_game {

Rules::Rules()
    : game_over_(false) {
}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
  // Check if snake head collides with boundaries
  return map.check_collision(snake.get_position());
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
  // Check if snake head position matches food position
  return (snake.get_position() == food.get_position());
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
  // Check for collision and end game if needed
  if (check_collision(snake, map)) {
    game_over_ = true;
    return;
  }
  
  // Check for food consumption
  if (check_food_consumption(snake, food)) {
    // Grow the snake
    snake.grow();
    
    // Consume the food
    food.consume();
    
    // Generate new food
    food.generate(map.min_boundary_, map.max_boundary_);
  }
}

}  // namespace snake_game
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

#include "Food.h"
#include "Map.h"
#include "Snake.h"
#include <algorithm>
#include <functional>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a random position within the given map.
 * 
 * @param map The game map where food will be placed.
 */
Food::Food(const Map& map)
    : available_(true),
      rng_(std::random_device{}()) {
  Generate(map, Snake(Point{0, 0}, Direction::RIGHT));
}

/**
 * @brief Generates new food at a random position on the map.
 * 
 * Places the food at a position that does not overlap with the snake's body.
 * 
 * @param map The game map where food will be generated.
 * @param snake The snake whose body positions should be avoided.
 */
void Food::Generate(const Map& map, const Snake& snake) {
  if (available_) {
    // If food is already available, we don't need to generate a new one
    return;
  }

  // Get all body positions of the snake
  const auto& snake_body = snake.GetBody();
  
  // Create a lambda to check if a point is occupied by the snake
  auto is_snake_position = [&snake_body](const Point& point) -> bool {
    return std::find(snake_body.begin(), snake_body.end(), point) != snake_body.end();
  };
  
  // Generate a random position until we find one that's not occupied by the snake
  std::uniform_int_distribution<int> x_dist(0, map.GetWidth() - 1);
  std::uniform_int_distribution<int> y_dist(0, map.GetHeight() - 1);
  
  Point new_position;
  do {
    new_position = {x_dist(rng_), y_dist(rng_)};
  } while (is_snake_position(new_position) || !map.IsWithinBounds(new_position));
  
  position_ = new_position;
  available_ = true;
}

/**
 * @brief Consumes the current food item.
 * 
 * Marks the food as eaten. After consumption, the food should be regenerated.
 */
void Food::Consume() {
  available_ = false;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food as a Point.
 */
const Point& Food::GetPosition() const {
  return position_;
}

/**
 * @brief Checks if food is currently available.
 * 
 * @return true if food exists and hasn't been consumed, false otherwise.
 */
bool Food::IsAvailable() const {
  return available_;
}
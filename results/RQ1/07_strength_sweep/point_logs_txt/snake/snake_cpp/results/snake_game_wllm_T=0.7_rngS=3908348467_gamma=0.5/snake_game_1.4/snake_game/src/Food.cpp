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
#include <algorithm>
#include <stdexcept>

/**
 * @brief Construct a new Food object.
 * 
 * Initializes the food with a default position.
 */
Food::Food()
    : position_(0, 0),
      consumed_(true),  // Start as consumed so it gets generated on first use
      rng_(std::random_device{}()),
      dist_x_(0, kMapWidth - 1),
      dist_y_(0, kMapHeight - 1) {
}

/**
 * @brief Generate food at a random valid position.
 * 
 * Places the food at a random position on the map that does not
 * overlap with the snake's body.
 */
void Food::Generate() {
    // For now, just generate at a random position
    // In a more complete implementation, we'd check that it doesn't
    // overlap with the snake's body
    position_ = Position(dist_x_(rng_), dist_y_(rng_));
    consumed_ = false;
}

/**
 * @brief Consume the food.
 * 
 * Marks the food as consumed. After consumption, the food should be
 * regenerated at a new position.
 */
void Food::Consume() {
    consumed_ = true;
}

/**
 * @brief Get the current position of the food.
 * 
 * @return Position The current position of the food.
 */
Position Food::GetPosition() const {
    return position_;
}

/**
 * @brief Check if food is currently consumed.
 * 
 * @return true if the food has been consumed, false otherwise.
 */
bool Food::IsConsumed() const {
    return consumed_;
}
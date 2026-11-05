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
 * @brief Constructs a new Food instance.
 * 
 * @param map Reference to the game map to determine valid food positions
 */
Food::Food(const Map& map)
    : map_(map),
      rng_(rd_()) {}

/**
 * @brief Generates food at a random position on the map.
 * 
 * @return Position where food was generated
 */
Position Food::generate() {
    // Generate random coordinates within map bounds
    std::uniform_int_distribution<int> x_dist(0, map_.getWidth() - 1);
    std::uniform_int_distribution<int> y_dist(0, map_.getHeight() - 1);
    
    Position food_pos(x_dist(rng_), y_dist(rng_));
    
    // In a more complex implementation, we might want to ensure
    // the food doesn't spawn on top of the snake
    // For now, we'll just return the randomly generated position
    
    return food_pos;
}

/**
 * @brief Consumes food at the specified position.
 * 
 * @param position Position of the food to consume
 * @return true if food was consumed successfully, false otherwise
 */
bool Food::consume(const Position& position) {
    // In a more complex implementation, this might check if
    // the position actually contains food
    // For now, we'll assume the position is valid and consume it
    
    // Return true to indicate successful consumption
    return true;
}
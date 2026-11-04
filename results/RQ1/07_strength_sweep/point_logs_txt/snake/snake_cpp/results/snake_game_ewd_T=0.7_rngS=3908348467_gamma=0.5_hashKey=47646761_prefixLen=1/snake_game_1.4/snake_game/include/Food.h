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

#ifndef INCLUDE_FOOD_H_
#define INCLUDE_FOOD_H_

#include "Map.h"
#include <random>

/**
 * @brief Food entity class.
 * 
 * This class represents the food in the game, handling its generation
 * and consumption mechanics.
 */
class Food {
 public:
  /**
   * @brief Constructs a new Food instance.
   * 
   * @param map Reference to the game map to determine valid food positions
   */
  explicit Food(const Map& map);

  /**
   * @brief Generates food at a random position on the map.
   * 
   * @return Position where food was generated
   */
  Position generate();

  /**
   * @brief Consumes food at the specified position.
   * 
   * @param position Position of the food to consume
   * @return true if food was consumed successfully, false otherwise
   */
  bool consume(const Position& position);

 private:
  // Reference to the game map
  const Map& map_;
  
  // Random number generator for food placement
  std::mt19937 rng_;
  
  // Random device for seeding the generator
  std::random_device rd_;
};

#endif  // INCLUDE_FOOD_H_
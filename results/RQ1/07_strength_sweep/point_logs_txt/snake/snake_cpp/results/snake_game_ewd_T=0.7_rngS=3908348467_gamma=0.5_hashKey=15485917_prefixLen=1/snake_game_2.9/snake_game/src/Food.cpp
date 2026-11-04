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
#include <cstdlib>
#include <ctime>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food at a default position.
 */
Food::Food() : position_(Point(0, 0)) {
    // Seed the random number generator
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

/**
 * @brief Generates new food at the specified position.
 * 
 * @param position The position where the food should be generated
 */
void Food::generate(const Point& position) {
    position_ = position;
}

/**
 * @brief Consumes the current food item.
 * 
 * This method marks the food as consumed, typically resetting its position
 * to a new random location.
 */
void Food::consume() {
    // In a more complex implementation, this would generate a new random position
    // For now, we'll set it to a fixed position to demonstrate consumption
    position_ = Point(-1, -1);  // Mark as consumed with invalid position
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point The current position of the food
 */
Point Food::getPosition() const {
    return position_;
}
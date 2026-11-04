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
#include <utility>

/**
 * @brief Default constructor for Food.
 * 
 * Initializes the food with no position and sets presence flag to false.
 */
Food::Food() : present_(false) {}

/**
 * @brief Generates food at a specified position.
 * 
 * @param position The (x, y) coordinates where food should be generated.
 */
void Food::generate(std::pair<int, int> position) {
    position_ = position;
    present_ = true;
}

/**
 * @brief Consumes the food, which typically triggers snake growth.
 * 
 * @return True if food was successfully consumed, false otherwise.
 */
bool Food::consume() {
    if (!present_) {
        return false;
    }
    
    present_ = false;
    return true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The (x, y) coordinates of the food.
 */
std::pair<int, int> Food::getPosition() const {
    return position_;
}

/**
 * @brief Checks if food is currently present on the map.
 * 
 * @return True if food exists, false otherwise.
 */
bool Food::isPresent() const {
    return present_;
}
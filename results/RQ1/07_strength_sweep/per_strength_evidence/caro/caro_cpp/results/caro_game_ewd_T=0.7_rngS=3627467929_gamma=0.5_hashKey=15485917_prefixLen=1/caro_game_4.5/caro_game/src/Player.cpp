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

#include "Player.h"
#include <stdexcept>

/**
 * @brief Constructs a new Player object.
 * 
 * Initializes the player with a default identifier.
 * 
 * @param player_id The identifier for the player (1 or 2)
 */
Player::Player(int player_id) : player_id_(player_id) {
    if (player_id != 1 && player_id != 2) {
        throw std::invalid_argument("Player ID must be 1 or 2");
    }
}

/**
 * @brief Places a mark on the board at the specified position.
 * 
 * @param position The index of the board cell where the mark should be placed (0-8).
 * @return int The mark value (1 for player 1, 2 for player 2) that was placed.
 */
int Player::place_mark(int position) {
    if (position < 0 || position >= 9) {
        throw std::out_of_range("Position must be between 0 and 8");
    }
    
    // In a real implementation, this would place the mark on the actual board
    // For this simplified version, we just return the player's mark
    return player_id_;
}

/**
 * @brief Gets the player's identifier.
 * 
 * @return int The player's identifier (1 or 2).
 */
int Player::get_player_id() const {
    return player_id_;
}
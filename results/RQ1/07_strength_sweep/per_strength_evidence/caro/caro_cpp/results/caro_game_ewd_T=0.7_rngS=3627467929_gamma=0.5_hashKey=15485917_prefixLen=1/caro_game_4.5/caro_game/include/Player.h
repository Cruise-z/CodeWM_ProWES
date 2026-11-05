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

#ifndef INCLUDE_PLAYER_H_
#define INCLUDE_PLAYER_H_

#include <vector>

/**
 * @brief Represents a player in the Tic Tac Toe game.
 * 
 * This class handles player-specific actions such as placing marks on the board.
 */
class Player {
 public:
    /**
     * @brief Constructs a new Player object.
     * 
     * Initializes the player with a default identifier.
     */
    Player();

    /**
     * @brief Places a mark on the board at the specified position.
     * 
     * @param position The index of the board cell where the mark should be placed (0-8).
     * @return int The mark value (1 for player 1, 2 for player 2) that was placed.
     */
    int place_mark(int position);

    /**
     * @brief Gets the player's identifier.
     * 
     * @return int The player's identifier (1 or 2).
     */
    int get_player_id() const;

 private:
    int player_id_;  /**< Identifier for the player (1 or 2) */
};

#endif  // INCLUDE_PLAYER_H_
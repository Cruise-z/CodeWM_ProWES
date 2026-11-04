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
 * This class handles player-related operations such as placing marks on the board.
 */
class Player {
 public:
    /**
     * @brief Constructs a new Player object.
     * 
     * Initializes a player with default values.
     */
    Player();

    /**
     * @brief Places a mark on the board at the specified position.
     * 
     * @param position The index of the board cell where the mark should be placed (0-8).
     * @return true if the mark was placed successfully, false otherwise.
     */
    bool place_mark(std::vector<int>& board, int position);

 private:
    static const int kEmptyCell = 0;  ///< Represents an empty cell on the board
    static const int kPlayer1Mark = 1;  ///< Mark representing player 1
    static const int kPlayer2Mark = 2;  ///< Mark representing player 2
};

#endif  // INCLUDE_PLAYER_H_
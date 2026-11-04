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

/**
 * @brief Represents a player in the Tic Tac Toe game.
 * 
 * This class encapsulates the behavior of a player, specifically the ability
 * to place marks on the game board.
 */
class Player {
 public:
    /**
     * @brief Places a mark at the specified position.
     * 
     * This method simulates a player making a move by placing their mark
     * at the given position on the board.
     * 
     * @param position The position (0-8) where the mark should be placed
     */
    void place_mark(int position);
};

#endif  // INCLUDE_PLAYER_H_
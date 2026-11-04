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
 * This class handles player-specific actions such as placing marks on the board.
 */
class Player {
 public:
    /**
     * @brief Constructs a new Player object.
     * 
     * Initializes the player with default values.
     */
    Player();

    /**
     * @brief Places a mark on the board at the specified position.
     * 
     * @param position The position (0-8) on the board where the mark should be placed.
     * @return true if the mark was placed successfully, false otherwise.
     */
    bool place_mark(int position);

 private:
    // Player identifier, could be 1 or 2
    int player_id_;
};

#endif  // INCLUDE_PLAYER_H_
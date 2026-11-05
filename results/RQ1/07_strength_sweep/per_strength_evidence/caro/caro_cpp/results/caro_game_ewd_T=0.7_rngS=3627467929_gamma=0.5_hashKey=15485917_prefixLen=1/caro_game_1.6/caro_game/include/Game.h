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

#ifndef INCLUDE_GAME_H_
#define INCLUDE_GAME_H_

class Player;
class Rules;

/**
 * @brief Orchestrates the Tic-Tac-Toe game flow
 * 
 * This class manages the overall game state and coordinates
 * between players and game rules.
 */
class Game {
 public:
  /**
   * @brief Construct a new Game object
   */
  Game();

  /**
   * @brief Destroy the Game object
   */
  ~Game();

  /**
   * @brief Start the game execution
   * 
   * Initializes the game state and begins the game loop
   */
  void start_game();

  /**
   * @brief End the game execution
   * 
   * Cleans up resources and finalizes the game state
   */
  void end_game();

 private:
  Player* player1_;  ///< First player in the game
  Player* player2_;  ///< Second player in the game
  Rules* rules_;     ///< Game rules manager
};

#endif  // INCLUDE_GAME_H_
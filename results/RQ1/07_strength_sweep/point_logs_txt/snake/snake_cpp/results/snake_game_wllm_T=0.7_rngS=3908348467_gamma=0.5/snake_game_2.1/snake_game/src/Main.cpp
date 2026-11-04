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

#include "Game.h"
#include <iostream>

/**
 * @brief Main entry point of the application.
 * 
 * This function initializes the game and starts the main game loop.
 * It serves as a thin runtime bootstrap that delegates all game logic
 * to the Game class.
 * 
 * @return int Exit status of the program.
 */
int main() {
    try {
        // Create the game instance
        Game game;
        
        // Run the game
        game.Run();
        
        return 0;
    } catch (const std::exception& e) {
        std::cerr << "Error occurred: " << e.what() << std::endl;
        return 1;
    }
}
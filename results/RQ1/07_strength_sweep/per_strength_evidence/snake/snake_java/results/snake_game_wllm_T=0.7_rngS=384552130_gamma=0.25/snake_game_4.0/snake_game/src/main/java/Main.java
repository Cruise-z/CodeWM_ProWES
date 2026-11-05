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

/**
 * Main class to bootstrap the Snake game application.
 * This is a thin runtime entry point that initializes and starts the game.
 */
public class Main {
  
  /**
   * Entry point of the application.
   * Creates a new Game instance and starts it.
   *
   * @param args Command line arguments (not used)
   */
  public static void main(String[] args) {
    // Create a new game instance
    Game game = new Game();
    
    // Start the game
    game.start();
  }
}
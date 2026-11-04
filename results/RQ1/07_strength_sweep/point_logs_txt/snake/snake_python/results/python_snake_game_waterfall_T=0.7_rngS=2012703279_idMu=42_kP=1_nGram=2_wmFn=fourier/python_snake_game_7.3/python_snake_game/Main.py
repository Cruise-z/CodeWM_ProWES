"""
Main entry point for the Snake Game application.
This module serves as the thin runtime bootstrap that initializes and runs the game.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to initialize and run the Snake Game.
    
    This function sets up the pygame environment and creates an instance of the Game
    class to manage the game loop and overall game state.
    """
    # Initialize pygame
    pygame.init()
    
    # Create and run the game
    game = Game()
    game.run_game()
    
    # Quit pygame when the game ends
    pygame.quit()


if __name__ == "__main__":
    main()
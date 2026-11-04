"""
Main entry point for the Snake game application.
This module serves as the runtime bootstrap and initializes the game.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to initialize and run the Snake game.
    
    This function sets up the Pygame environment and runs the main game loop.
    It handles initialization, event processing, and game state management.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create and run the game
    game = Game()
    game.run_game()
    
    # Quit Pygame when the game ends
    pygame.quit()


if __name__ == "__main__":
    main()
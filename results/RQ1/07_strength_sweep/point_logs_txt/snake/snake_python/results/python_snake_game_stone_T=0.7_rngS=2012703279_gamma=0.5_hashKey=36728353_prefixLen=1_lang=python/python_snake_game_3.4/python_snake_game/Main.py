"""
Main entry point for the Python Snake Game.

This module serves as the runtime bootstrap for the game,
initializing the pygame environment and running the main game loop.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """Initialize pygame and start the game."""
    pygame.init()
    
    # Create and run the game
    game = Game()
    game.run_game()
    
    pygame.quit()


if __name__ == "__main__":
    main()
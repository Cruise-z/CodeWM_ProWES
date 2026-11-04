"""
Main entry point for the Python Snake Game.

This module serves as the runtime bootstrap for the game,
initializing the game environment and running the main game loop.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """Initialize and run the snake game."""
    # Initialize pygame
    pygame.init()
    
    # Create and run the game
    game = Game()
    game.run_game()
    
    # Quit pygame when the game ends
    pygame.quit()


if __name__ == "__main__":
    main()
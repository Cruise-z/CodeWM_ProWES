"""
Main entry point for the Snake Game application.
This module serves as the thin runtime bootstrap that initializes
the game and handles the main execution loop.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to run the Snake Game.
    
    Initializes Pygame, creates a Game instance, and runs the game loop.
    Handles game termination and cleanup.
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
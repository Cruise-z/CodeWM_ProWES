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
    Handles game events and updates the display.
    """
    # Initialize Pygame
    pygame.init()
    
    # Create game instance
    game = Game()
    
    # Run the game
    game.run_game()
    
    # Quit Pygame when done
    pygame.quit()


if __name__ == "__main__":
    main()
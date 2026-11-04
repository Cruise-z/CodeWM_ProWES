"""
Main entry point for the Snake game.

This module serves as the runtime bootstrap for the snake game,
initializing the pygame environment and starting the game loop.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to initialize and run the Snake game.
    
    Initializes pygame, creates a Game instance, and runs the game loop.
    Handles the main event loop and quits pygame when the game ends.
    """
    # Initialize pygame
    pygame.init()
    
    # Create a Game instance
    game = Game()
    
    # Run the game
    game.run_game()
    
    # Quit pygame when the game ends
    pygame.quit()


if __name__ == "__main__":
    main()
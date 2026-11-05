"""
Main entry point for the Python Snake Game.

This module serves as the runtime bootstrap for the game,
initializing the pygame environment and running the main game loop.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to initialize and run the snake game.
    
    Initializes pygame, creates a game instance, and runs the game loop.
    Handles game exit conditions and cleanup.
    """
    # Initialize pygame
    pygame.init()
    
    # Create game instance
    game = Game()
    
    # Run the game
    game.run_game()
    
    # Quit pygame when game ends
    pygame.quit()


if __name__ == "__main__":
    main()
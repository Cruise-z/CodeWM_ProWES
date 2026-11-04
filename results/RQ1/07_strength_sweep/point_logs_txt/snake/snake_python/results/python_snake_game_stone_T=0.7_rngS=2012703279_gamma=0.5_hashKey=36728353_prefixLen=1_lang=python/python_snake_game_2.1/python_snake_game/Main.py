"""
Main entry point for the Python Snake Game.

This module serves as the runtime bootstrap for the game,
initializing the pygame environment and starting the game loop.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to initialize and run the snake game.
    
    This function sets up the pygame environment, creates a game instance,
    and runs the main game loop until the game ends.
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
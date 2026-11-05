"""
Main entry point for the Snake game application.
This file serves as the runtime bootstrap and initializes the game.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to initialize and run the Snake game.
    
    This function sets up the Pygame environment and starts the game loop.
    It handles the initialization of the game window and manages the overall
    execution flow of the application.
    
    Returns:
        None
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
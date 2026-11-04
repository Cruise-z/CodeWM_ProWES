"""
Main entry point for the Snake Game application.
This file serves as the runtime bootstrap and initializes the game.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to run the Snake Game.
    
    Initializes pygame, creates a game instance, and runs the game loop.
    Handles game termination and cleanup.
    """
    # Initialize pygame
    pygame.init()
    
    # Create game instance
    game = Game()
    
    # Run the game
    game.run_game()
    
    # Quit pygame
    pygame.quit()


if __name__ == "__main__":
    main()
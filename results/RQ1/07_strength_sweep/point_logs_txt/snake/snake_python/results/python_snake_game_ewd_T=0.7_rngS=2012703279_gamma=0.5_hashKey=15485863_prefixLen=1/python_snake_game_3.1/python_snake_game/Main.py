"""
Main entry point for the Snake Game application.

This module serves as the runtime bootstrap for the snake game,
initializing the game and handling the main execution loop.
"""

import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to run the Snake Game.
    
    Initializes pygame, creates a game instance, and runs the main game loop.
    Handles quitting the application gracefully.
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
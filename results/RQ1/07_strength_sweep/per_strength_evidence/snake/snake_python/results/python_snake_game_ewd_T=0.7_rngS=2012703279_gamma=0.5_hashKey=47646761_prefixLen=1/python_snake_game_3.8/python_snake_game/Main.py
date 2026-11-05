"""
Main entry point for the Snake game.

This module serves as the runtime bootstrap for the snake game,
initializing the game environment and starting the main game loop.
"""

import pygame
from python_snake_game.game import Game


def main():
    """
    Main function to run the snake game.
    
    Initializes pygame, creates a game instance, and runs the game loop.
    Handles game events and updates the display.
    
    Returns:
        str: Game status message
    """
    # Initialize pygame
    pygame.init()
    
    # Create game instance
    game = Game()
    
    # Run the game
    result = game.run_game()
    
    # Quit pygame
    pygame.quit()
    
    return result


if __name__ == "__main__":
    main()
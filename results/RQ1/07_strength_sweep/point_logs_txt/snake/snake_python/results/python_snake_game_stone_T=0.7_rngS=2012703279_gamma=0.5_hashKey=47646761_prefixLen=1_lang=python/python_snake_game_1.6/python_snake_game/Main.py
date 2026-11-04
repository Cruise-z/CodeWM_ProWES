"""
Main entry point for the Snake game application.
This module serves as the runtime bootstrap and initializes the game.
"""

import pygame
from python_snake_game.game import Game


def main():
    """
    Main function to run the Snake game.
    
    Initializes pygame, creates a Game instance, and runs the game loop.
    Handles game exit conditions and cleanup.
    
    Returns:
        str: Status message indicating successful execution.
    """
    # Initialize pygame
    pygame.init()
    
    # Create and run the game
    game = Game()
    game.run_game()
    
    # Quit pygame
    pygame.quit()
    
    return "Game executed successfully"


if __name__ == "__main__":
    main()
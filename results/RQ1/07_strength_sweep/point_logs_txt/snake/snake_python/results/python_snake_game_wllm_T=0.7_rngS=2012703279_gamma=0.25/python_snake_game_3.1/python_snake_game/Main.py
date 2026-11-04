"""
Main entry point for the Python Snake Game.

This module serves as the runtime bootstrap for the game,
initializing the game components and managing the game loop.
"""

import pygame
from python_snake_game.game import Game


def main():
    """Main function to start and run the snake game."""
    # Initialize pygame
    pygame.init()
    
    # Create and run the game
    game = Game()
    game.run_game()
    
    # Quit pygame when game ends
    pygame.quit()


if __name__ == "__main__":
    main()
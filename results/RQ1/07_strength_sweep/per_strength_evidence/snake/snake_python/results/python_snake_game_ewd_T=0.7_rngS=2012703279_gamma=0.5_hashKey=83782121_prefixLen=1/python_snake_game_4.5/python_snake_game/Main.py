"""
Main entry point for the Snake game application.
This file serves as the runtime bootstrap and initializes the game.
"""

import pygame
from python_snake_game.game import Game


def main():
    """Main function to run the snake game."""
    # Initialize pygame
    pygame.init()
    
    # Create and run the game
    game = Game()
    game.run_game()
    
    # Quit pygame when done
    pygame.quit()


if __name__ == "__main__":
    main()
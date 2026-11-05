"""
Main entry point for the Snake Game application.
This module serves as the runtime bootstrap and initializes the game.
"""

import sys
import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to run the Snake Game.
    
    Initializes pygame, creates a game instance, and runs the game loop.
    Handles game exit conditions and cleanup.
    """
    # Initialize pygame
    pygame.init()
    
    try:
        # Create and run the game
        game = Game()
        game.run_game()
    except Exception as e:
        print(f"An error occurred during game execution: {e}")
        sys.exit(1)
    finally:
        # Clean up pygame resources
        pygame.quit()


if __name__ == "__main__":
    main()
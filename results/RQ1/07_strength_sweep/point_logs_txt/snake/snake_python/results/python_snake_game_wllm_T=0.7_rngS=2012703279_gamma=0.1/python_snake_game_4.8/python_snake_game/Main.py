"""
Main entry point for the Python Snake Game.

This module serves as the runtime bootstrap for the game,
initializing the pygame environment and starting the game loop.
"""

import sys
import pygame
from python_snake_game.game import Game


def main() -> None:
    """
    Main function to initialize and run the snake game.
    
    This function sets up the pygame environment, creates a game instance,
    and runs the main game loop until the game ends or window is closed.
    """
    # Initialize pygame
    pygame.init()
    
    # Create game instance
    game = Game()
    
    # Run the game
    try:
        game.run_game()
    except Exception as e:
        print(f"An error occurred during game execution: {e}")
        sys.exit(1)
    finally:
        # Quit pygame
        pygame.quit()


if __name__ == "__main__":
    main()
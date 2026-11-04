"""
Main entry point for the Snake Game application.
This module serves as the thin runtime bootstrap that initializes and runs the game.
"""

import sys
from typing import Optional

from python_snake_game.game import Game


def main() -> Optional[str]:
    """
    Main function to run the Snake Game.
    
    Returns:
        Optional[str]: Game result status or None if game exits normally.
    """
    try:
        # Initialize and run the game
        game = Game()
        return game.run_game()
    except KeyboardInterrupt:
        print("\nGame interrupted by user.")
        return "interrupted"
    except Exception as e:
        print(f"An error occurred: {e}")
        return "error"


if __name__ == "__main__":
    result = main()
    sys.exit(0 if result is None else 1)
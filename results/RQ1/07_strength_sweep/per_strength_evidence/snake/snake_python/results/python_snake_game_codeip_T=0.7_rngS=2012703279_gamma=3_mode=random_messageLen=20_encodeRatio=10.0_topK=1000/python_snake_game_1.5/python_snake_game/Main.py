"""
Main entry point for the Snake game application.
This module serves as the runtime bootstrap and initializes the game.
"""

import sys
from typing import Optional

from python_snake_game.game import Game


def main() -> Optional[str]:
    """
    Main function to start the Snake game.
    
    Returns:
        Optional[str]: Game result status or None if unsuccessful.
    """
    try:
        # Initialize and run the game
        game = Game()
        return game.run_game()
    except Exception as e:
        print(f"Error running game: {e}")
        return None


if __name__ == "__main__":
    result = main()
    if result is None:
        sys.exit(1)
    else:
        sys.exit(0)
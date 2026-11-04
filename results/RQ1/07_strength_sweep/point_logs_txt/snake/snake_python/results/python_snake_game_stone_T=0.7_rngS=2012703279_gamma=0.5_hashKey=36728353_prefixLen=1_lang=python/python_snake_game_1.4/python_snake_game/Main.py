"""
Main entry point for the Snake Game application.
This module serves as the runtime bootstrap and initializes the game.
"""

import sys
from typing import Optional

from python_snake_game.game import Game


def main() -> Optional[str]:
    """
    Main function to start the Snake Game.
    
    Returns:
        Optional[str]: Game status message or None if successful.
    """
    try:
        # Initialize and run the game
        game = Game()
        return game.run_game()
    except Exception as e:
        print(f"Error running game: {e}")
        return str(e)


if __name__ == "__main__":
    # Run the main function and exit with appropriate code
    result = main()
    sys.exit(0 if result is None else 1)
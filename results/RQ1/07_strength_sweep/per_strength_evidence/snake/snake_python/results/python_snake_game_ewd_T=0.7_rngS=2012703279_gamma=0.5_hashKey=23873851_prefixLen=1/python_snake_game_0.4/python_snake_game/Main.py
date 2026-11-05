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
        Optional[str]: Game result status or None if successful.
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
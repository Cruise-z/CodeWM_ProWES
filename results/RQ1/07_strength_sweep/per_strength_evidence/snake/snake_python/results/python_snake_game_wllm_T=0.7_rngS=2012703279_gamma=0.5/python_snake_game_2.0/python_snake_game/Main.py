"""
Main entry point for the Snake game application.
This module serves as the runtime bootstrap and initializes the game.
"""

import sys
from python_snake_game.game import Game


def main() -> str:
    """
    Main function to start the Snake game.
    
    Returns:
        str: Game result status.
    """
    try:
        # Initialize and run the game
        game = Game()
        return game.run_game()
    except Exception as e:
        print(f"Error running game: {e}")
        return "error"


if __name__ == "__main__":
    # Run the main function and exit with the returned status
    sys.exit(main())
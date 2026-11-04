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
        str: Status message indicating the result of the game execution.
    """
    try:
        # Initialize and run the game
        game = Game()
        return game.run_game()
    except Exception as e:
        print(f"An error occurred during game execution: {e}")
        return "error"


if __name__ == "__main__":
    # Execute the main function and exit with appropriate status code
    result = main()
    sys.exit(0 if result == "success" else 1)
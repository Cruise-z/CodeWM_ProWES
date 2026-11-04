"""
Main entry point for the Snake Game application.
This module serves as the runtime bootstrap and initializes the game.
"""

import sys
from python_snake_game.game import Game


def main() -> str:
    """
    Main function to start the Snake Game.
    
    Returns:
        str: Status message indicating the result of the game execution.
    """
    try:
        # Initialize and run the game
        game = Game()
        return game.run_game()
    except Exception as e:
        # Handle any unexpected errors during game execution
        return f"Error occurred during game execution: {str(e)}"


if __name__ == "__main__":
    # Execute the main function and exit with appropriate status code
    result = main()
    print(result)
    sys.exit(0 if result == "Game completed successfully" else 1)
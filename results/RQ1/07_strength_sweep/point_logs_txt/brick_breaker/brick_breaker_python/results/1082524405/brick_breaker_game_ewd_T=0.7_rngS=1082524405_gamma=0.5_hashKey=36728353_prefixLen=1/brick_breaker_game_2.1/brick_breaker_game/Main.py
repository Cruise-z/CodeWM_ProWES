"""Main entry point for the brick breaker game."""

import sys
from brick_breaker.game import Game


def main() -> str:
    """Run the brick breaker game.
    
    Returns:
        str: Status message indicating successful completion.
    """
    try:
        game = Game()
        game.run()
        return "Game completed successfully"
    except Exception as e:
        print(f"Error running game: {e}")
        sys.exit(1)


if __name__ == "__main__":
    main()
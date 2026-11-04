"""Main entry point for the Brick Breaker game."""

import sys
from typing import Optional

from brick_breaker.game import Game


def main() -> Optional[str]:
    """Run the Brick Breaker game.

    Returns:
        Optional[str]: The result of the game run, or None if unsuccessful.
    """
    try:
        game = Game()
        return game.run()
    except Exception as e:
        print(f"An error occurred while running the game: {e}")
        return None


if __name__ == "__main__":
    result = main()
    sys.exit(0 if result else 1)
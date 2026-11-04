"""Entry point for the brick breaker game."""

import sys
from typing import Final

from brick_breaker.game import Game

# Constants
GAME_TITLE: Final[str] = "Brick Breaker"
SCREEN_WIDTH: Final[int] = 800
SCREEN_HEIGHT: Final[int] = 600


def main() -> int:
    """Main function to run the brick breaker game.

    Returns:
        int: Exit code (0 for success, non-zero for error).
    """
    try:
        # Initialize and run the game
        game = Game(
            title=GAME_TITLE,
            width=SCREEN_WIDTH,
            height=SCREEN_HEIGHT
        )
        game.run()
        return 0
    except Exception as e:
        print(f"An error occurred: {e}", file=sys.stderr)
        return 1


if __name__ == "__main__":
    sys.exit(main())
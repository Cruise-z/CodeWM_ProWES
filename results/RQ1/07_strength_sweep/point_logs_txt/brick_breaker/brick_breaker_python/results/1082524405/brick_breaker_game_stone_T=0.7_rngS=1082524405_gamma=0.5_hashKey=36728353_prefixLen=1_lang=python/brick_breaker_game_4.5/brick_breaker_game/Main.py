"""Main entry point for the brick breaker game."""

import sys
from typing import NoReturn

from brick_breaker.game import Game


def main() -> NoReturn:
    """Run the brick breaker game."""
    try:
        game = Game()
        game.run()
    except KeyboardInterrupt:
        print("Game interrupted by user.")
        sys.exit(0)
    except Exception as e:
        print(f"An error occurred: {e}")
        sys.exit(1)


if __name__ == "__main__":
    main()
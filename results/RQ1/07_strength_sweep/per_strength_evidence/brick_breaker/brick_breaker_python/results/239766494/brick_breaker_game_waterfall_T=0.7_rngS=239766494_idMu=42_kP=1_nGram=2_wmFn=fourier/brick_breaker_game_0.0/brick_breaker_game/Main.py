"""Entry point for the brick breaker game."""

import sys
from brick_breaker.game import Game


def main() -> str:
    """Run the brick breaker game.

    Returns:
        str: A message indicating the game has started.
    """
    try:
        game = Game()
        game.run()
        return "Game completed successfully"
    except Exception as e:
        print(f"An error occurred: {e}", file=sys.stderr)
        return f"Game failed with error: {e}"


if __name__ == "__main__":
    main()
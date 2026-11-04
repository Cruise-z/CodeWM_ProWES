"""
Entry point for the brick breaker game.

This module serves as the runtime bootstrap for the brick breaker game,
initializing the game and running the main loop.
"""

from brick_breaker.game import Game


def main() -> None:
    """Run the brick breaker game."""
    game = Game()
    game.run()


if __name__ == "__main__":
    main()
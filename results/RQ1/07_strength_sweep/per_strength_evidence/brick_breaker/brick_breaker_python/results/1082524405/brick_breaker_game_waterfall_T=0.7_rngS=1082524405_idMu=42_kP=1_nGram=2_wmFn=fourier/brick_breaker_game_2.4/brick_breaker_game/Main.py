"""
Main entry point for the brick breaker game.

This module serves as the runtime bootstrap for the game, initializing
the game components and managing the main execution loop.
"""

from brick_breaker.game import Game


def main() -> None:
    """Initialize and run the brick breaker game."""
    game = Game()
    game.run()


if __name__ == "__main__":
    main()
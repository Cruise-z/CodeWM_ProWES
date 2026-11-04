"""
Main entry point for the Brick Breaker game.

This module serves as the runtime bootstrap for the game,
initializing the game environment and starting the main loop.
"""

from brick_breaker.game import Game


def main() -> None:
    """Entry point function that initializes and runs the game."""
    game = Game()
    game.run()


if __name__ == "__main__":
    main()
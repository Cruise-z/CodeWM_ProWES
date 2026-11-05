"""
Main entry point for the Brick Breaker game.

This module serves as the runtime bootstrap for the game,
initializing and running the main game loop.
"""

from brick_breaker.game import Game


def main() -> str:
    """Run the main game loop."""
    game = Game()
    return game.run()


if __name__ == "__main__":
    main()
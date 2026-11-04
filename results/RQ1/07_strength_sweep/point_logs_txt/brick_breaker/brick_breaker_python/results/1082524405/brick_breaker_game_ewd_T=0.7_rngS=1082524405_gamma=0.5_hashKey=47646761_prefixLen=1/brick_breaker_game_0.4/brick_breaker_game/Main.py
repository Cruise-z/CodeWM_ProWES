"""
Main entry point for the Brick Breaker game.

This module serves as the runtime bootstrap for the game,
initializing the game environment and starting the main loop.
"""

from brick_breaker.game import Game


def main() -> None:
    """Run the main game loop."""
    game = Game()
    game.run()


if __name__ == "__main__":
    main()
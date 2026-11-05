"""
Entry point for the Brick Breaker game.

This module serves as the runtime bootstrap for the game,
initializing the game loop and handling the main execution flow.
"""

from brick_breaker.game import Game


def main() -> None:
    """Run the main game loop."""
    game = Game()
    game.run()


if __name__ == "__main__":
    main()
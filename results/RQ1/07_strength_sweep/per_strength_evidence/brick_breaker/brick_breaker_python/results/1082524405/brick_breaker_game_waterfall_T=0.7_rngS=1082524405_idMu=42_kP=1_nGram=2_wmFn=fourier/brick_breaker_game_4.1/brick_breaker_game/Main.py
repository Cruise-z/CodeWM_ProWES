"""
Main entry point for the brick breaker game.

This module serves as the runtime bootstrap for the brick breaker game.
It initializes the game and starts the main loop.
"""

from brick_breaker.game import Game


def main() -> None:
    """Main function to start the brick breaker game."""
    game = Game()
    game.run()


if __name__ == "__main__":
    main()
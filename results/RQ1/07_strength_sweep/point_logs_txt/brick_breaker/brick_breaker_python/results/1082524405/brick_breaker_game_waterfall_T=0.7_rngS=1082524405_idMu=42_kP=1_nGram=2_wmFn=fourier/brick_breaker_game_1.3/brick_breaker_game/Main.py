"""
Main entry point for the Brick Breaker game.

This module serves as the runtime bootstrap for the game, initializing
the game loop and handling the main execution flow.
"""

from brick_breaker.game import Game


def main() -> str:
    """
    Main function to run the Brick Breaker game.

    Returns:
        str: A message indicating the game has started.
    """
    game = Game()
    game.run()
    return "Game completed"


if __name__ == "__main__":
    main()
"""Main entry point for the Brick Breaker game."""

from brick_breaker.game import Game


def main() -> str:
    """Run the Brick Breaker game.
    
    Returns:
        str: A message indicating the game has started.
    """
    game = Game()
    game.run()
    return "Game finished"


if __name__ == "__main__":
    main()
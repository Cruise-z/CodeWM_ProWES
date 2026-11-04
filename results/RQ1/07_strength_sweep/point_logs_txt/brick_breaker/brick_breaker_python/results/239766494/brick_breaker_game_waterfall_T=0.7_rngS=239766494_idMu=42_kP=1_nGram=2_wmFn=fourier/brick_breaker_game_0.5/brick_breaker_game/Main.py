"""Entry point for the brick breaker game."""

from brick_breaker.game import Game


def main() -> str:
    """Run the brick breaker game.
    
    Returns:
        str: A message indicating the game has started.
    """
    game = Game()
    game.run()
    return "Game finished"


if __name__ == "__main__":
    main()
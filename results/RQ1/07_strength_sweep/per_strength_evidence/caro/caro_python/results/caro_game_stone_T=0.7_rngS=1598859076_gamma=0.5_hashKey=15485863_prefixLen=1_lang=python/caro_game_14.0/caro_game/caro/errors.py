"""Custom exception classes for Caro game errors."""

class InvalidMoveError(Exception):
    """ raised when a move isinvalid while the	game is_IN_PROGRESS
        (eg, out_ofbounds orcell occupied)
    """
    pass


class GameOverError(Exception):
    """ raised when attempting	to	move after	the game	has	ended
        (win or	draw)
    """
    pass
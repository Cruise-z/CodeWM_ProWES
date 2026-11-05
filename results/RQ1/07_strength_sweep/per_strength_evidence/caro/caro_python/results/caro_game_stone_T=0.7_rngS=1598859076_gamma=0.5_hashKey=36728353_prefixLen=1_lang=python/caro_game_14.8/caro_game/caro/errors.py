"""Domain-specific exceptional conditions for Caro game operations"""

## caro/errors.py
class InvalidMoveError(Exception):
    """ raised when a.move is invalid while game.status == IN_PROGRESS
    (out of.bounds or cell already occupied) """

class GameOverError(Exception):
    """ raised when attempting to .move() after game has ended (Win or DRAW) """
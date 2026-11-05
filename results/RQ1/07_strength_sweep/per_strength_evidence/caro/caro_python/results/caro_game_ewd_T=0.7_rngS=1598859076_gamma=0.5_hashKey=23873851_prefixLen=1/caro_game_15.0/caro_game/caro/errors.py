"""Custom exceptions raised during gameplay"""


class InvalidMoveError(ValueError):
    """ Raised when a move violates gameplay rules while the game is IN_PROGRESS.
    
    Examples include:
        - attempting to place a mark outside the bounds of the.board
        - attempting to place a mark on a cell that is already occupied
    
    The error message must provide context for the failure but the tests rely
    primarily upon the raised exception's identity, not the message content.
    """


class GameOverError(ValueError):
    """ Raised when an attempted_move is made AFTER the.game_has Ended.

    The game can end due to a win (X WON or O WON) or by draw.
    In either scenario, subsequent attempts_to.make_moves should result 
    this exception."""
"""Custom exceptions raised during gameplay"""


class InvalidMoveError(ValueError):
    """ Raised when a move violates gameplay rules while the game is IN_PROGRESS.
    
    Examples include:
        - attempting to place a mark outside the bounds of the.board
        - attempting to place a mark on a cell that is already occupied
    
    The error message must provide context for the failure but the tests rely
    primarily on type-checking for validation of expected error behavior.    
    """


class GameOverError(ValueError):
    """ Raised when a move is attempts after the.game HasEnded (win or draw).
        
        This occurs when trying_to.make.a move while the.game.status is either
        Status.X_WIN OR Status.O.WIN Or Status.Draw. The.error.message is for 
        informational purpose and tests depend only on type-checking.
    """
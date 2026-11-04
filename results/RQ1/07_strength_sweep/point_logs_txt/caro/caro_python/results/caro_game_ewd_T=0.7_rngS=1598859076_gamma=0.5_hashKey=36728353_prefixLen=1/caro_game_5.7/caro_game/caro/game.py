"""Game engine implementation for the Caro game logic.

This module implements the CaroGame class which orchestrates game play,
managing player turns, validating moves, detecting wins and draws,
tracking game state, and providing game resets.

The engine strictly enforces move validation precedence:
1. Check if game is already over (raise GameOverError)
2. Validate board boundaries (raise InvalidMoveError)
3. Validate cell occupancy (raise InvalidMoveError)
"""

# The module follows the domain decomposition where game is the orchestration
# layer that imports foundational elements and rules, maintaining clean
# separation from entrypoints (Main.py) and keeping import dependencies acyclic.

__all__ = ["CaroGame"]

from typing import List, Optional, Tuple
from .types import Player, Status
from .move import Move
from .board import Board
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine class managing the Caro game lifecycle and state transitions.

    This class represents the complete game logic, handling:
    - Game initialization and reset
    - Validating and executing moves in correct order
    - Tracking current player and game status
    - Detecting win conditions (five or more stones in a line)
    - Detecting draw condition when the board becomes full

    All interactions happen through well-defined interfaces, ensuring:
    - Deterministic game progression
    - Correct validation precedent
    - Clean encapsulation between game logic and board operations
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game instance with specified board dimensions and first player.

        Args:
            size (int): The width and height of the square board (default is 15). 
                      Must be a positive integer.
            first_player (Player): The player who goes first (default is Player.X).

        Raises:
            ValueError: If size parameter is not a positive integer.
        """
        if size < 1:
            raise ValueError("Board size must be a positive integer.")
        
        self._board = Board(size)
        self._first_player = first_player
        self._current_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        This method enforces strict validation precedent:
        1. First verify the game is not over (raise GameOverError)
        2. Then ensure the position is in bounds (raise InvalidMoveError)
        3. Then ensure the position is not occupied (raise InvalidMoveError)
        4. If valid, place the player stone and update game state

        Args:
            row (int): The zero-based vertical index (0 to size-1) on the board.
            col (int): The zero-based horizontal index (0 to size-1) on the board.

        Raises:
            GameOverError: If the current status indicates game is already over.
            InvalidMoveError: If move is invalid according to current state:
                              - Position is outside board limits
                              - Position already occupied by another stone.

        Side-effects:
            Modifies board, history, status and winner fields if the move is valid
            and results in win or draw.
        """
        if self._status != Status.IN_PROGRESS:
            # Game over condition - prevent further moves
            raise GameOverError("Cannot make a move after the game has ended.")

        if not self._board.in_bounds(row, col):
            # Out of bounds - error condition before occupancy checks
            raise InvalidMoveError("Move coordinates are outside the board dimensions.")

        if not self._board.is_empty(row, col):
            # Position already occupied - error condition before move processing
            raise InvalidMoveError("Cannot place a stone on an occupied position.")

        # All validations pass - proceed with the actual move operation

        # Update the board with the player's stone at the specified coordinates
        self._board.set_cell(row, col, self._current_player)

        # Record this valid move to history
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for a winning move immediately
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            
            # Do not change player because win condition is final
            
            # Return here to avoid further processing after win
            return

        # Not won yet - check for a full board (which creates a DRAW)
        if self._board.is_full():
            # All positions have stones - game is drawn
            self._status = Status.DRAW
            # Winner remains unset (as appropriate for a DRAW status)
            
            # Return here to indicate game is complete after a draw too
            return

        # Game continues normally - switch to other player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Clear the board, history, and reset the game to its initial state.
        
        This completely re-initializes the board to empty state, erases
        all recorded moves from history, and restores initial game settings.
        Status is set back to IN_PROGRESS and winner clears to None.
        Current player defaults to whatever was specified as the first_player.
        """
        # Reset board to empty state
        self._board = Board(self._board.size)
        
        # Reset game tracking state
        self._status = Status.IN_PROGRESS
        self._winner = None
        
        # Reset move history
        self._history = []

        # Reset player back to original first-player state
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a deep copy snapshot of the current board matrix for observation.

        This returns a fresh independent copy of the board grid that clients 
        may inspect without risk of mutating internal state directly through 
        mutable references returned from earlier calls.

        Returns:
            List[List[Optional[Player]]]: Deep copy of the current board grid
                                        showing which cells are empty(None) and 
                                        which contain which Players (if occupied).
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Fetch which player currently has the opportunity to make a move.
        
        This getter method provides read-only access to determine whose
        turn it currently is in an ongoing match.
        """
        return self._current_player

    def status(self) -> Status:
        """Fetch the current state of the overall game.
        
        This getter method provides read-only access to understand
        if the match is in progress or has concluded with a winner or draw.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Fetch which player (if applicable) won the current game.
        
        This getter method returns None if the current status
        indicates a game in progress or draw. Returns the winner player
        if the current status indicates a completed game with victory.

        Returns:
            Optional[Player]: Winning Player (either X or O)
                             if the current status indicates a conclusion
                             (either X_WON or O_WON). Returns None if
                             the status indicates a game in progress or draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a copy of all move history records made in this game session.
        
        This returns a fresh independent list of all move objects that were played,
        enabling inspection or replaying game sequences without risk of direct
        mutation affecting game internal state through returned object references.
        """
        return self._history.copy()
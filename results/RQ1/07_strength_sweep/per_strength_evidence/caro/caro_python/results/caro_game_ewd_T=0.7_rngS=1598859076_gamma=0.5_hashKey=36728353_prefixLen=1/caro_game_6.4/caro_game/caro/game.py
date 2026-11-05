"""Engine implementation for the Caro game logic.

This module implements the CaroGame class which orchestrates game
state transitions, validation, and win detection. The class manages
turns, validates moves in strict order, and maintains game history.
"""

from typing import List, Optional

from caro.board import Board
from caro.errors import GameOverError, InvalidMoveError
from caro.move import Move
from caro.rules import has_five_or_more
from caro.types import Player, Status


class CaroGame:
    """Core game engine for Caro game logic.

    This class manages the complete game lifecycle including:
        - Game initialization and state tracking
        - Move validation with strict precedence
        - Win/draw condition detection
        - Turn rotation logic
        - Game history management
        - Reset functionality

    Attributes:
        _board: Internal board representation for game state
        _current_player: Current active player (X or O)
        _first_player: Starting player (set at initialization)
        _status: Current game outcome (IN_PROGRESS, X_WON, O_WON, DRAW)
        _winner: Player who won (if applicable, None if in progress or draw)
        _history: List of completed moves in chronological order
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game instance.

        Args:
            size (int): Board width and height, defaults to 15
            first_player (Player): First player to make a move,
                                 defaults to Player.X

        Raises:
            ValueError: If size parameter is not positive (<=1)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player.

        Validation follows strict order:
        1. Check if game is already over (raise GameOverError)
        2. Check if coordinates are within board (raise InvalidMoveError)
        3. Check if cell is already occupied (raise InvalidMoveError)
        4. If valid, place the player's stone and update game state

        Args:
            row (int): Horizontal coordinate of the move (0-based index)
            col (int): Vertical coordinate of the move (0-based index)

        Raises:
            GameOverError: If move is attempted after game has ended
            InvalidMoveError: If move is invalid:
                             - Position is out of the board dimensions
                             - Position already occupied by another stone
        """
        if self._status != Status.IN_PROGRESS:
            # Game over; no further moves accepted
            raise GameOverError("Cannot make a move after game has ended")

        if not self._board.in_bounds(row, col):
            # Out of range coordinates
            raise InvalidMoveError("Move position is out of board bounds")

        if not self._board.is_empty(row, col):
            # Position already occupied
            raise InvalidMoveError("Cannot place stone on an occupied position")

        # All validations pass - proceed with the actual move
        self._board.set_cell(row, col, self._current_player)

        # Record this valid move to history
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Now check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner is determined - update game state
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player

            # Do NOT toggle current player because winner has already been determined

            # Game over
            return

        # Not won yet - check for a full board (DRAW condition)
        if self._board.is_full():
            # Game ends in Draw
            self._status = Status.DRAW
            # Do NOT set self._winner since draw has no specific winner
            # Do NOT toggle current player because no further moves expected
            # Game over
            return

        # Still in progress - switch to other player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset game to initial state, clearing all history.

        This clears:
        - Game board (sets all cells to empty)
        - Game history
        - Winner information
        - Status back to IN_PROGRESS
        - Current player back to initial first_player

        Post-Condition: Board is completely reset with no previous play.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy view of the current board.

        This is typically used for visualization purposes by external clients.

        Returns:
            List[List[Optional[Player]]]: Deep copy of internal game grid
                to enable read-only inspection without modifying the board instance.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is expected to make the next move.

        Returns:
            Player: Current active player (either X or O)
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current state of the overall game situation.

        This could represent:
        IN_PROGRESS if the match is ongoing,
        PLAYER_WON when the specified player wins,
        or DRAW if the board becomes full but nobody has won.

        Returns:
            Status: Current game outcome indicator
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who achieved the win, or None if none.

        This returns None if the current status indicates:
        IN_PROGRESS or DRAW. Returns the winner otherwise,
        indicating which of the players (Player.X, Player.O) won the match.

        Returns:
            Optional[Player]: Winning Player (either X or O),
                              or None if the match is ongoing or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a copy (shallow) of the complete move history.

        This enables replaying or analysis of the sequence of moves
        played during the current session. The returned list contains all Moves,
        from the very beginning to this point, preserved in temporal order.

        Returns:
            List[Move]: List of all historical Moves in this game session
                        from earliest to newest (in order of completion).
        """
        return self._history.copy()
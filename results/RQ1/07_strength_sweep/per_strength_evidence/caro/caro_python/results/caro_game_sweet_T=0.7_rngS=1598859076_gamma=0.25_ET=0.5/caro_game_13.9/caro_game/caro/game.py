"""Game engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine class managing Game state for the Caro game.
    
    Orchestrates turns, moves, state transitions, victory/draw detection, resets,
    and ensures valid move execution in accordance with game rules.
    """

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The dimension of the square board in cells. Minimum is 1.
                   Defaults to 15.
            first_player: The player who will start the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move, updating board state and game status.
        
        Executes validation sequence strictly in this order:
        1. First, if game is complete (WIN/DRAW), raise GameOverError
        2. Then ensure move position is in board bounds
        3. Then ensure move position is unoccupied

        On success, places stones at the specified coords then checks if that
        move resulted in a win or draw condition. Then toggles player for next turn
        or leaves unchanged if win.

        Args:
            row: Zero-based row index, representing a board coordinate.
            col: Zero-based column index, representing a board coordinate.

        Raises:
            GameOverError: When called on complete game (WIN/DRAW statuses).
            InvalidMoveError: When move position is out of bounds or
                              occupies an existing stone.
        """
        # Step 1: Ensure game state allows for more moves
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate move position bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate move position is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Process the successful move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check Win Condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do Not Toggle Player: game over means last action won
       
        # Check Draw Condition 
        elif self._board.is_full():
            self._status = Status.DRAW
            self._winner = None
       
        # Continue Playing: No win or draw so far, toggle player for next go
        else:
            # Next player alternates between X and O
            self._current_player =(
                Player.O if self._current_player == Player.X else Player.X
            )

    def reset(self) -> None:
        """Reset board state for a fresh Caro game.
        
        Replaces all stones except initial positions.
        Preserves configured size and first player settings.
        Removes move history and clears win status/winner information.
        Player reverts to first player configuration.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Provide the current board state for visualization/viewing.
        
        Returns:
            A new two-dimensional list of same shape as self._board.grid 
            reflecting current board configuration.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player to make the next move.
        
        Returns:
            The Player enum constant currently due to make a move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.
        
        Returns:
            The Status enum constant describing overall game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the player who originally Won the game.
        
        Can yield the player instance when Status is X_WON or O_WON. None
        when Status is DRAW or IN_PROGRESS, or after game state reset.

        Returns:
            Player enum constant of triumphant actor or None in no-win state.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve sequence of moves made in the current game.
        
        Provides a new mutable sequence object to facilitate client manipulations.
        Individual Moves contained in the history list remain immutable frozen data
        structures.

        Returns:
            A new, independently-modifiable reference to move records from the current board state.
        """
        return self._history.copy()
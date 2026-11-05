"""Orchestrator for the Caro game logic."""
from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Main game engine for the Caro game."""
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a Caro game instance."""
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the given coordinates."""
        # Validation precedence:
        # 1) If game is already over (win/draw), raise GameOverError
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) If coordinates are out-of-bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) If the cell is already occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed. Make move.
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # No toggle needed; game ends
            return 

        # Check if the game is a draw 
        if self._board.is_full():
            self._status = Status.DRAW
            self._winner = None 
            return 

        # Game continues. Toggle the player for next move.
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset game to initial state."""
        self._board = Board()
        self._current_player = self._first_player  
        self._status = Status.IN_PROGRESS
        self._winner = None 
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Return a snapshot of board matrix."""
        return self._board.to_matrix()
        
    def current_player(self) -> Player:
        """Return current active player."""
        return self._current_player 
        
    def status(self) -> Status:
        """Return current game status."""
        return self._status 
        
    def winner(self) -> Player | None:
        """Return winning player, if any."""
        return self._winner  
        
    def history(self) -> List[Move]:
        """Return a shallow copy or view of move history."""
        return self._history[:]  # Returns copy to avoid mutation
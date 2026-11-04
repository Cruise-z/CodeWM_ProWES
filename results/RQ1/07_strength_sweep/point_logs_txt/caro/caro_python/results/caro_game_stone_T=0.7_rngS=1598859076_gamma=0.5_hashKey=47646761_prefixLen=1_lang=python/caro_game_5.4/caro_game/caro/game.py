"""
Orchestration engine for the Caro (Gomoku) game.

This module implements the CaroGame class which coordinates the game state,
manages moves, enforces game rules, and handles game transitions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Orchestration engine for the Caro (Gomoku) game.
    
    This class manages the game state, including the board, player turns,
    game status, and move history. It enforces game rules and validates moves.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The dimension of the square board. Must be >= 1.
            first_player (Player): The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []
    
    def move(self, row: int, col: int) -> None:
        """
        Execute a move at the specified position.
        
        Args:
            row (int): The zero-based row index of the move.
            col (int): The zero-based column index of the move.
            
        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
            
        Note:
            After a successful move, if a player has won, their player is set as the winner
            and the status is updated to their winning status. The player does not get toggled
            in this case. Otherwise, if the board is full, it's a draw. Otherwise, it's the
            next player's turn.
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is outside the board bounds")
        
        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")
        
        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Step 5: Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle the player since the game is now over
            return
        
        # Step 6: Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # Step 7: Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method clears the board, resets the history, resets the status to IN_PROGRESS,
        and restores the current player to the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
    
    def board(self) -> List[List[Player | None]]:
        """
        Get a snapshot of the current board state.
        
        Returns:
            list[list[Player | None]]: A deep copy of the board's grid.
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.
        
        Returns:
            Player: The player whose turn it is.
        """
        return self._current_player
    
    def status(self) -> Status:
        """
        Get the current status of the game.
        
        Returns:
            Status: The current game status.
        """
        return self._status
    
    def winner(self) -> Player | None:
        """
        Get the winner of the game, if any.
        
        Returns:
            Player | None: The winning player if the game has been won, None otherwise.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.
        
        Returns:
            list[Move]: A shallow copy of the move history.
        """
        return self._history.copy()
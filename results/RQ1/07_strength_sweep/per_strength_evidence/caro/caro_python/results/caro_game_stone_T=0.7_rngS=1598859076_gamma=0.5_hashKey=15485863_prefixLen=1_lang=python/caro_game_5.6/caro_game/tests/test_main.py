"""Test cases for the main Caro game demo and core functionality."""

import pytest
from typing import Final

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the canonical demo runs correctly and results in X_WIN status."""
    game: Final[CaroGame] = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify game history has exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify first player was X
    assert game.current_player() == Player.X
    
    # Verify winner is X
    assert game.winner() == Player.X
    
    # Verify board reflects final state
    board = game.board()
    assert board[7][11] == Player.X  # The final winning move


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validations."""
    game: Final[CaroGame] = run_demo()  # Should end with X_WIN after 9 moves
    
    # Attempting a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a fresh game and trying invalid move should raise InvalidMoveError
    fresh_game: Final[CaroGame] = CaroGame()
    
    # Out of bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        fresh_game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        fresh_game.move(15, 0)
    
    # Move on occupied cell should raise InvalidMoveError
    fresh_game.move(7, 7)
    with pytest.raises(InvalidMoveError):
        fresh_game.move(7, 7)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical moves result in horizontal win only on the ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Sequence of the canonical moves that result in horizontal win on ninth
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # X
        (7, 6),  # O
        (7, 8),  # X
        (7, 5),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - wins
    ]
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # All moves except last should keep game in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # The ninth move must win
            assert game.status() == Status.X_WON


def test_reset_behavior() -> None:
    """Test that reset function properly restores the initial game state.""" 
    game: Final[CaroGame] = run_demo()  # Start with a won game
    
    # Reset the game
    game.reset()
    
    # Board must be empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None

    # History should be cleared
    assert len(game.history()) == 0

    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by X at (7, 8)
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = run_demo()  # This should end with X_WON
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a new game and making an invalid move should raise InvalidMoveError
    new_game = CaroGame()
    
    # Out of bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        new_game.move(15, 0)
    
    # Move on occupied cell should raise InvalidMoveError
    new_game.move(0, 0)  # First move is valid
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)  # Try to overwrite


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Test that no win happens before the ninth move
    game = CaroGame(first_player=Player.X)
    
    # Moves 1-8: Should not result in win
    moves = [
        (7, 3),  # X
        (7, 2),  # O  
        (7, 4),  # X
        (7, 1),  # O
        (7, 5),  # X
        (7, 0),  # O
        (7, 6),  # X
        (7, 7),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
    
    # Move 9: Should result in win for X
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial state."""
    # Run the canonical demo
    game = run_demo()
    
    # Reset the game
    game.reset()
    
    # After reset, board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be cleared
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be the first player (X)
    assert game.current_player() == Player.X
    
    # Board size should be preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X
    
    # Verify the board reflects the final state
    board_state = game.board()
    assert board_state[7][11] == Player.X  # Last move should be X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should result in a completed game
    
    # Attempting to make a move after game completion should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Creating a new game and making an invalid move should raise InvalidMoveError
    new_game = CaroGame()
    
    # Out-of-bounds move should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        new_game.move(-1, 0)
    
    # Occupied cell move should raise InvalidMoveError
    new_game.move(0, 0)
    with pytest.raises(InvalidMoveError):
        new_game.move(0, 0)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Execute the first 8 moves (no win yet)
    moves = [
        (7, 3), (7, 4), (7, 5), (7, 6),
        (7, 7), (7, 8), (7, 9), (7, 10)
    ]
    
    for row, col in moves:
        game.move(row, col)
        # After 8 moves, game should still be IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the 9th move that results in a win
    game.move(7, 11)
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores game to initial clean state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform some moves to modify the game state
    game.move(0, 0)
    game.move(1, 1)
    
    # Verify game state is modified
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # O's turn after X played
    
    # Reset the game
    game.reset()
    
    # Verify reset brings back clean state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should revert to first player
    
    # Verify board is empty
    board_state = game.board()
    assert all(cell is None for row in board_state for cell in row)
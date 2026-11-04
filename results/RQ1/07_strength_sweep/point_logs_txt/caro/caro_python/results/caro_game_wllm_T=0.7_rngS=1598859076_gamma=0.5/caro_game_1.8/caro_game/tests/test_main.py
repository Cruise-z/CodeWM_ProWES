"""Automated tests for the Caro game implementation."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence_game_over_error():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Play until game ends
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9),
        (7, 10)  # This move completes the horizontal line of 5 for X
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is over
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test occupied cell move
    game.move(7, 6)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)  # Trying to move to same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Sequence that results in a horizontal win for X on the ninth move
    moves = [
        (7, 6), (6, 6), (7, 7), (6, 7),
        (7, 8), (6, 8), (7, 9), (6, 9),
        (7, 10)  # This move completes a horizontal line of 5 for X
    ]
    
    # Play the first 8 moves, should not win yet
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        # After 8 moves, should still be in progress
        assert game.status() == Status.IN_PROGRESS
        # Check that the board is correctly updated
        board_state = game.board()
        assert board_state[row][col] == game.current_player()
        
    # Make the 9th move that wins
    game.move(7, 10)
    
    # Should now have a winner
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that the reset method properly restores the game to initial state."""
    game = CaroGame()
    
    # Play some moves
    game.move(7, 6)  # X
    game.move(6, 6)  # O
    game.move(7, 7)  # X
    
    # Verify game state before reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert len(game.history()) == 3
    assert game.winner() is None
    board_state = game.board()
    assert board_state[7][6] == Player.X
    assert board_state[6][6] == Player.O
    assert board_state[7][7] == Player.X
    
    # Reset the game
    game.reset()
    
    # Verify game state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player
    assert len(game.history()) == 0
    assert game.winner() is None
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
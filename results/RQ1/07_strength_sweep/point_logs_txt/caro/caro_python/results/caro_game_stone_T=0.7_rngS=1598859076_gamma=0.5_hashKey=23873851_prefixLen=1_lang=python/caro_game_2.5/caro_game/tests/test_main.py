"""Automated tests for the Caro game main entrypoint and core functionality.

This module verifies the runtime wiring, canonical nine-move horizontal win,
validation precedence, reset behavior, and error paths of the Caro game
implementation through protocol-level pytest tests.
"""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    # Run the demo from Main.py
    final_game = run_demo()
    
    # Verify the final game state is correct
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Check that exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (7, 7) which should cause the win
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 7
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until X wins
    moves = [
        (7, 3), (6, 3), (7, 4), (6, 4), 
        (7, 5), (6, 5), (7, 6), (6, 6), 
        (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even invalid moves after game over should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(20, 20)  # Out of bounds


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied positions."""
    game = CaroGame(first_player=Player.X)
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Beyond board size
    
    # Try to make an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Beyond board size
    
    # Make a valid move to occupy a cell
    game.move(7, 7)
    
    # Try to play on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    
    # Try to play on a different occupied cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move horizontal win sequence works correctly."""
    game = CaroGame(first_player=Player.X)
    
    # Play moves 1-8, no win expected
    moves_1_to_8 = [
        (7, 3), (6, 3), (7, 4), (6, 4), 
        (7, 5), (6, 5), (7, 6), (6, 6)
    ]
    
    for i, (row, col) in enumerate(moves_1_to_8):
        game.move(row, col)
        # After each move, game should be in progress
        assert game.status() == Status.IN_PROGRESS
        # Check that history is correct
        assert len(game.history()) == i + 1
        
    # Play 9th move that causes horizontal win for X
    game.move(7, 7)
    
    # Verify X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should have 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset() properly restores the game to its initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 3), (6, 3), (7, 4), (6, 4), 
        (7, 5)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress and has history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 5
    
    # Reset the game
    game.reset()
    
    # After reset, game should be in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (X)
    assert game.current_player() == Player.X
    
    # Board size should be preserved
    assert len(board_state) == 15
    assert len(board_state[0]) == 15
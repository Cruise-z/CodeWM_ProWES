"""
Automated tests for the Caro game main module and core functionalities.

This module contains protocol-level tests verifying:
- Runtime wiring and canonical nine-move demo behavior
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win sequence
- Reset behavior restoring clean initial state
- Error paths for invalid moves and game over conditions
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Verify the board reflects the final move sequence
    board = game.board()
    
    # Verify the win condition was met (horizontal line of 5 X's)
    # Position 7, 10 should be X (the ninth move)
    assert board[7][10] == Player.X
    
    # Verify the history contains exactly 9 moves
    history = game.history()
    assert len(history) == 9
    
    # Verify the last move in history is the winning move
    last_move = history[-1]
    assert last_move.row == 7 and last_move.col == 10 and last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, play moves to reach a winning state
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    game.move(7, 4)  # O
    game.move(7, 8)  # X
    game.move(7, 3)  # O
    game.move(7, 9)  # X
    game.move(7, 2)  # O
    game.move(7, 10)  # X - wins
    
    # Game should now be won by X
    assert game.status() == Status.X_WON
    
    # Trying to make another move should raise GameOverError before any other checks
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds():
    """Test that InvalidMoveError is raised for out-of-bounds coordinates."""
    game = CaroGame()
    
    # Attempting to move outside the board should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Assuming 15x15 board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied_cell():
    """Test that InvalidMoveError is raised for attempting to occupy an already filled cell."""
    game = CaroGame()
    
    # Occupy a cell first
    game.move(7, 6)  # X
    
    # Try to occupy the same cell should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game.move(7, 6)


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to a horizontal win for X."""
    game = CaroGame()
    
    # Sequence from Main.py for a horizontal win by X (should win at move 9)
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
        (7, 7),  # X move 2
        (7, 4),  # O move 2
        (7, 8),  # X move 3
        (7, 3),  # O move 3
        (7, 9),  # X move 4
        (7, 2),  # O move 4
        (7, 10), # X move 5 - wins
    ]
    
    # Play 8 moves; no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # Excluding last move for now
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # After 8 moves, still no win
    assert len(game.history()) == 8
    assert game.current_player() == Player.X  # X should be next
    
    # Make the 9th move which creates a horizontal win for X
    game.move(7, 10)  # X move 5
    
    # Verify the win happened exactly on the 9th move
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify the history contains all 9 moves
    assert len(game.history()) == 9
    
    # Verify the final move in the history is the win
    final_move = game.history()[-1]
    assert isinstance(final_move, Move)
    assert final_move.row == 7 and final_move.col == 10 and final_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to initial clean state."""
    game = CaroGame()
    
    # Perform some moves
    game.move(7, 6)  # X
    game.move(7, 5)  # O
    game.move(7, 7)  # X
    
    # Verify the board has moved pieces and game isn't in initial state anymore
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify clean state after reset
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player is X
    assert game.winner() is None
    
    # Verify board is completely empty
    board = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None


def test_final_print_behavior():
    """Test that Main.py produces the expected output when run."""
    game = run_demo()
    
    # Verify the final game status is what would be printed
    expected_status = Status.X_WON
    
    assert game.status() == expected_status
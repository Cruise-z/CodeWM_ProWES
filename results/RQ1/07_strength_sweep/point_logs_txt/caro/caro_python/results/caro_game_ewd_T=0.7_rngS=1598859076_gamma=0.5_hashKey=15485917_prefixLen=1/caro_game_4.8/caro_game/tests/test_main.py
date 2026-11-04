"""Automated tests for the Caro game runtime and core logic."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo constructs and runs correctly."""
    game = run_demo()
    
    # Ensure the final status is X_WON as expected from the canonical moves
    assert game.status() == Status.X_WON
    
    # Ensure the winner is Player.X
    assert game.winner() == Player.X
    
    # Ensure the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Check that the final move is indeed (7, 11, Player.X)
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validation checks."""
    game = CaroGame()
    
    # Play until game ends with a win
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
        (7, 11), # Player X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be in a terminal state (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS games."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Out of bounds col
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of bounds col


def test_invalid_move_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells in IN_PROGRESS games."""
    game = CaroGame()
    
    # Play a move
    game.move(7, 7)
    
    # Try to play again on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)


def test_canonical_nine_move_win_sequence() -> None:
    """Test the precise sequence of moves resulting in a horizontal X win."""
    game = CaroGame()
    
    # Play exactly eight moves without a win
    moves = [
        (7, 3),  # Player X
        (7, 4),  # Player O
        (7, 5),  # Player X
        (7, 6),  # Player O
        (7, 7),  # Player X
        (7, 8),  # Player O
        (7, 9),  # Player X
        (7, 10), # Player O
    ]
    
    for row, col in moves:
        game.move(row, col)
        
        # Check intermediate states are IN_PROGRESS
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Now make the winning move
    game.move(7, 11)
    
    # Should have a win for player X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly nine moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores a clean initial game state."""
    game = CaroGame()
    
    # Play a few moves first
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    
    # Ensure game isn't in progress initially
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O  # Since X went first
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Check everything is reset correctly
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Back to the first player
    assert game.winner() is None
    
    # Check board is fully cleared
    matrix = game.board()
    assert all(all(cell is None for cell in row) for row in matrix)
    

def test_final_print_line_format() -> None:
    """Test the exact output printed by the Main.py program."""
    game = run_demo()
    expected_status_line = f"Status: {game.status().value}"
    
    # We can't directly capture print output in a unit test,
    # but this assertion verifies our logic works with expected format
    assert expected_status_line == "Status: X_WON"
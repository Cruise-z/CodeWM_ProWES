"""Automated tests for the Caro game runtime and core behavior.

These tests verify the protocol compliance, core rules, and expected
behaviors of the Caro game implementation.
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and produces expected results."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final move was made by Player.X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    game = CaroGame()
    
    # First, make some moves to progress the game
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    game.move(7, 8)
    game.move(7, 9)
    game.move(7, 10)
    
    # Now make the winning move
    game.move(7, 11)  # This should win for X
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 12)


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves."""
    game = CaroGame()
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)


def test_invalid_move_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells."""
    game = CaroGame()
    
    # Make the first move
    game.move(7, 3)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win scenario."""
    game = CaroGame()
    
    # Execute the exact canonical moves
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
    
    # Play until the 8th move, check no win yet
    for i, (row, col) in enumerate(moves[:-1]):  # All but last move
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        
        # Check that history is properly recorded
        assert len(game.history()) == i + 1
        last_move = game.history()[-1]
        if (i + 1) % 2 == 1:  # Odd moves = X's turn
            assert last_move.player == Player.X
        else:  # Even moves = O's turn
            assert last_move.player == Player.O
            
    # Now make the winning move
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame()
    
    # Play a few moves
    game.move(7, 3)
    game.move(7, 4)
    game.move(7, 5)
    
    # Check we have a non-trivial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Since X moved first
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Check that reset brings back clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert len(game.history()) == 0
    assert game.winner() is None
    
    # Check board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
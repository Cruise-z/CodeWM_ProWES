"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and returns expected state."""
    game = run_demo()
    assert game.status() == Status.X_WON


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # First, make a few moves to progress the game
    game.move(7, 5)
    game.move(8, 5)
    game.move(7, 6)
    game.move(8, 6)
    game.move(7, 7)
    game.move(8, 7)
    game.move(7, 8)
    game.move(8, 8)
    
    # Now make a move that should result in a win for X
    game.move(7, 9)
    
    # Game should now be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)


def test_invalid_move_errors() -> None:
    """Test that InvalidMoveError is raised appropriately for out-of-bounds and occupied cells."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    # Test move on occupied cell
    game.move(7, 5)
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win sequence."""
    # Start with a fresh game
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 5), (8, 5),  # O moves
        (7, 6), (8, 6),  # O moves
        (7, 7), (8, 7),  # O moves
        (7, 8), (8, 8),  # O moves
        (7, 9),          # X wins here
    ]
    
    # Play the first 8 moves, checking that no one wins
    for i, (row, col) in enumerate(moves[:-1]):  # All except last move
        game.move(row, col)
        # Check that game is still in progress
        assert game.status() == Status.IN_PROGRESS
        # Check that it alternates between players X and O correctly
        if i % 2 == 0:  # X's turn
            assert game.current_player() == Player.X
        else:  # O's turn
            assert game.current_player() == Player.O
    
    # Now play the winning move for X
    game.move(7, 9)
    
    # Check that X has won
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was indeed made by X
    last_move = game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 9


def test_reset_behavior() -> None:
    """Test that reset restores the game to its initial clean state."""
    # Start with a fresh game
    original_game = CaroGame(first_player=Player.X)
    
    # Perform some moves to get a non-trivial state
    original_game.move(7, 5)
    original_game.move(8, 5)
    original_game.move(7, 6)
    original_game.move(8, 6)
    original_game.move(7, 7)
    original_game.move(8, 7)
    original_game.move(7, 8)
    original_game.move(8, 8)
    original_game.move(7, 9)
    
    # Get a reference to the original state
    original_board = original_game.board()
    original_history = original_game.history()
    original_status = original_game.status()
    original_winner = original_game.winner()
    original_player = original_game.current_player()
    
    # Reset the game
    original_game.reset()
    
    # Verify the board is now empty
    reset_board = original_game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(original_game.history()) == 0
    
    # Verify status is IN_PROGRESS
    assert original_game.status() == Status.IN_PROGRESS
    
    # Verify winner is None
    assert original_game.winner() is None
    
    # Verify current player is back to first player (X)
    assert original_game.current_player() == Player.X
    
    # Verify the board size is preserved
    assert len(reset_board) == 15
    assert len(reset_board[0]) == 15
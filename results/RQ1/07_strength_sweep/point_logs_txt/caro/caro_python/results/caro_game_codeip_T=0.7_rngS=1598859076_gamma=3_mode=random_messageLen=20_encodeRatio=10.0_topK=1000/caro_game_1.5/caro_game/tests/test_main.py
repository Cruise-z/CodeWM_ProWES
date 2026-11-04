"""Automated tests for the Caro game main module and core functionality."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected outcome."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the winner is Player.X
    assert final_game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Make moves to reach a win state for X
    moves = [(7, 7), (7, 6), (7, 8), (7, 5), (7, 9)]
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be in X_WON state
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 10)
    
    # Even if the move would be valid otherwise, GameOverError should take precedence
    # Try to move at an empty cell that is in bounds
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell
    game.move(7, 7)  # Valid first move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to move to the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # These are the exact moves from the canonical sequence
    moves = [
        (7, 7),  # X first move
        (7, 6),  # O second move
        (7, 8),  # X third move
        (7, 5),  # O fourth move
        (7, 9),  # X fifth move
        (7, 4),  # O sixth move
        (7, 10), # X seventh move
        (7, 3),  # O eighth move
        (7, 11), # X ninth move - creates horizontal win
    ]
    
    # Execute moves one by one and verify intermediate states
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Check that game is still in progress until the 9th move
        if i < 8:  # Before the 9th move
            assert game.status() == Status.IN_PROGRESS
            assert game.winner() is None
            
            # Ensure that the move was recorded in history
            assert len(game.history()) == i + 1
            last_move = game.history()[-1]
            assert last_move.row == row
            assert last_move.col == col
            assert last_move.player == (Player.X if i % 2 == 0 else Player.O)
        else:  # After the 9th move
            assert game.status() == Status.X_WON
            assert game.winner() == Player.X
            assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves to change the game state
    moves = [(7, 7), (7, 6), (7, 8)]
    for row, col in moves:
        game.move(row, col)
    
    # Verify that game is in progress and has a history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify that game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.winner() is None
    assert game.current_player() == Player.X
    
    # The board should be empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
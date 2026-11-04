"""Automated tests for the Caro game implementation, focusing on runtime wiring and core behaviors."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that Main.py's run_demo correctly constructs and executes the canonical sequence."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was at (7, 4) by X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validations when game is over."""
    game = CaroGame()
    
    # Play the canonical sequence to reach a win
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over with X_WON
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Even an out-of-bounds move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(20, 20)


def test_invalid_move_errors_during_progress():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS."""
    game = CaroGame()
    
    # Test out-of-bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Below board
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Left of board
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Above board (15x15 board)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Right of board (15x15 board)
    
    # Test occupied cell
    game.move(0, 0)  # Make a valid move first
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to move to the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the exact nine-move canonical sequence that results in a horizontal win for X."""
    game = CaroGame()
    
    # Play the precise moves that result in X winning on the ninth move
    expected_moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - wins here
    ]
    
    # Check game state before moves
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Execute each move
    for i, (row, col) in enumerate(expected_moves):
        # Check player before move
        expected_player = Player.X if i % 2 == 0 else Player.O
        assert game.current_player() == expected_player
        
        # Make move
        game.move(row, col)
        
        # Verify state after move
        if i < 8:  # Not the ninth move yet
            # Game should still be in progress
            assert game.status() == Status.IN_PROGRESS
            # Winner should still be None
            assert game.winner() is None
        else:  # Ninth move
            # Game should be won by X
            assert game.status() == Status.X_WON
            # Winner should be X
            assert game.winner() == Player.X
            # History should have 9 items
            assert len(game.history()) == 9
            # Last move in history should be (7,4) by X
            last_move = game.history()[-1]
            assert last_move.row == 7
            assert last_move.col == 4
            assert last_move.player == Player.X


def test_reset_behavior():
    """Test that the reset method properly restores the game to its initial clean state."""
    game = CaroGame()
    
    # Play some moves to change the game state
    game.move(0, 0)  # X
    game.move(1, 1)  # O
    
    # Verify that the game has changed state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Back to X because we're in the middle of the reset test
    assert game.winner() is None
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify that the game is back to initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # First player restored
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # The board should be completely empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
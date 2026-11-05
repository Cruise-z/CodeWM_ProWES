"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the demo runs correctly and ends with X_WON status."""
    game = run_demo()
    
    # Ensure the final status is X_WON as expected from the canonical sequence
    assert game.status() == Status.X_WON
    
    # Ensure the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Validate each move in the history matches expected positions and players
    expected_moves = [
        (7, 3, Player.X),
        (8, 3, Player.O),
        (7, 4, Player.X),
        (8, 4, Player.O),
        (7, 5, Player.X),
        (8, 5, Player.O),
        (7, 6, Player.X),
        (8, 6, Player.O),
        (7, 7, Player.X),
    ]
    
    for i, (row, col, player) in enumerate(expected_moves):
        move = game.history()[i]
        assert move.row == row
        assert move.col == col
        assert move.player == player


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends (should be 9 moves for a win)
    moves = [
        (7, 3), (8, 3), (7, 4), (8, 4), 
        (7, 5), (8, 5), (7, 6), (8, 6), 
        (7, 7)
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # At this point, game should be in X_WON status
    assert game.status() == Status.X_WON
    
    # Attempting to make another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Attempting to make another move outside bounds should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(-1, 0)
        
    # Attempting to make another move outside bounds should still raise GameOverError
    with pytest.raises(GameOverError):
        game.move(15, 0)


def test_invalid_move_errors() -> None:
    """Test the appropriate InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame(size=15, first_player=Player.X)
        
    # Try to make a move outside board bounds (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
        
    # Try to make a valid first move
    game.move(7, 7)
    
    # Try to make another move on the same spot (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
        
    # Try to make a valid second move
    game.move(8, 8)
        
    # Try to make another move on the same spot (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(8, 8)


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the exact canonical nine-move sequence leading to a horizontal X win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play through every step of the nine-move sequence
    assert game.status() == Status.IN_PROGRESS
    
    # First move: Player X at (7, 3)
    game.move(7, 3)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Second move: Player O at (8, 3)
    game.move(8, 3)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Third move: Player X at (7, 4)
    game.move(7, 4)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Fourth move: Player O at (8, 4)
    game.move(8, 4)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Fifth move: Player X at (7, 5)
    game.move(7, 5)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Sixth move: Player O at (8, 5)
    game.move(8, 5)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Seventh move: Player X at (7, 6)
    game.move(7, 6)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Eighth move: Player O at (8, 6)
    game.move(8, 6)
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Ninth move: Player X at (7, 7) - this wins for X
    game.move(7, 7)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test that reset restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a couple of moves
    game.move(7, 3)
    game.move(8, 3)
    game.move(7, 4)
    
    # Check we have a non-empty history and board
    assert len(game.history()) == 3
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
    
    # Now reset
    game.reset()
    
    # Check everything is reset correctly
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Check board is now all None
    matrix = game.board()
    for row in matrix:
        for cell in row:
            assert cell is None
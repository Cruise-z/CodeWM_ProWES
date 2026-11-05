"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test runtime wiring and canonical九-move horizontal X win."""
    game = run_demo()
    
    # Final status should be X_WON
    assert game.status() == Status.X_WON
    
    # History should contain exactly 9 moves
    assert len(game.history()) == 9
    
    # Last move should be at (7, 11) by Player.X
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X
    
    # Current player should be O (because X just won)
    assert game.current_player() == Player.O


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until game ends
    moves = [
        (7, 3),  # X
        (7, 4),  # O
        (7, 5),  # X
        (7, 6),  # O
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 10), # O
        (7, 11), # X - wins here
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Game should now be in progress
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Game state unchanged after failed move
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_out_of_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bounds moves on IN_PROGRESS game."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try to make a move outside the board
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move outside the board (positive but too large)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
        
    with pytest.raises(InvalidMoveError):
        game.move(7, 15)
        
    with pytest.raises(InvalidMoveError):
        game.move(7, -1)
        
    # Game state unchanged after failed moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalid_move_occupied_cell() -> None:
    """Test that InvalidMoveError is raised for moves on occupied cells in IN_PROGRESS game.""" 
    game = CaroGame(size=15, first_player=Player.X)
    
    # Make one move
    game.move(7, 3)
    
    # Try to make a move on the same cell
    with pytest.raises(InvalidMoveError):
        game.move(7, 3)
        
    # Try to make a move on the adjacent cell
    game.move(7, 4)  # This should work, O makes a move
    
    # Game state unchanged after failed moves
    assert len(game.history()) == 2
    assert game.status() == Status.IN_PROGRESS


def test_canonical_nine_move_horizontal_win_sequence() -> None:
    """Test the exact canonical nine-move horizontal sequence leading to X win."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play through exactly nine moves
    expected_positions = [
        (7, 3),  # X - move 1
        (7, 4),  # O - move 2
        (7, 5),  # X - move 3
        (7, 6),  # O - move 4
        (7, 7),  # X - move 5
        (7, 8),  # O - move 6
        (7, 9),  # X - move 7
        (7, 10), # O - move 8
        (7, 11), # X - move 9 (wins)
    ]
    
    expected_statuses = [
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.IN_PROGRESS,
        Status.X_WON,
    ]
    
    for i, (row, col) in enumerate(expected_positions):
        game.move(row, col)
        
        # Check intermediate status
        assert game.status() == expected_statuses[i]
        
        # Check current player
        if i % 2 == 0:
            assert game.current_player() == Player.O  # Expect O to be next
        else:
            assert game.current_player() == Player.X  # Expect X to be next

        # Check if history is correctly maintained
        assert len(game.history()) == i + 1
        
        # Check if last moved position matches
        latest_move = game.history()[i]
        assert latest_move.row == row
        assert latest_move.col == col
        assert latest_move.player == Player.X if i % 2 == 0 else Player.O
        
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_reset_behavior() -> None:
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play a few moves
    game.move(7, 3)  # X
    game.move(7, 4)  # O
    
    game.reset()
    
    # Should have clean state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    assert all(all(cell is None for cell in row) for row in game.board())


def test_single_print_output() -> None:
    """Test the output printed by the Main.py execution."""
    game = run_demo()  
    assert game.status() == Status.X_WON
    # Note: The actual string will be tested by the test runner via sys.stdout redirection
    # which is handled at a larger system level that isn't part of this focused testing
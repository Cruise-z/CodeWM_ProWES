"""Automated tests for the Caro game main module and core functionality."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected game state."""
    game = run_demo()
    
    # Verify the final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the final player is X (since X wins)
    assert game.current_player() == Player.X
    
    # Verify the winner is X
    assert game.winner() == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until win
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 4),  # X move 2
        (7, 7),  # O move 2
        (7, 3),  # X move 3
        (7, 8),  # O move 3
        (7, 2),  # X move 4
        (7, 9),  # O move 4
        (7, 1),  # X move 5 (winning move)
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Game should now be over, so attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Verify game state remains unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    
    # Test invalid move when game is over
    with pytest.raises(GameOverError):
        game.move(0, 1)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Test out-of-bounds move (positive but too large)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Test move on occupied cell
    game.move(7, 5)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)  # Try to play on the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame(first_player=Player.X)
    
    # Pre-win moves (first 8)
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 4),  # X move 2
        (7, 7),  # O move 2
        (7, 3),  # X move 3
        (7, 8),  # O move 3
        (7, 2),  # X move 4
        (7, 9),  # O move 4
    ]
    
    # Verify game is in progress before any moves
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    
    # Execute first eight moves
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        # Verify game is still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert len(game.history()) == i + 1
        # Verify current player alternates correctly
        if (i + 1) % 2 == 1:  # Odd moves (1st, 3rd, 5th, 7th) should be X
            assert game.current_player() == Player.O
        else:  # Even moves (2nd, 4th, 6th, 8th) should be O
            assert game.current_player() == Player.X
    
    # Final move that should result in a win for X
    game.move(7, 1)
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    assert game.winner() == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.X)
    
    # Make some moves
    moves = [
        (7, 5),  # X move 1
        (7, 6),  # O move 1
        (7, 4),  # X move 2
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    assert game.current_player() == Player.O
    assert game.winner() is None
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    assert game.winner() is None
    
    # Verify board is empty
    board_snapshot = game.board()
    for row in board_snapshot:
        for cell in row:
            assert cell is None
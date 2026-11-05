"""Automated tests for the Caro game runtime and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected result."""
    # Run the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 2


def test_validation_precedence():
    """Test that validation errors follow the correct precedence."""
    game = CaroGame()
    
    # First, make a valid move
    game.move(7, 7)
    
    # Try to make another move - should work
    game.move(7, 6)
    
    # Game is now in progress, try an out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(15, 7)  # Out of bounds
    
    # Try move on occupied cell (still in progress)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move horizontal win sequence."""
    game = CaroGame()
    
    # Move positions: (row, col)
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins here
    ]
    
    # Make first 8 moves, expecting IN_PROGRESS
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Make the 9th move to trigger win
    game.move(*moves[-1])
    
    # Verify final state
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify final history has 9 moves
    assert len(game.history()) == 9

    
def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame(first_player=Player.O)
    
    # Make some moves
    game.move(7, 7)
    game.move(7, 6)
    
    # Reset the game
    game.reset()
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
    
    # Verify history is cleared
    assert len(game.history()) == 0
    
    # Verify game state is reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.O  # Should restart with first player

    
def test_game_over_error_handling():
    """Test that GameOverError is raised appropriately."""
    game = CaroGame()
    
    # Complete sequence that leads to win
    moves = [
        (7, 6),  # X
        (7, 7),  # O
        (7, 5),  # X
        (7, 8),  # O
        (7, 4),  # X
        (7, 9),  # O
        (7, 3),  # X
        (7, 10), # O
        (7, 2),  # X - wins here
    ]
    
    # Make all moves including the winning one
    for row, col in moves:
        game.move(row, col)
    
    # At this point, game should be over and unable to accept new moves
    assert game.status() != Status.IN_PROGRESS
    
    # Any further move should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Reset the game first, then attempt move to ensure success
    game.reset()
    game.move(0, 0)  # Should work successfully
    assert game.status() == Status.IN_PROGRESS
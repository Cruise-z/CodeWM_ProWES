"""Automated tests for the Caro game runtime and core rules."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring():
    """Test that the runtime demo executes correctly and produces expected results."""
    # Run the canonical demo
    final_game = run_demo()
    
    # Verify the final state is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify the history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by Player X
    assert final_game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame()
    
    # Make a few moves to put us in progress
    game.move(7, 5)
    game.move(7, 6)
    
    # Win the game
    game.move(7, 7)  # O plays
    game.move(7, 8)  # X plays
    game.move(7, 9)  # O plays
    game.move(7, 4)  # X plays
    game.move(7, 10)  # O plays
    game.move(7, 3)  # X plays
    game.move(7, 11)  # O plays
    game.move(7, 2)  # X plays
    game.move(7, 12)  # O plays - X wins
    
    # Verify game is now won
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 13)


def test_invalid_move_errors():
    """Test that invalid moves raise appropriate errors."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 5)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 5)
    
    with pytest.raises(InvalidMoveError):
        game.move(5, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(5, 15)
    
    # Test occupied cell move
    game.move(7, 5)
    with pytest.raises(InvalidMoveError):
        game.move(7, 5)


def test_canonical_nine_move_horizontal_win():
    """Test the exact canonical nine-move sequence produces a horizontal win on the ninth move."""
    game = CaroGame()
    
    # Sequence: (row, col) for each move
    moves = [
        (7, 5),  # X
        (7, 6),  # O  
        (7, 7),  # X
        (7, 8),  # O
        (7, 9),  # X
        (7, 4),  # O
        (7, 10), # X
        (7, 3),  # O
        (7, 11), # X - wins here
    ]
    
    # Execute first eight moves
    for i in range(8):
        row, col = moves[i]
        game.move(row, col)
        # Verify we're still in progress after each move
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Execute the ninth move that should result in a win
    row, col = moves[8]
    game.move(row, col)
    
    # Verify win
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history length
    assert len(game.history()) == 9
    
    # Verify last move in history is the winning move
    last_move = game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 11
    assert last_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame()
    
    # Make some moves
    game.move(7, 5)
    game.move(7, 6)
    game.move(7, 7)
    
    # Verify game has moved
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset the game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
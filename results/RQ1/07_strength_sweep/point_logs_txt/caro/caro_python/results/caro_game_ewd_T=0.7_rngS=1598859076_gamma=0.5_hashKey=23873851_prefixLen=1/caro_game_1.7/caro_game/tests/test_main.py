"""Automated tests verifying the Caro game runtime wiring and core behaviors."""

import pytest
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected state."""
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was at (7, 4) by Player.X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 4
    assert last_move.player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = CaroGame(first_player=Player.X)
    
    # Play until game ends in X win
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X  
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
        (7, 4),  # X - completes five in a row horizontally
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(7, 5)
    
    # Verify game state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_move_errors():
    """Test InvalidMoveError is raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game = CaroGame(first_player=Player.X)
    
    # Try to move out-of-bounds (negative coordinates)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    # Try to move out-of-bounds (too large coordinates)
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    # Try to move to already occupied cell
    game.move(7, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Try to occupy same cell
    
    # Verify game state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_horizontal_win():
    """Test that the canonical nine-move horizontal win pattern works correctly."""
    game = CaroGame(first_player=Player.X)
    
    # Play first 8 moves - no win should occur
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X  
        (6, 1),  # O
        (7, 2),  # X
        (6, 2),  # O
        (7, 3),  # X
        (6, 3),  # O
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify no win yet (still IN_PROGRESS)
    assert game.status() == Status.IN_PROGRESS
    
    # Play 9th move - should result in X win
    game.move(7, 4)  # X - completes five in a row horizontally
    
    # Verify X wins
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Verify history contains all 9 moves
    assert len(game.history()) == 9


def test_reset_behavior():
    """Test that reset restores the game to its initial clean state."""
    game = CaroGame(first_player=Player.X)
    
    # Play some moves
    moves = [
        (7, 0),  # X
        (6, 0),  # O
        (7, 1),  # X  
    ]
    
    for row, col in moves:
        game.move(row, col)
    
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 3
    
    # Reset game
    game.reset()
    
    # Verify reset state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
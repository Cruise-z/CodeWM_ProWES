"""Automated tests for the Caro game main module and core functionality."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring():
    """Test that Main.run_demo() executes correctly and returns expected final state."""
    game = run_demo()
    
    # Verify final status is X_WON
    assert game.status() == Status.X_WON
    
    # Verify the game has a winner
    assert game.winner() == Player.X
    
    # Verify the history contains exactly 9 moves
    assert len(game.history()) == 9
    
    # Verify the last move was made by Player.X
    assert game.history()[-1].player == Player.X


def test_validation_precedence():
    """Test that GameOverError is raised before any other validation checks."""
    game = run_demo()  # This should result in X_WON
    
    # Attempting to make a move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_invalid_move_errors():
    """Test that InvalidMoveError is raised for out-of-bounds and occupied moves."""
    game = CaroGame()
    
    # Test out-of-bounds move
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test occupied cell move
    game.move(7, 7)  # First move is valid
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Trying to occupy the same cell


def test_canonical_nine_move_horizontal_win():
    """Test the canonical nine-move sequence leads to X win on the ninth move."""
    game = CaroGame()
    
    # Execute the canonical sequence step-by-step
    moves = [
        (7, 6),  # X move 1
        (7, 5),  # O move 1
        (7, 7),  # X move 2
        (7, 4),  # O move 2
        (7, 8),  # X move 3
        (7, 3),  # O move 3
        (7, 9),  # X move 4
        (7, 2),  # O move 4
        (7, 10), # X move 5 (creates 5-in-a-row horizontally)
    ]
    
    # Verify game is in progress before starting
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Execute each move in sequence
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # Verify game state after each move except the last
        if i < len(moves) - 1:
            # Game should still be in progress before final win
            assert game.status() == Status.IN_PROGRESS
            # Next player should be O since X just moved
            assert game.current_player() == Player.O
        else:
            # Final move should result in X win
            assert game.status() == Status.X_WON
            # Winner should be X
            assert game.winner() == Player.X
            # Current player should still be X (since game ended)
            # (In practice, this might depend on how final player is handled)
    
    # Verify the history contains all 9 moves
    assert len(game.history()) == 9
    
    # Verify the final move in history is the win
    final_move = game.history()[-1]
    assert final_move.row == 7 and final_move.col == 10 and final_move.player == Player.X


def test_reset_behavior():
    """Test that reset restores clean initial state."""
    game = CaroGame()
    
    # Perform some moves to get a non-initial state
    game.move(7, 6)
    game.move(7, 5)
    
    # Verify game has advanced
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 2
    
    # Reset the game
    game.reset()
    
    # Verify reset cleans everything
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X  # Default first player
    assert game.winner() is None
    assert len(game.history()) == 0
    
    # Verify board is empty
    board_state = game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
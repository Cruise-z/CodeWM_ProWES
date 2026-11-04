"""Protocol-level pytest verifying runtime wiring and core rules."""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test basic runtime wiring: import and demo execution."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    assert len(final_game.history()) == 9
    assert final_game.current_player() == Player.O  # Player O's turn was intended to follow


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before other checks."""
    game = CaroGame()
    
    # Play until win
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Game should be over
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    
    # Attempting move on occupied cell should raise InvalidMoveError if game not over
    # But we've already validated GameOverError comes first, so this is just a sanity check
    game2 = CaroGame()
    game2.move(7, 0)  # First move
    with pytest.raises(InvalidMoveError):
        game2.move(7, 0)  # Try to place on same spot
    
    # Attempting move out of bounds should raise InvalidMoveError
    with pytest.raises(InvalidMoveError):
        game2.move(-1, 0)  # Out of bounds row
        
    with pytest.raises(InvalidMoveError):
        game2.move(7, 16)  # Out of bounds col


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move horizontal win on ninth move."""
    game = CaroGame()
    
    # Play the sequence step by step
    moves = [
        (7, 0),  # X
        (7, 1),  # O
        (7, 2),  # X
        (7, 3),  # O
        (7, 4),  # X
        (7, 5),  # O
        (7, 6),  # X
        (7, 7),  # O
        (7, 8),  # X - should win
    ]
    
    # Verify no win before ninth move
    for i, (row, col) in enumerate(moves[:-1]):
        game.move(row, col)
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
    
    # Ninth move triggers win
    game.move(7, 8)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    

def test_reset_behavior() -> None:
    """Test reset restores clean initial state."""
    # Run a game to completion
    original_game = CaroGame()
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    for row, col in moves:
        original_game.move(row, col)
    
    # Reset it
    original_game.reset()

    # Verify it's clean
    assert original_game.status() == Status.IN_PROGRESS
    assert original_game.winner() is None
    assert len(original_game.history()) == 0
    assert original_game.current_player() == Player.X  # First player
    
    # Verify the board is cleared
    board_state = original_game.board()
    for row in board_state:
        for cell in row:
            assert cell is None
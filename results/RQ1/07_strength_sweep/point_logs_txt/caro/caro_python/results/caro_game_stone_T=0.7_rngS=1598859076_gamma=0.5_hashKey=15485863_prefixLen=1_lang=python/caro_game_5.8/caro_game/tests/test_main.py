"""Automated tests for the Caro game main functionality and core rules."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works and produces expected canonical win."""
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify history length is exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify final player is O (since last move was by X)
    assert final_game.current_player() == Player.O
    
    # Verify winner is Player.X
    assert final_game.winner() == Player.X


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Play until win
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X plays in center
        (7, 6),  # Move 2: O plays left of X
        (7, 8),  # Move 3: X plays right of center
        (7, 5),  # Move 4: O plays further left
        (7, 9),  # Move 5: X plays further right
        (7, 4),  # Move 6: O plays further left
        (7, 10), # Move 7: X plays further right
        (7, 3),  # Move 8: O plays further left
        (7, 11)  # Move 9: X plays further right to win
    ]
    for row, col in moves:
        game.move(row, col)
    
    # Now game should be over, so any additional moves should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
    

def test_invalid_move_errors_during_in_progress() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound column
    
    # Test move on already occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail as it's already occupied
        

def test_canonical_nine_move_horizontal_win() -> None:
    """Ensure no win occurs before the ninth move, and win occurs precisely on ninth."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define canonical moves
    moves: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X plays in center
        (7, 6),  # Move 2: O plays left of X
        (7, 8),  # Move 3: X plays right of center
        (7, 5),  # Move 4: O plays further left
        (7, 9),  # Move 5: X plays further right
        (7, 4),  # Move 6: O plays further left
        (7, 10), # Move 7: X plays further right
        (7, 3),  # Move 8: O plays further left
        (7, 11)  # Move 9: X plays further right to win
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(moves[:8]):
        game.move(row, col)
        
        # Should not have a winner or end yet
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert game.current_player() == (Player.O if i % 2 == 0 else Player.X)
            
    
    # Play final ninth move
    game.move(7, 11)
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X


def test_reset_behavior_restores_clean_state() -> None:
    """Ensure calling reset brings the game back to an initial clean state."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Play a few moves
    game.move(7, 7)
    game.move(7, 6)
    game.move(7, 8)
    
    # Save some state
    initial_history_len: Final[int] = len(game.history())
    initial_status: Final[Status] = game.status()
    initial_winner: Final[Player | None] = game.winner()
    initial_current_player: Final[Player] = game.current_player()
    
    # Reset the game
    game.reset()
    
    # Assert all aspects are reset to initial state
    assert game.board() == [[None]*15 for _ in range(15)]
    assert game.history() == []
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert game.current_player() == Player.X  # Should reset to first player
    assert game._first_player == Player.X  # Should remain unchanged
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
        game.move(7, 12)
    
    # Also validate out of bound move after game over should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(20, 20)
    

def test_invalid_move_errors_during_in_progress() -> None:
    """Test that InvalidMoveError is raised for out of bound and occupied moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Test out of bound move raises error
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)
    
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)
    
    # Test move on already occupied cell
    game.move(7, 7)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Should fail as it's already occupied
 

def test_canonical_nine_move_horizontal_win() -> None:
    """Test the canonical nine-move sequence results in X win only on the ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Positions for canonical moves leading to horizontal win on 9th move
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
    
    for i, (row, col) in enumerate(moves):
        game.move(row, col)
        
        # All moves except the last should be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        else:
            # The last move (9th) should result in X win
            assert game.status() == Status.X_WON
            

def test_reset_behavior() -> None:
    """Test that reset behavior correctly restores clean initial state.""" 
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Play a few moves
    game.move(7, 7)
    game.move(7, 6)
    game.move(7, 8)
    
    # Save initial state
    initial_history_len: Final[int] = len(game.history())
    initial_status: Final[Status] = game.status() 
    initial_current_player: Final[Player] = game.current_player()
    initial_winner: Final[Player | None] = game.winner()
    
    # Reset the game
    game.reset()
    
    # After resetting:
    # History should be cleared
    assert game.history() == []
    assert len(game.history()) == 0
    
    # Board should be empty
    board_snapshot: Final[list[list[Player | None]]] = game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[0])):
            assert board_snapshot[row][col] is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert game.winner() is None
    
    # Current player should be first player (Player.X)
    assert game.current_player() == Player.X
    
    # The game should be playable again
    game.move(7, 7)  # Should work fine
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O
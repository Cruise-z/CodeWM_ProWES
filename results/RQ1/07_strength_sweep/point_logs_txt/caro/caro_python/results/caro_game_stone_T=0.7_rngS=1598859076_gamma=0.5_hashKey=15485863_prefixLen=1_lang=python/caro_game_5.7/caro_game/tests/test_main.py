"""Automated tests for the Caro game main functionality and core logic."""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test that the runtime wiring works correctly and produces a canonical X win after nine moves."""
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Assert that the final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Assert that exactly nine moves were made
    assert len(final_game.history()) == 9
    
    # Assert that the last move was indeed made by Player X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 11


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before any other validation checks when game is over."""
    game: Final[CaroGame] = run_demo()  # Creates a game ending in X win after 9 moves
    
    # At this point, the game should be over (X_WON)
    assert game.status() == Status.X_WON
    
    # Attempting another move should raise GameOverError, not InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_errors() -> None:
    """Test that InvalidMoveError is properly raised for out-of-bounds and occupied cells during IN_PROGRESS games."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Test out of bounds moves (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative column
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound column
    
    # Make one valid move so game is IN_PROGRESS
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS
    
    # Test move on already occupied cell (should raise InvalidMoveError)
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Already occupied cell
        

def test_canonical_nine_move_horizontal_win() -> None:
    """Test that canonical nine-move sequence results in X win exactly on the ninth move."""
    game: Final[CaroGame] = CaroGame(first_player=Player.X)
    
    # Define canonical sequence
    sequence: Final[list[tuple[int, int]]] = [
        (7, 7),  # Move 1: X
        (7, 6),  # Move 2: O
        (7, 8),  # Move 3: X
        (7, 5),  # Move 4: O
        (7, 9),  # Move 5: X
        (7, 4),  # Move 6: O
        (7, 10), # Move 7: X
        (7, 3),  # Move 8: O
        (7, 11)  # Move 9: X - wins horizontally
    ]
    
    # Play first 8 moves
    for i, (row, col) in enumerate(sequence[:-1]):  # All but the last
        game.move(row, col)
        # Should remain in progress after first 8 moves
        assert game.status() == Status.IN_PROGRESS
    
    # Make 9th move which should result in X win
    game.move(7, 11)  # Final X win move
    assert game.status() == Status.X_WON


def test_reset_behavior_restores_initial_state() -> None:
    """Test that reset behavior clears board, history, and restores game to initial state.""" 
    initial_game: Final[CaroGame] = run_demo()  # Get a game with 9 moves made
    
    # Reset the game
    initial_game.reset()
    
    # Board should be completely empty
    board_snapshot = initial_game.board()
    for row in range(len(board_snapshot)):
        for col in range(len(board_snapshot[row])):
            assert board_snapshot[row][col] is None
       
    # History should be cleared
    assert initial_game.history() == []
     
    # Current player should be first player (Player.X)
    assert initial_game.current_player() == Player.X
    
    # Status should be IN_PROGRESS
    assert initial_game.status() == Status.IN_PROGRESS
    
    # Winner should be None
    assert initial_game.winner() is None
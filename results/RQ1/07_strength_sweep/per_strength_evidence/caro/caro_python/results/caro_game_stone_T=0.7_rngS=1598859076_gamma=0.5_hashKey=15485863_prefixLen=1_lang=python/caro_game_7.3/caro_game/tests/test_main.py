"""Test cases for the canonical Caro game demo and core game logic.

This file contains protocol-compliant tests verifying:
- Runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win scenario
- Reset behavior restoration of initial state
- Error handling for out-of-bounds and occupied cell moves
"""

import pytest
from typing import Final
from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring_and_demo() -> None:
    """Test that the canonical demo runs correctly and produces expected outcome."""
    # Run the canonical demo
    final_game: Final[CaroGame] = run_demo()
    
    # Assert that final status is X_WON as expected
    assert final_game.status() == Status.X_WON
    
    # Assert that history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Assert that the final player is O (they were the last to play)
    assert final_game.current_player() == Player.O
    
    # Assert that there is a winner
    assert final_game.winner() == Player.X


def test_validation_precedenceGameOverBeforeOtherChecks() -> None:
    """Test that GameOverError is raised before other validation checks when game is ended.""" 
    game: Final[CaroGame] = run_demo()  # Creates game in X_WIN state
    
    # Verify game is over
    assert game.status() != Status.IN_PROGRESS
    
    # Attempting a move after game over should raise GameOverError
    # regardless of whether coordinates are valid or cell is free
    with pytest.raises(GameOverError):
        game.move(0, 0)


def test_validation_precedence_invalid_move_bounds() -> None:
    """Test that InvalidMoveError is raised for out-of-bound moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame()  # Start fresh game
    
    # Assert that we are in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Test out of bound coordinates
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Negative row
        
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper bound row
        
    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Negative col 
        
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Out of upper bound column 


def test_validation_precedence_invalid_move_occupied() -> None:
    """Test that InvalidMoveError is raised for occupied cell moves during IN_PROGRESS."""
    game: Final[CaroGame] = CaroGame()  # Start fresh game

    # Assert that we are in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Make first move successfully
    game.move(7, 7)
    assert game.status() == Status.IN_PROGRESS  # Should remain in progress
    
    # Now try to play at same spot - this should fail
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)
    

def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence results in X win only on the ninth move."""
    game: Final[CaroGame] = CaroGame()  # Start fresh
    
    # Define canonical moves for a horizontal win scenario
    moves: Final[list[tuple[int, int]]] = [
        (7, 0), (8, 0), (7, 1), (8, 1), (7, 2),
        (8, 2), (7, 3), (8, 3), (7, 4)
    ]
    
    for i, (row, col) in enumerate(moves):
        # Play move
        game.move(row, col)
        
        # On first 8 moves, game should be in progress
        if i < 8:
            assert game.status() == Status.IN_PROGRESS
        # On 9th move, game should be in X win
        else:
            assert game.status() == Status.X_WON
            
    
def test_reset_behavior_restores_initial_state() -> None:
    """Test that reset brings the game back to pristine start state.""" 
    game: Final[CaroGame] = run_demo()  # Get a game that ended in X win 
    
    # Sanity check: game is not in progress
    assert game.status() != Status.IN_PROGRESS
    
    # Get initial state details before reset
    initial_history_len: Final[int] = len(game.history())
    initial_status: Final[Status] = game.status() 
    initial_winner: Final[Player | None] = game.winner()
    
    # Perform reset
    game.reset()
    
    # Assert that history is now cleared
    assert len(game.history()) == 0
    
    # Assert that status is now in progress
    assert game.status() == Status.IN_PROGRESS
    
    # Assert that no winner remains
    assert game.winner() is None 
    
    # Assert that starting player is still X (as set in demo)
    assert game.current_player() == Player.X
    
    # Assert that we have a clean empty board
    board: Final[list[list[Player | None]]] = game.board()
    for row in range(len(board)):
        for col in range(len(board[row])):
            assert board[row][col] is None
            

def test_game_object_persistence() -> None:
    """Ensure multiple independent Game instances don't interfere.""" 
    game1: Final[CaroGame] = CaroGame()
    game2: Final[CaroGame] = CaroGame()
    
    assert game1.current_player() == Player.X
    assert game2.current_player() == Player.X
    
    game1.move(7, 7)
    assert game1.current_player() == Player.O
    assert game2.current_player() == Player.X  # Should remain unchanged
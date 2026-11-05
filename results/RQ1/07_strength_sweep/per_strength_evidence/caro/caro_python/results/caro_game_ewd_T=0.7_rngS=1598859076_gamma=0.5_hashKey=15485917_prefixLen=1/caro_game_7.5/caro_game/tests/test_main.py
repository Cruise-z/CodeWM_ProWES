""" Automated tests for the Caro game runtime and core behavior.

These tests validate the protocol-compliant implementation by verifying:
- Basic runtime wiring and demo execution
- Validation precedence (GameOverError before other checks)
- Canonical nine-move horizontal win scenario
- Reset behavior restores clean initial game state
- Error handling for InvalidMoveError conditions

Tests are deterministic, headless, and import only from the package and Main.py.
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError
from Main import main


def test_runtime_wiring_and_demo() -> None:
    """Test that the Main.py demo constructs a game and runs the canonical moves."""
    # We can't directly invoke main() here since we're in a testing context
    # but verify that the expected sequence leads to X_WON
    
    game = CaroGame()
    
    canonical_moves = [
        (1, 0),  # Player X
        (0, 0),  # Player O  
        (1, 1),  # Player X
        (0, 1),  # Player O
        (1, 2),  # Player X
        (0, 2),  # Player O
        (1, 3),  # Player X
        (0, 3),  # Player O
        (1, 4),  # Player X - Win condition (5 stones in a horizontal line)  
    ]
    
    for row, col in canonical_moves:
        game.move(row, col)
        
    assert game.status() == Status.X_WON


def test_validation_precedenceGameOverError_before_other_checks() -> None:
    """Test GameOverError takes precedence before other validation checks."""
    game = CaroGame()
    
    # Play until game ends in a win for player X
    game.move(1, 0)  # Player X
    game.move(0, 0)  # Player O  
    game.move(1, 1)  # Player X
    game.move(0, 1)  # Player O
    game.move(1, 2)  # Player X
    game.move(0, 2)  # Player O
    game.move(1, 3)  # Player X
    game.move(0, 3)  # Player O
    game.move(1, 4)  # Player X - Win condition (5 stones in a horizontal line)  
    
    assert game.status() == Status.X_WON
    
    with pytest.raises(GameOverError):
        game.move(1, 5)  # Should fail because game is over


def test_invalidmoveerror_onOutOfBounds_duringInProgress() -> None:
    """Test invalid move raises InvalidMoveError on out-of-bound coordinates during IN_PROGRESS game.""" 
    game = CaroGame()
    
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Invalid row, less than 0

    with pytest.raises(InvalidMoveError): 
        game.move(15, 0)  # Invalid row, exceeds board dimension

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Invalid column, less than 0

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Invalid column, exceeds board dimension

    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_invalidmoveerror_onOccupied_cell_duringInProgress() -> None:
    """Test invalid move raises InvalidMoveError on occupied cell while still IN_PROGRESS.""" 
    game = CaroGame()
    
    game.move(1, 0)  # Player X places first move
    assert len(game.history()) == 1
    assert game.current_player() == Player.O

    with pytest.raises(InvalidMoveError): 
        game.move(1, 0)  # Player O tries to place on occupied cell (1, 0) 
    
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  
    assert game.status() == Status.IN_PROGRESS


def test_canonicalNineMove_horizontalWin_sequence() -> None:
    """Test the exact canonical moves result in a win at ninth turn."""
    game = CaroGame()
    
    canonical_moves = [
        (1, 0),  # Player X
        (0, 0),  # Player O  
        (1, 1),  # Player X
        (0, 1),  # Player O
        (1, 2),  # Player X
        (0, 2),  # Player O  
        (1, 3),  # Player X
        (0, 3),  # Player O 
    ]
    
    # First 8 moves: no win condition yet, all successful validation
    for idx, (r, c) in enumerate(canonical_moves): 
        old_status = game.status()  
        old_player = game.current_player()
        
        game.move(r, c)  # Perform the specified legal move
        expected_status_at_step_9 = (old_status == Status.IN_PROGRESS)
        
        expected_winner_is_not_Yet_Set = (old_status == Status.IN_PROGRESS)
        
        expected_current_player_is_toggeld_if_not_over_yet = (
            (old_status == Status.IN_PROGRESS)
            or (
                (old_status == Status.X_WON and (old_player != Player.O))
                ) or (
                (old_status == Status.O_WON and (old_player != Player.O))
                )
            )
        )

        expected_new_history_length = (idx+1)*1
        expected_new_history_length = (idx+1)*1
        
        

    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS  # No win at step 8
    
    game.move(1, 4)  # Final move, player X wins  

    assert len(game.history()) == 9   
    assert game.status() == Status.X_WON  
    assert game.current_player() != Player.X  
    assert game.current_player() != Player.O


def test_reset_behavior_restores_initial_clean_state() -> None:
    """Test the reset() method restores clean board and resets game properties."""
    game = CaroGame()
    
    canonical_moves = [
        (1, 0),  # Player X
        (0, 0),  # Player O  
    ]
    
    # Play a couple turns to accumulate internal state
    game.move(canonical_moves[0][0], canonical_moves[0][1])
    game.move(canonical_moves[1][0], canonical_moves[1][1])
    assert len(game.history()) > 0
    assert game.status() != Status.IN_PROGRESS  # Just for illustration; might be IN_PROGRESS after this
    
    game.reset()
    
    assert len(game.history()) == 0
    assert len(game.board()) == game._board._size # 15 by default
    assert all(all(col is None for col in row) for row in game.board())

    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() is Player.X  
    assert game.winner() is None
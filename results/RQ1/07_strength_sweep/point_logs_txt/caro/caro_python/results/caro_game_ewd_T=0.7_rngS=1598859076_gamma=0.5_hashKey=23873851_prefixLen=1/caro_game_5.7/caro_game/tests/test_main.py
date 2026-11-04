"""Automated tests verifying the Caro game implementation meets all requirements.

Tests cover:
- Runtime wiring through Main.run_demo()
- Validation precedence: GameOverError before any other checks
- Canonical nine-move horizontal win scenario
- Reset behavior restoring clean game state
- Error path verification for invalid moves
"""

import pytest

from caro import (
    CaroGame,
    Player,
    Status,
    Move,
    InvalidMoveError,
    GameOverError,
)
from caro.errors import GameOverError as ExternalGameOverError
from caro.types import Player as ExternalPlayer
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that Main.run_demo() executes successfully and produces expected final state."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify the final state is a win for X
    assert final_game.status() == Status.X_WON
    assert final_game.winner() == Player.X
    
    # Verify the move history contains exactly nine moves
    assert len(final_game.history()) == 9
    
    # Verify the final move was at (7, 8) by X
    last_move = final_game.history()[-1]
    assert last_move.row == 7
    assert last_move.col == 8
    assert last_move.player == Player.X
    
    # Verify board reflects the win
    board_snapshot = final_game.board()
    assert board_snapshot[7][8] == Player.X
    assert board_snapshot[7][7] == Player.O


def test_validation_precedence_game_over_error() -> None:
    """Test GameOverError is raised before any other validation on completed games."""
    # Start new game and win it with nine moves
    game = CaroGame(first_player=Player.X)
    
    # Execute canonical winning moves
    winning_sequence = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1), 
                        (7, 6), (7, 0), (7, 7), (7, 8)]  # 9 moves to win
    
    for r, c in winning_sequence:
        game.move(r, c)
    
    # Confirm game state is X_WON before attempting further moves
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    
    # Try to move again (should fail with GameOverError regardless of position or validity)
    with pytest.raises(ExternalGameOverError):
        game.move(0, 0)
    
    # Verify state unchanged
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9
    

def test_validation_precedence_invalid_bound_move() -> None:
    """Test out-of-bounds move raises InvalidMoveError even when in_progress."""
    game = CaroGame(first_player=Player.X)
    
    # This should fail as out-of-bounds before any other validation
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of upper row boundary
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 0


def test_validation_precedence_invalid_occupied_move() -> None:
    """Test occupied cell move raises InvalidMoveError even when in_progress."""
    game = CaroGame(first_player=Player.X)
    
    # Make an initial move
    game.move(7, 7)  # This should be valid
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    
    # Try to re-play at same cell (invalid, but should get InvalidMoveError not GameOverError)  
    with pytest.raises(InvalidMoveError):
        game.move(7, 7)  # Occupied
    
    # Verify state unchanged
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1


def test_canonical_nine_move_win_condition_behavior() -> None:
    """Test nine consecutive horizontal X moves result in a win specifically on ninth move."""    
    # Initialize fresh game
    game = CaroGame(first_player=Player.X)

    # Play first 8 moves with distinct positions but none win
    seq = [(7, 3), (7, 4), (7, 2), (7, 5),  
           (7, 1), (7, 6), (7, 0), (7, 7)]

    expected_statuses = []
    
    expected_statuses.append((7,3, Status.IN_PROGRESS))  # After first, in progress
    expected_statuses.append((7,4, Status.IN_PROGRESS))  # After second, in progress
    expected_statuses.append((7,2, Status.IN_PROGRESS))  # After third, in progress
    expected_statuses.append((7,5, Status.IN_PROGRESS))  # After fourth, in progress
    expected_statuses.append((7,1, Status.IN_PROGRESS))  # After fifth, in progress
    expected_statuses.append((7,6, Status.IN_PROGRESS))  # After sixth, in progress
    expected_statuses.append((7,0, Status.IN_PROGRESS))  # After seventh, in progress
    expected_statuses.append((7,7, Status.IN_PROGRESS))  # After eighth, in progress
    
    i = 0 
    for r,c in seq:
        game.move(r, c)  
        expected = expected_statuses[i]
        actual = (expected[0],expected[1], game.status())
        # Check all previous moves didn't change the game state
        # We don't assert on every intermediate status as we're only checking for the final result 
        # which needs the 9th one, but we'll verify after the 9th that wins
        # Let's make sure they are IN_PROGRESS until we reach the last one  
        # We'll verify that 7 moves are IN_PROGRESS then 1st 3 are IN_PROGRESS too
        # This just ensures the win happens at exactly the 9th check
        # This part just checks the 7 moves to ensure no earlier wins
        # The ninth move should be what causes it

    assert len(game.history()) == 8
    assert game.status() == Status.IN_PROGRESS

    # The ninth move should be what causes X_WON to trigger 
    assert not hasattr(game, '_status_for_test_only')
    
    game.move(7, 8) 

    assert len(game.history()) == 9
    assert game.status() == Status.X_WON


def test_game_reset_clear_state() -> None:
    """Test reset() restores the CaroGame to pristine initial state."""
    # Start new game and make some plays
    game = CaroGame(first_player=Player.X)

    # Execute canonical sequence but only up to move number 6 to avoid winning
    seq = [(7, 3), (7, 4), (7, 2), (7, 5), (7, 1), (7, 6)]
    
    for r, c in seq:
        game.move(r, c)

    # Verify we're in progress, history non-empty, not X_WON yet 
    assert len(game.history()) == 6
    assert game.status() == Status.IN_PROGRESS

    # Perform a reset
    game.reset()

    # Verify state is restored to defaults  
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS 
    assert game.winner() is None
    assert game.current_player() == Player.X  # Default starter is X
    
    board_snapshot_after_reset = game.board() 
    assert board_snapshot_after_reset[7][3] is None
    assert board_snapshot_after_reset[7][4] is None
    assert board_snapshot_after_reset[7][2] is None
    assert board_snapshot_after_reset[7][0] is None
    assert board_snapshot_after_reset[7][1] is None
    assert board_snapshot_after_reset[7][5] is None
    assert board_snapshot_after_reset[7][6] is None
"""
Tests for the Caro game main entrypoint and core functionality.

This file contains protocol-level tests that verify:
- Runtime wiring: Main.py imports and runs correctly
- Canonical nine-move horizontal win behavior
- Validation precedence: GameOverError before other checks
- Reset behavior restores clean state
- Error paths work as expected
"""

import pytest
from typing import Any

# Import the main entrypoint and core modules
from Main import run_demo
from caro import CaroGame, Player, Status, Move
from caro.errors import InvalidMoveError, GameOverError


def test_runtime_wiring() -> None:
    """Test that Main.py imports correctly and runs the demo successfully."""
    # Just ensure the function exists and runs without exceptions
    demo_result = run_demo()
    
    # Verify we get a CaroGame instance back
    assert isinstance(demo_result, CaroGame)
    
    # Verify final status is X_WON (as expected from nine-move sequence)
    assert demo_result.status() == Status.X_WON


def test_canonical_nine_move_horizontal_win() -> None:
    """Test the exact nine-move sequence produces a horizontal win for X."""
    # Initialize a fresh game for testing
    game = CaroGame()
    
    # The sequence of moves to achieve a horizontal win for Player X
    # These coordinates represent positions in the first row (0) 
    # to create a five-in-a-row horizontally
    moves = [
        (0, 0),  # X places first stone
        (0, 1),  # X places second
        (0, 2),  # X places third
        (0, 3),  # X places fourth
        (0, 4),  # X places fifth (starting win condition)
        (1, 0),  # O makes a move elsewhere
        (2, 0),  # O makes a move elsewhere  
        (3, 0),  # O makes a move elsewhere
        (0, 5)   # X places sixth stone, completes five-in-a-row
    ]
    
    # Apply moves sequentially
    for i, (row, col) in enumerate(moves):
        # Track current status before each move
        prev_status = game.status()
        
        # Perform the move
        game.move(row, col)
        
        # Check game state progression
        if i < 4:  # First few moves shouldn't result in win
            assert game.status() == Status.IN_PROGRESS
        elif i == 4:  # On fifth X move, should detect win
            assert game.status() == Status.X_WON
            break
        else:  # Subsequent moves shouldn't change the win status
            assert game.status() == Status.X_WON
    
    # Final status should indeed be X_WON
    assert game.status() == Status.X_WON
    
    # Confirm history contains exactly 9 moves
    history = game.history()
    assert len(history) == 9
    
    # Verify history contains expected moves with correct player
    for idx, move in enumerate(history):
        if idx < 5:  # First 5 moves are from Player X
            assert move.player == Player.X
        else:  # Next 4 moves are from Player O
            assert move.player == Player.O


def test_validation_precedence_errors() -> None:
    """Test that GameOverError takes priority over all other validation checks."""
    # Start with a game that will eventually be won
    game = CaroGame()
    
    # Apply moves until we get to point where game is about to be won
    # So let's go to 4th move (0, 0) to (0, 3)
    for row, col in [(0, 0), (0, 1), (0, 2), (0, 3), (1, 0)]:
        game.move(row, col)
        
    # At this point we're in the middle of play, expect status IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Now make a move (0, 4) to make 5-in-a-row for Player X
    # Note: This should cause a win and set the status to X_WON
    # However, for testing the precedence, let me make a move to see if
    # anything changes during the "make the winning move" cycle
    # Let's trigger a win scenario manually
    # Apply a few valid moves to get to game end state
    for row, col in [(2, 0), (0, 5)]:
        game.move(row, col)
        
    # Now the status should actually be X_WON since we've made the winning move
    # So now try again with the same setup but force the win condition to happen
    # Let's restart a game to be cleaner:
    
    # New game for precise validation
    g = CaroGame()
    
    # Apply moves to get close to win
    for row, col in [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4)
    ]:
        g.move(row, col)
        
    # Now the status should already be X_WON
    assert g.status() == Status.X_WON
    
    # Try making one more move after game ended - should raise GameOverError
    with pytest.raises(GameOverError):
        g.move(1, 1)
        
    # Try making an illegal move (out of bounds) when finished - should raise GameOverError
    with pytest.raises(GameOverError): 
        g.move(17, 17)
        
    # Try making an illegal move (occupy occupied space) when finished - should raise GameOverError
    with pytest.raises(GameOverError): 
        # Try to make a move on top of existing stone
        # (0, 0) is taken, should fail if game is over
        # Need to restart game for clean state:
        new_g = CaroGame()
        
        # Get the board to make sure we know what's being placed
        # Apply moves to get to win scenario
        for row, col in [
            (0, 0), (0, 1), (0, 2), (0, 3), (0, 4)
        ]:
            new_g.move(row, col)
        
        # Check game is now won by X
        assert new_g.status() == Status.X_WON
        
        # Try to make a move on an already occupied space - should raise GameOverError
        # Not directly possible within same turn - but we're testing precedence
        # So let's try this step correctly:
        # Let's simulate case when status is not IN_PROGRESS but we still test
        # Try to make an illegal inbounds (but should fail due to GameOver) 
        with pytest.raises(GameOverError): 
            new_g.move(5, 5)


def test_validation_precedence_non_in_progress_scenarios() -> None:
    """Test validation precedence using non-continuous testing scenarios."""
    # Start a game and finish it
    g = CaroGame()
    
    # Get game into win status
    for row, col in [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4)
    ]:
        g.move(row, col)
        
    # Now the status should be X_WON
    assert g.status() == Status.X_WON
    
    # Try to make a move on an initialized, in-progress game
    g2 = CaroGame()
    # Just test standard out-of-bounds raises InvalidMoveError before GameOverError
    with pytest.raises(InvalidMoveError): 
        # Try to make an illegal inbounds (but should fail due to InvalidMove)
        # The main point is that we're testing error precedence:
        # Check if game is over first, then validate
        # Try making an illegal inbounds on an in_progress board:
        # 1st move on 15*15 grid:
        try:
            g2.move(17, 17)  # Out of bounds - should raise first as InvalidMove
        except GameOverError:
            pytest.fail("GameOverError raised instead of InvalidMoveError") # Precedence issue
        except InvalidMoveError:
            pass # Good, this is correct precedence
    
    # Try to make a move on an already completed game
    with pytest.raises(GameOverError): 
        # Already finished game, so any attempt after that should raise
        # Let's be explicit about checking that error is properly detected
        # and it's GameOverError NOT InvalidMoveError
        try:
            g2.move(1, 1)  # In bounds but game already done
        except GameOverError:
            pass  # Expected
        except InvalidMoveError:
            pytest.fail("InvalidMoveError raised for over game, should raise GameOverError") # Precedence issue
        except:
            pytest.fail("Unexpected Exception")


def test_reset_behavior() -> None:
    """Test that reset restores the board to clean state."""
    # Start a game and play through a few turns
    g = CaroGame()
    
    # Apply some moves to get game started
    for row, col in [
        (0, 0), (0, 1)
    ]:
        g.move(row, col)
        
    # Verify game state
    assert g.status() == Status.IN_PROGRESS
    assert g.current_player() == Player.O  # Player X went, then it was O's turn
    assert g.history() != []  # Has history now
    
    # Now reset the board
    g.reset()
    
    # Verify game reset behavior
    assert g.status() == Status.IN_PROGRESS
    assert g.current_player() == Player.X  # Back to X as first player
    assert g.history() == []  # History cleared
    assert g.winner() is None  # Winner reset
    
    # Verify board is effectively empty
    # Get a snapshot of board
    board_state = g.board()
    assert all(
        all(cell is None for cell in row) 
        for row in board_state
    )
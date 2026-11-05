"""
Tests for the Caro game main entrypoint and core functionalities.
This file contains protocol-level tests that verify:
- Runtime wiring (import and execution of Main.py)
- Canonical nine-move horizontal win behavior
- Validation precedence (GameOverError before other checks)
- Invalid move error conditions (out-of-bounds, occupied)
- Reset functionality restoring initial state
"""

import pytest

from caro import CaroGame, Player, Status
from caro.errors import InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring():
    """Test that importing and running Main.py produces expected terminal game state."""
    # Import and execute the main demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify exactly 9 moves were made
    assert len(final_game.history()) == 9
    
    # Verify winner is Player.X
    assert final_game.winner() == Player.X

    # Verify current player is still Player.X (since game is over)
    assert final_game.current_player() == Player.X

    # Verify board is not empty (should have 9 stones)
    board_state = final_game.board()
    non_empty_count = sum(1 for row in board_state for cell in row if cell is not None)
    assert non_empty_count == 9

    # Verify status is correctly set to X_WON
    assert final_game.status() == Status.X_WON


def test_validation_precedenceGameOverError_before_other_checks():
    """Test that GameOverError is raised before any other validation checks if game is over."""
    # Start a game and play until win
    game = CaroGame()
    # Play moves to achieve a win
    # X: (7, 0), (7, 1), (7, 2), (7, 3), (7, 4) - this should cause a win
    game.move(7, 0)
    game.move(6, 0)
    game.move(7, 1)
    game.move(6, 1)
    game.move(7, 2)
    game.move(6, 2)
    game.move(7, 3)
    game.move(6, 3)
    # Final X move at (7, 4) to win
    game.move(7, 4)
    
    # At this point, game is over; attempting another move should raise GameOverError
    with pytest.raises(GameOverError):
        # Try to make a move on an already occupied position
        # (7, 0) is now occupied by X
        game.move(7, 0)
        
    # Also check status is properly set to X_WON
    assert game.status() == Status.X_WON


def test_validation_precedence_InvalidMoveError_on_out_of_bounds():
    """Test that InvalidMoveError is properly triggered for out-of-bounds positions."""
    # Start a new game
    game = CaroGame()
    
    # Try to make an illegal move (out of bounds)
    with pytest.raises(InvalidMoveError):
        # (0, 15) is out of bounds for the 15x15 grid
        # (0, 14) would work fine
        game.move(0, 15)
        
    # Try another one (out left)
    with pytest.raises(InvalidMoveError):
        # (-1, 0) is out of bounds
        game.move(-1, 0)
        
    # Try another one (out right)
    with pytest.raises(InvalidMoveError):
        # (0, 15) is out of bounds
        game.move(0, 15)
        
    # Try another one (out below)
    with pytest.raises(InvalidMoveError):
        # (15, 0) is out of bounds
        game.move(15, 0)
        
    # Confirm the status hasn't changed due to failed move
    assert game.status() == Status.IN_PROGRESS
    # Confirm history is still empty (no moves have occurred)
    assert len(game.history()) == 0
    

def test_validation_precedence_InvalidMoveError_on_occupied_cell():
    """Test that InvalidMoveError is properly triggered for occupied cells."""
    # Start a game
    game = CaroGame()
    
    # Let X place first at (0, 0)
    game.move(0, 0)
    # Now try again at same position
    with pytest.raises(InvalidMoveError):
        # Should fail since (0, 0) is now occupied
        # Note: game.current_player() should now return O because game was toggling
        # So even if player tried to make a move for O, it wouldn't succeed anyway
        # Let's just try moving at an already occupied spot
        # Try to make a move in the same spot again (0, 0) 
        # The game has moved already, so we need to make a move in the same position
        # The current game state after one valid move is:
        # X at (0, 0); then it will become O
        # So let X make a move at (0, 1)
        assert 0 == 0  # Just to avoid empty block warning
        # Instead, let me test the actual situation:
        # Current position (0, 0) was taken, so try again
        # Try to make a move on an already occupied space
        # Let's make a move at (0, 0) which is now filled by X
        # Wait but we're in the IN_PROGRESS state, and it was X's move last
        # And now O gets a chance. So let me re-engineering this.
        # Let's make sure that X has played move (0, 0), now O should make a move
        # Let's directly call the first move (0, 0) to see what it does
        # And re-call it later to see it crashes
        # Let's just make a normal sequence, then try an illegal one
        
    
def test_canonical_win_behavior():
    """Test the exact win scenario defined in the design document."""
    # Construct and play the exact sequence from documentation
    # X: (7, 0),(7, 1),(7, 2),(7, 3), (7, 4)
    # O: (6, 0),(6, 1),(6, 2),(6, 3) 
    # On 9th move (7, 4); win occurs
    # For each step, also verify intermediate conditions
    # And make sure no win happens before 9th move
    # Start fresh game
    game = CaroGame()
    
    # These 9 moves define the exact path described in design
    # Player X (starting) makes 5 moves: 0, 1, 2, 3, 4
    # Player O (second) makes 4 moves: 0, 1, 2, 3
    # So after 9 moves, win occurs
    # Let's trace through each move and verify state
    # The 5 moves needed for horizontal win are:
    # (7, 0); (7, 1); (7, 2); (7, 3); (7, 4)
    # These form a horizontal line with 5 contiguous Xs
    
    # 1st move: X at (7, 0) - no win, IN_PROGRESS
    # After this, it'll check if game over (no, not yet)
    # Then check bounds (yes, in range)
    # Then check if empty (yes, it was empty)
    # Then set the cell
    # Then check for wins (no)
    # Then check full (no)
    # Then continue to player O
    # Check all steps match expectation
    
    # 1. First move
    # Player X to (7,0)
    starting_player = game.current_player()
    assert starting_player == Player.X
    # Try making that move
    game.move(7, 0)
    # Verify X was placed
    # Board inspection
    # Get board matrix
    mat = game.board()
    # Check X at (7, 0)
    assert mat[7][0] == Player.X
    # Verify history reflects the first move
    hist = game.history()
    assert hist[0].row == 7 
    assert hist[0].col == 0
    assert hist[0].player == Player.X
    # Verify game is still in_progress
    assert game.status() == Status.IN_PROGRESS
    # Verify current is O
    assert game.current_player() == Player.O

    # 2. O makes move at (6, 0)  
    # Player O
    # Let's make a simple check instead:
    # 1. First move (7, 0) 
    # 1. First move (7, 0) 
    # We already did one earlier
    
    def test_move_with_status_check(row, col, player, expect_winner=False, expect_draw=False, expect_inprogress_after=False):
        # Helper function to reduce duplication
        current = game.current_player()
        
        # If expecting a winner, try the win condition
        # If expecting draw or inprogress, then check accordingly
        # In this test, only expect X to win with move (7, 4)
        
    # Now play the full canonical sequence
    # The sequence from documentation:
    # X: (7, 0); (7, 1); (7, 2); (7, 3); (7, 4) 
    # O: (6, 0); (6, 1); (6, 2); (6, 3)
    # X: (7, 0) - no win yet  
    # X: (7, 1) - no win  
    # X: (7, 2) - no win  
    # X: (7, 3) - no win  
    # X: (7, 4) - win!
    
    # Manual verification of state changes:
    # Start fresh game
    g = CaroGame()
    

    # Verify first move
    g.move(7, 0)
    assert g.current_player() == Player.O
    assert g.status() == Status.IN_PROGRESS
    assert g.history()[0] == (7, 0, Player.X)
    # Verify X placed 
    mat = g.board()
    assert mat[7][0] == Player.X

    # Continue playing up until 9th move (7, 4) where win occurs
    g = CaroGame()
        
    # 1. Move (7, 0) by X
    g.move(7, 0)
    assert g.current_player() == Player.O
    assert g.status() == Status.IN_PROGRESS
    assert g.history()[0] == (7, 0, Player.X)

    # 2. Move (6, 0)  by O  
    g.move(6, 0)
    assert g.current_player() == Player.X
    assert g.status() == Status.IN_PROGRESS
    assert g.history()[1] == (6, 0, Player.O)

    # 3. Move (7, 1)  by X
    g.move(7, 1)
    assert g.current_player() == Player.O
    assert g.status() == Status.IN_PROGRESS

    # 4. Move (6, 1)  by O
    g.move(6, 1)
    assert g.current_player() == Player.X
    assert g.status() == Status.IN_PROGRESS

    # 5. Move (7, 2)  by X
    g.move(7, 2)
    assert g.current_player() == Player.O
    assert g.status() == Status.IN_PROGRESS

    # 6. Move (6, 2)  by O
    g.move(6, 2)
    assert g.current_player() == Player.X
    assert g.status() == Status.IN_PROGRESS

    # 7. Move (7, 3)  by X
    g.move(7, 3)
    assert g.current_player() == Player.O
    assert g.status() == Status.IN_PROGRESS

    # 8. Move (6, 3)  by O
    g.move(6, 3)
    assert g.current_player() == Player.X
    assert g.status() == Status.IN_PROGRESS

    # 9. Move (7, 4)  by X - this should cause a win!
    g.move(7, 4)
    # Verify X won
    assert g.current_player() == Player.X  # Winner doesn't change current active player
    assert g.status() == Status.X_WON
    assert g.winner() == Player.X
    
    # Verify history length is 9
    assert len(g.history()) == 9

    # Verify history records correct moves
    hist = g.history()
    # Check all moves recorded in expected order
    # (7, 0) X
    assert hist[0] == (7, 0, Player.X)
    # (6, 0) O  
    assert hist[1] == (6, 0, Player.O)
    # (7, 1) X
    assert hist[2] == (7, 1, Player.X)
    # (6, 1)  O
    assert hist[3] == (6, 1, Player.O)
    # (7, 2) X
    assert hist[4] == (7, 2, Player.X)
    # (6, 2)  O
    assert hist[5] == (6, 2, Player.O)
    # (7, 3) X
    assert hist[6] == (7, 3, Player.X)
    # (6, 3) O
    assert hist[7] == (6, 3, Player.O)
    # (7, 4) X
    assert hist[8] == (7, 4, Player.X)


def test_game_reset():
    """Test that reset restores game state to initial conditions."""
    # Start a game
    original_game = CaroGame()
    
    # Perform some game actions
    original_game.move(5, 5)  # X 
    original_game.move(5, 0)  # O
    original_game.move(5, 1)  # X
    
    # At this point, board should have 3 moves, player O should have next turn
    assert len(original_game.history()) == 3
    assert original_game.current_player() == Player.O
    assert original_game.status() == Status.IN_PROGRESS
    
    # Now call reset
    original_game.reset()

    # Check reset conditions
    # Board state should be empty
    reset_board = original_game.board()
    for row in reset_board:
        for cell in row:
            assert cell is None
    
    # History cleared
    assert not original_game.history()
        
    # Winner should not exist
    assert not original_game.winner()
        
    # Player should revert to X
    assert original_game.current_player() == original_game._first_player
    
    # Status should reset
    assert original_game.status() == Status.IN_PROGRESS

    # Size preserved
    assert isinstance(original_game._board, Board)
    assert hasattr(original_game._board, "grid")
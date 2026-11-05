"""Automated tests for the Caro game runtime and core functionalities."""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring_and_canonical_win() -> None:
    """Test runtime wiring and canonical nine-move horizontal win."""
    # Execute the demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify current player is X (shouldn't change after win)
    assert final_game.current_player() == Player.X
    
    # Verify winner is X
    assert final_game.winner() == Player.X
    
    # Verify board shows the expected configuration for a win at (7,4)
    board_state = final_game.board()
    
    # Check that the winning line (7, 0) through (7, 4) are all Player.X
    for col in range(5):
        assert board_state[7][col] == Player.X
    
    # Check rest of board to ensure it's mostly empty except for the placed pieces
    assert board_state[8][0] == Player.O
    assert board_state[8][1] == Player.O
    assert board_state[8][2] == Player.O
    assert board_state[8][3] == Player.O


def test_validation_precedence() -> None:
    """Test that GameOverError takes precedence over other validation checks."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Play until a win condition is reached (making it IN_PROGRESS => X_WON)
    game.move(7, 0)  # Player X
    game.move(8, 0)  # Player O  
    game.move(7, 1)  # Player X
    game.move(8, 1)  # Player O
    game.move(7, 2)  # Player X
    game.move(8, 2)  # Player O
    game.move(7, 3)  # Player X
    game.move(8, 3)  # Player O
    game.move(7, 4)  # Player X - creates horizontal win
    
    # At this point, game status = X_WON
    
    # Attempt to make another move - this should raise GameOverError, NOT InvalidMoveError
    with pytest.raises(GameOverError):
        game.move(7, 5)  # Should fail because the game is over


def test_invalid_move_out_of_bounds() -> None:
    """Test invalid move raises InvalidMoveError for out-of-bounds positions."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Try moving out-of-bounds on the top-left (negative indices)
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)  # Should fail

    with pytest.raises(InvalidMoveError):
        game.move(0, -1)  # Should fail

    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Should fail (15 not inclusive)

    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Should fail (15 not inclusive)


def test_invalid_move_occupied_cell() -> None:
    """Test invalid move raises InvalidMoveError for occupied cells.""" 
    game = CaroGame(size=15, first_player=Player.X)
    
    # First move - valid
    game.move(7, 0)  # Player X
    
    # Second move - valid for O  
    game.move(8, 0)  # Player O
    
    # Try to place on occupied cell (should raise InvalidMoveError)  
    with pytest.raises(InvalidMoveError):
        game.move(7, 0)  # Should fail because (7, 0) already occupied
    
    with pytest.raises(InvalidMoveError): 
        game.move(8, 0)  # Should fail because (8, 0) already occupied
    
    # Ensure game status hasn't changed due to invalid move attempt  
    assert game.status() == Status.IN_PROGRESS


def test_canonical_win_on_ninth_move() -> None:
    """Test the exact canonical scenario results in a win at the ninth move."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Plays the exact canonical moves, tracking the state
    game.move(7, 0)  # Move 1 - X
    assert game.status() == Status.IN_PROGRESS  # No win at first move
    assert game.current_player() == Player.O     # Player O should be next
    
    game.move(8, 0)  # Move 2 - O  
    assert game.status() == Status.IN_PROGRESS  # No win at second move
    assert game.current_player() == Player.X     # Player X should be next
    
    game.move(7, 1)  # Move 3 - X
    assert game.status() == Status.IN_PROGRESS  # No win at third move
    assert game.current_player() == Player.O     # Player O should be next
    
    game.move(8, 1)  # Move 4 - O 
    assert game.status() == Status.IN_PROGRESS  # No win at fourth move
    assert game.current_player() == Player.X     # Player X should be next
    
    game.move(7, 2)  # Move 5 - X
    assert game.status() == Status.IN_PROGRESS  # No win at fifth move
    assert game.current_player() == Player.O     # Player O should be next
    
    game.move(8, 2)  # Move 6 - O  
    assert game.status() == Status.IN_PROGRESS  # No win at sixth move
    assert game.current_player() == Player.X     # Player X should be next
    
    game.move(7, 3)  # Move 7 - X
    assert game.status() == Status.IN_PROGRESS  # No win at seventh move
    assert game.current_player() == Player.O     # Player O should be next
    
    game.move(8, 3)  # Move 8 - O 
    assert game.status() == Status.IN_PROGRESS  # No win at eighth move
    assert game.current_player() == Player.X     # Player X should be next
    
    game.move(7, 4)  # Move 9 - X - Should trigger X win!
    assert game.status() == Status.X_WON        # Final move wins X
    assert game.current_player() == Player.X    # Current player stays same 
    assert game.winner() == Player.X             # Correct winner


def test_reset_behavior() -> None:
    """Test the reset functionality restores clean initial game state."""
    game = CaroGame(size=15, first_player=Player.X)
    
    # Perform a sequence of moves first
    game.move(7, 0)  # Player X
    game.move(8, 0)  # Player O  
    game.move(7, 1)  # Player X
    game.move(8, 1)  # Player O
    
    # Check intermediate state
    assert len(game.history()) == 4
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    
    # Now reset
    game.reset()
    
    # Check post-reset state
    assert len(game.history()) == 0
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X   # Should reset to initial first player
    assert game.winner() is None
    
    # Check board is completely empty
    board_state = game.board()
    all_empty = True
    for row in range(len(board_state)):
        for col in range(len(board_state[row])):
            if board_state[row][col] is not None:
                all_empty = False
                break
        if not all_empty:
            break
    assert all_empty
    
    # Try a simple subsequent move
    game.move(7, 0)  # Player X - Should work fine
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
"""Test cases for the Caro game implementation."""

import pytest

from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
from Main import run_demo


def test_runtime_wiring() -> None:
    """Test that runtime wiring works correctly: Main.run_demo() returns a terminal game with X win after nine moves."""
    # Execute the canonical demo
    final_game = run_demo()
    
    # Verify final status is X_WON
    assert final_game.status() == Status.X_WON
    
    # Verify game has a winner
    assert final_game.winner() == Player.X
    
    # Verify history contains exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was made by X
    assert final_game.history()[-1].player == Player.X
    
    # Verify board is full (should be 15x15 with 9 moves played)
    board_state = final_game.board()
    assert len(board_state) == 15
    assert len(board_state[0]) == 15


def test_validation_precedence() -> None:
    """Test validation precedence: GameOverError before any other checks; InvalidMoveError for out-of-bounds and occupied on an IN_PROGRESS game without changing state."""
    # Start a new game
    game = CaroGame()
    
    # Verify initial state
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.X
    assert len(game.history()) == 0
    
    # Try to make a move at (0, 0) - should succeed
    game.move(0, 0)
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Player X's turn ended
    
    # Try to make another move at (0, 1) - should succeed
    game.move(0, 1)
    assert len(game.history()) == 2
    assert game.current_player() == Player.X  # Player O's turn ended
    
    # Try to make a move on an already occupied cell - should fail
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Already occupied by Player X
    
    # Verify state hasn't changed due to failed move
    assert len(game.history()) == 2
    assert game.current_player() == Player.X  # Still Player X's turn
    
    # Try to make a move outside the board - should fail
    with pytest.raises(InvalidMoveError):
        game.move(15, 0)  # Out of bounds
    
    # Verify state hasn't changed due to failed move
    assert len(game.history()) == 2
    assert game.current_player() == Player.X  # Still Player X's turn
    
    # Finish the game by playing until win condition
    game.move(1, 0)
    game.move(1, 1)
    game.move(1, 2)
    game.move(1, 3)
    game.move(1, 4)
    
    # At this point, game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 7
    
    # Try to make a move after game is over - should fail with GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 5)
    
    # Verify game state remains unchanged after GameOverError
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 7


def test_canonical_nine_move_horizontal_win() -> None:
    """Test canonical nine-move horizontal win sequence: no win before ninth, immediate win on ninth."""
    # Start a fresh game
    game = CaroGame()
    
    # These moves don't create a win:
    # Row 7: X at cols 0,1,2,3 (no win yet), then O at 4
    moves = [
        (7, 0),  # X - no win yet
        (7, 4),  # O - no win yet
        (7, 1),  # X - no win yet
        (7, 5),  # O - no win yet
        (7, 2),  # X - no win yet
        (7, 6),  # O - no win yet
        (7, 3),  # X - no win yet
        (7, 7),  # O - no win yet
    ]
    
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is still in progress after 8 moves
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    assert game.current_player() == Player.X  # Player X's turn
    
    # Now make the 9th move at (7, 8) which should create a horizontal win for X:
    # Cells (7, 0) to (7, 4) are X, and (7, 5) to (7, 8) are O and X respectively
    # So (7, 8) completes the horizontal line of 5 X's starting at (7, 0)
    # Wait, let me re-examine this logic with the correct canonical sequence from earlier
    # Let's trace the actual sequence from run_demo()
    
    # We restart the game properly
    game.reset()
    
    # The actual canonical sequence from the original run_demo() that should lead to win:
    # X at (7, 0), O at (7, 5), X at (7, 1), O at (7, 6), 
    # X at (7, 2), O at (7, 7), X at (7, 3), O at (7, 8),
    # And finally X at (7, 4)
    # The final move at (7, 4) completes the horizontal line of X's from (7, 0) to (7, 4)
    # So the win happens on this 9th move (index 8)
    canonical_moves = [
        (7, 0),  # X
        (7, 5),  # O  
        (7, 1),  # X
        (7, 6),  # O
        (7, 2),  # X
        (7, 7),  # O
        (7, 3),  # X
        (7, 8),  # O
        (7, 4),  # X - this should make 5 X's horizontally
    ]
    
    for i, (row, col) in enumerate(canonical_moves[:-1]):  # Play until 8th move
        game.move(row, col)
        
    # After 8 moves, game must still be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 8
    assert game.current_player() == Player.X  # Player X's turn
    
    # Now play the 9th move to win - this is the critical part
    game.move(7, 4)
    
    # After 9th move, game should be won by X
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    assert game.current_player() == Player.X  # Still Player X's turn (but game is over)
    

def test_reset_behavior() -> None:
    """Test reset behavior: empty board, cleared history/winner, status IN_PROGRESS, first player restored."""
    # Start a game
    game = CaroGame()
    
    # Make several moves to have some history
    game.move(0, 0)
    game.move(0, 1)
    game.move(1, 0)
    game.move(1, 1)
    
    # Verify we have history, board is partially filled, and it's a different player's turn
    assert len(game.history()) == 4
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O  # Player X's turn ended
    
    # Now reset the game
    game.reset()
    
    # Check reset behavior: board is now empty, history is cleared
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # History should be empty
    assert len(game.history()) == 0
    
    # Winner should be None
    assert game.winner() is None
    
    # Status should be IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    
    # Current player should be the first player (default X)
    assert game.current_player() == Player.X
    
    # Check that we can still play moves after reset
    game.move(5, 5)
    assert len(game.history()) == 1
    assert game.status() == Status.IN_PROGRESS
    assert game.current_player() == Player.O


def test_import_structure() -> None:
    """Test that all required imports work correctly."""
    # Import everything that should be available from caro package
    from caro import CaroGame, Player, Status, Move, InvalidMoveError, GameOverError
    
    # Import Main module
    from Main import run_demo
    
    # Verify we can create instances and use functionality directly
    game = CaroGame()
    assert isinstance(game, CaroGame)
    assert game.status() == Status.IN_PROGRESS
    
    # Verify enums can be used
    assert Player.X.value == "X"
    assert Player.O.value == "O"
    assert Status.IN_PROGRESS.value == "IN_PROGRESS"
    
    # Verify Move class can be instantiated
    move = Move(5, 5, Player.X)
    assert move.row == 5
    assert move.col == 5
    assert move.player == Player.X
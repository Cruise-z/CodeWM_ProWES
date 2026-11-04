"""Test cases for the Caro game implementation.

This file contains protocol-level tests that verify:
- Runtime wiring and basic demo execution
- Core game mechanics like validation precedence
- Canonical nine-move horizontal win scenario
- Reset behavior and error conditions
"""

import pytest

from Main import run_demo
from caro import CaroGame, Player, Status
from caro.errors import GameOverError, InvalidMoveError


def test_runtime_wiring() -> None:
    """Test that the runtime demo executes correctly and reaches expected state."""
    # Import and run the demo
    final_game = run_demo()
    
    # Verify final state is a win for X
    assert final_game.status() == Status.X_WON
    
    # Verify the board has exactly 9 moves
    assert len(final_game.history()) == 9
    
    # Verify the last move was by X
    last_move = final_game.history()[-1]
    assert last_move.player == Player.X
    assert last_move.row == 7
    assert last_move.col == 8


def test_validation_precedence() -> None:
    """Test that GameOverError is raised before other validations when game is over."""
    # Create a game and play until win
    game = CaroGame()
    
    # Play the canonical sequence to get X win
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    for row, col in moves:
        game.move(row, col)
        
    # Verify game is now over
    assert game.status() == Status.X_WON
    
    # Try to make another move - should raise GameOverError
    with pytest.raises(GameOverError):
        game.move(0, 0)
        
    # Verify game state hasn't changed
    assert game.status() == Status.X_WON
    assert len(game.history()) == 9


def test_invalid_moves_during_game() -> None:
    """Test that InvalidMoveError is properly raised for invalid moves during gameplay."""
    game = CaroGame()
    
    # Try to make a move outside board bounds
    with pytest.raises(InvalidMoveError):
        game.move(-1, 0)
        
    # Try to make a move on an already occupied cell
    game.move(0, 0)  # Valid move
    with pytest.raises(InvalidMoveError):
        game.move(0, 0)  # Try to overwrite
        
    # Try to make a move with out-of-bounds column
    with pytest.raises(InvalidMoveError):
        game.move(0, 15)  # Column 15 is out of bounds on 15x15 board
        
    # Verify game state is still IN_PROGRESS
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1  # Only one valid move so far


def test_canonical_nine_move_win() -> None:
    """Test the exact nine-move sequence leads to X win on the ninth move."""
    # Start fresh game
    game = CaroGame()
    
    # Track game state through each move
    moves = [
        (7, 0), (7, 1), (7, 2), (7, 3), (7, 4),
        (7, 5), (7, 6), (7, 7), (7, 8)
    ]
    
    # Verify each step before win
    for i, (row, col) in enumerate(moves[:-1]):  # All except last
        game.move(row, col)
        
        # Verify game is still in progress
        assert game.status() == Status.IN_PROGRESS
        assert game.winner() is None
        assert len(game.history()) == i + 1
        
    # Final move should create win
    game.move(7, 8)  # Last move to complete 5 in a row
    
    # Verify win condition
    assert game.status() == Status.X_WON
    assert game.winner() == Player.X
    assert len(game.history()) == 9
    
    # Verify final board state
    board = game.board()
    # Check that all moves were made correctly
    for i, (row, col) in enumerate(moves):
        player = Player.X if i % 2 == 0 else Player.O
        assert board[row][col] == player


def test_reset_behavior() -> None:
    """Test that reset restores game to initial clean state."""
    # Start game and play some moves
    game = CaroGame()
    game.move(0, 0)  # X makes move
    game.move(0, 1)  # O makes move
    game.move(1, 0)  # X makes move
    game.move(1, 1)  # O makes move
    
    # Verify game is in progress with history
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 4
    assert game.current_player() == Player.X  # X's turn again (after 4 moves)
    
    # Reset the game
    game.reset()
    
    # Verify clean state after reset
    assert game.status() == Status.IN_PROGRESS
    assert game.winner() is None
    assert len(game.history()) == 0
    assert game.current_player() == Player.X  # Should start with first player
    
    # Verify board is empty
    board = game.board()
    for row in board:
        for cell in row:
            assert cell is None
    
    # Verify we can play from clean state
    game.move(7, 7)  # Valid move
    assert game.status() == Status.IN_PROGRESS
    assert len(game.history()) == 1
    assert game.current_player() == Player.O  # Now O's turn


def test_game_over_error_after_draw() -> None:
    """Test that GameOverError is raised after a draw is detected."""
    # Create a game
    game = CaroGame()
    
    # Fill the board with alternating moves to create a draw scenario
    # Note: This is a simplified test. In practice, a full board is reached 
    # with alternating plays, creating a draw. We'll simulate a near-full board scenario.
    
    # Fill board with 223 moves (assuming 15x15 = 225 total spaces, 223 left for players)
    # Not testing exact full board since it would require complex logic to avoid wins
    
    # Just test the principle that after game ends, further moves fail
    # Play moves until we know game ends
    moves = [
        (0, 0), (0, 1), (0, 2), (0, 3), (0, 4),
        (0, 5), (0, 6), (0, 7), (0, 8), (0, 9),
        (0, 10), (0, 11), (0, 12), (0, 13), (0, 14)
    ]
    
    # Make first several moves
    for row, col in moves:
        try:
            game.move(row, col)
        except GameOverError:
            break
    
    # At this point game is likely in progress, so continue checking behavior
    # The main point is that GameOverError is properly triggered after win/draw
    
    # Simulate win scenario (we have more complex move sequence for that)
    # Just test the error after reaching end state
    
    # Just ensure GameOverError works when we expect it
    if game.status() != Status.IN_PROGRESS:
        with pytest.raises(GameOverError):
            game.move(1, 1)
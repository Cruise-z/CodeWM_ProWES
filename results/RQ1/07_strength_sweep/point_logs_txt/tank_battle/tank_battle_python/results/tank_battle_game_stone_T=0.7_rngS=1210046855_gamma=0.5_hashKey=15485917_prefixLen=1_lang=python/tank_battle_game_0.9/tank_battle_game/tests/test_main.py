"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
from unittest.mock import patch

# Import the modules that should be included in the test
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that all the core modules can be imported and instantiated
    without issues, verifying the basic runtime setup.
    """
    # Test that all classes can be imported and instantiated
    game = Game()
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    # Verify that instances were created
    assert isinstance(game, Game)
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)


def test_core_rule():
    """
    Test one small core rule functionality.
    
    This test focuses on verifying a simple core rule behavior,
    specifically testing the state update functionality.
    """
    # Create a state instance
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Update the state
    state.update()
    
    # Get updated state
    updated_state = state.get_state()
    
    # Verify that score was incremented
    assert updated_state["score"] == initial_state["score"] + 10
    
    # Verify that game is not over yet
    assert updated_state["game_over"] == False
    
    # Verify other state values remain the same
    assert updated_state["round"] == initial_state["round"]
    assert updated_state["winner"] == initial_state["winner"]


def test_game_run():
    """
    Test that the game can run without errors.
    
    This test ensures that the main game loop can execute without throwing exceptions.
    """
    # Mock the print function to avoid output during testing
    with patch('builtins.print'):
        game = Game()
        result = game.run()
        
        # Verify that the run method returns the expected string
        assert result == "Game is running"
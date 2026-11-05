"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    """Test that the game can be instantiated and run without errors."""
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run (no exceptions)
    try:
        # Mock the methods to avoid actual execution
        with patch.object(game._tank, 'move'), \
             patch.object(game._tank, 'fire'), \
             patch.object(game._projectile, 'move'), \
             patch.object(game._projectile, 'interact'), \
             patch.object(game._collision, 'detect'), \
             patch.object(game._state, 'update'):
            
            game.run()
            
        # If we reach here, the run method executed without raising an exception
        assert True
    except Exception as e:
        # If any exception occurs, the test should fail
        raise AssertionError(f"Game.run() raised an exception: {e}")


def test_core_rule():
    """Test one small core rule - state update functionality."""
    # Create a state instance
    state = State()
    
    # Verify initial state
    assert state._score == 0
    assert state._game_over is False
    assert state._round_number == 1
    
    # Call update method
    result = state.update()
    
    # Verify the update worked correctly
    assert result == "State updated"
    assert state._round_number == 2
    assert state._score == 0  # Score should remain unchanged in this simple implementation
    
    # Call update again
    result2 = state.update()
    
    # Verify second update
    assert result2 == "State updated"
    assert state._round_number == 3
    assert state._score == 0


def test_module_imports():
    """Test that all required modules can be imported successfully."""
    # These imports should not raise ImportError
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None


if __name__ == "__main__":
    # Run the tests when this file is executed directly
    test_runtime_wiring()
    test_core_rule()
    test_module_imports()
    print("All tests passed!")
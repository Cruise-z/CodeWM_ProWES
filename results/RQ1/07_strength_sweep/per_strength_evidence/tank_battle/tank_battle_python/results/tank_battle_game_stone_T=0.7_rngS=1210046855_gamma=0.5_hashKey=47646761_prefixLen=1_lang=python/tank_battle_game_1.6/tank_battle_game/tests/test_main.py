"""
Protocol-level test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
from pathlib import Path

# Add the project root to the Python path to ensure imports work correctly
project_root = Path(__file__).parent.parent
sys.path.insert(0, str(project_root))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game components can be imported and instantiated correctly.
    
    This test ensures that all the core modules can be imported and that
    the main Game class can be instantiated without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Game has the expected attributes
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Test that the attributes are of the correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_simple_collision_detection():
    """
    Test one small core rule: collision detection returns a boolean value.
    
    This test specifically targets the collision detection functionality
    to ensure it behaves as expected in the simplest case.
    """
    # Create a collision detector
    collision = Collision()
    
    # Test that detect() method exists and returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)
    
    # In the current implementation, detect() always returns False
    # This test verifies the behavior matches expectations
    assert result is False


def test_game_run_method():
    """
    Test that the game's run method executes without error.
    
    This test ensures that the main game loop can execute successfully
    with the current implementation.
    """
    # Create a game instance
    game = Game()
    
    # Test that run() method executes and returns expected string
    result = game.run()
    assert isinstance(result, str)
    assert result == "Game is running"


def test_state_update_and_get_state():
    """
    Test that state management works correctly.
    
    This test verifies that the State class can update its internal state
    and return it as a dictionary.
    """
    # Create a state manager
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert isinstance(initial_state, dict)
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] == ""
    
    # Update the state
    state.update()
    
    # Verify updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["round"] == 2
    assert updated_state["game_over"] is False
    assert updated_state["winner"] == ""


def test_state_reset():
    """
    Test that the state can be reset to initial values.
    
    This test ensures that the reset functionality works as expected.
    """
    # Create a state manager
    state = State()
    
    # Modify the state
    state.update()
    state.update()
    
    # Verify modified state
    assert state.get_state()["score"] == 20
    assert state.get_state()["round"] == 3
    
    # Reset the state
    state.reset()
    
    # Verify reset state
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] == ""
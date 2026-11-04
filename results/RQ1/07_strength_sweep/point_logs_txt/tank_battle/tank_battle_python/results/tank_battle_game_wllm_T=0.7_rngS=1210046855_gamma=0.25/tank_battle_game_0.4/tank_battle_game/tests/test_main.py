"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This test ensures that all components can be imported and instantiated
    correctly, verifying the basic runtime wiring of the game.
    """
    # Create an instance of the main Game class
    game = Game()
    
    # Verify that all expected components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run without raising exceptions
    try:
        # We don't actually run the full game loop here since it would be infinite
        # Instead, we just verify that the method exists and can be called
        game.run()
    except Exception as e:
        assert False, f"Game.run() raised an exception: {e}"


def test_core_rule():
    """
    Test one small core rule: tank movement and firing.
    
    This test verifies that the tank can move and fire correctly,
    which represents a core rule in the game mechanics.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify initial state
    assert tank._position == (0.0, 0.0)
    assert tank._is_firing is False
    
    # Test movement
    original_position = tank._position
    tank.move()
    
    # After moving, position should have changed
    assert tank._position != original_position
    assert tank._position == (1.0, 0.0)  # Expected movement: x increases by 1.0
    
    # Test firing
    tank.fire()
    
    # After firing, is_firing should be True
    assert tank._is_firing is True


def test_projectile_behavior():
    """
    Test projectile movement and interaction.
    
    This test verifies that the projectile moves correctly and interacts
    with the environment as expected.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify initial state
    assert projectile._position == (0.0, 0.0)
    assert projectile._is_active is False
    
    # Activate projectile
    projectile._is_active = True
    
    # Test movement
    original_position = projectile._position
    projectile.move()
    
    # After moving, position should have changed
    assert projectile._position != original_position
    assert projectile._position == (2.0, 0.0)  # Expected movement: x increases by 2.0
    
    # Test interaction (should deactivate after moving enough distance)
    projectile._position = (101.0, 0.0)  # Set position beyond expiration threshold
    projectile.interact()
    
    # After interaction, projectile should be deactivated
    assert projectile._is_active is False


def test_collision_detection():
    """
    Test collision detection functionality.
    
    This test verifies that the collision detection system can be instantiated
    and that the detect method exists and returns a boolean value.
    """
    # Create a collision instance
    collision = Collision()
    
    # Verify that the detect method exists and returns a boolean
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_state_management():
    """
    Test game state management.
    
    This test verifies that the state management system works correctly
    and can update and retrieve game state information.
    """
    # Create a state instance
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] == ""
    
    # Test state update
    state.update()
    
    # After update, score should have increased
    updated_state = state.get_state()
    assert updated_state["score"] == 1  # Default increment
    
    # Test game over condition
    state._game_score = 100
    state.update()
    
    # Check that game over was set correctly
    final_state = state.get_state()
    assert final_state["game_over"] is True
    assert final_state["winner"] == "Player"
    
    # Test reset functionality
    state.reset()
    
    # After reset, state should be back to initial values
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] == ""
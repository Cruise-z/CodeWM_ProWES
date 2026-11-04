"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
"""

import sys
import os

# Add the project root to the path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the main game components can be imported and instantiated correctly.
    
    This test ensures that the basic runtime wiring works as expected,
    verifying that all required classes can be imported and instantiated
    without errors.
    """
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test instantiation of Game class
    game = Game()
    assert game is not None
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Test instantiation of individual components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None


def test_core_collision_rule():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies that the collision detection logic works correctly
    with simple test cases.
    """
    # Create collision detector
    collision = Collision()
    
    # Test case 1: Tank and projectile are close enough to collide
    tank_pos = (0.0, 0.0)
    proj_pos = (0.5, 0.5)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is True, "Expected collision when distance <= threshold"
    
    # Test case 2: Tank and projectile are too far apart to collide
    tank_pos = (0.0, 0.0)
    proj_pos = (2.0, 2.0)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is False, "Expected no collision when distance > threshold"
    
    # Test case 3: Tank and projectile are exactly at the threshold
    tank_pos = (0.0, 0.0)
    proj_pos = (1.0, 0.0)
    result = collision.detect(tank_pos, proj_pos, collision_threshold=1.0)
    assert result is True, "Expected collision when distance equals threshold"


def test_game_loop_components():
    """
    Test that the main game loop components can be called without errors.
    
    This test verifies that the methods in the game components can be invoked
    as part of the game loop workflow.
    """
    # Create game instance
    game = Game()
    
    # Verify that each component's methods can be called
    # Tank methods
    tank = game._tank
    tank.move()
    fire_result = tank.fire()
    assert fire_result is not None
    
    # Projectile methods
    projectile = game._projectile
    projectile.move()
    interact_result = projectile.interact()
    assert interact_result is not None
    
    # Collision detection
    collision = game._collision
    result = collision.detect((0.0, 0.0), (0.5, 0.5))
    assert isinstance(result, bool)
    
    # State updates
    state = game._state
    state.update()
    state_dict = state.get_state()
    assert isinstance(state_dict, dict)
    
    # Verify state was updated
    assert state_dict["score"] >= 0
    assert state_dict["round"] >= 1


def test_state_management():
    """
    Test the state management functionality.
    
    This test verifies that the game state can be properly updated and retrieved.
    """
    # Create state manager
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["is_game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state
    state.update()
    updated_state = state.get_state()
    assert updated_state["score"] == 10  # Default increment
    assert updated_state["round"] == 2   # Default increment
    
    # Reset state
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["is_game_over"] is False
    assert reset_state["winner"] is None
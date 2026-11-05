"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to ensure imports work correctly
sys.path.insert(0, os.path.dirname(os.path.dirname(os.path.abspath(__file__))))

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """
    Test that the game can be instantiated and run without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None
    
    # Verify that the game can be run without exceptions
    # Note: This test doesn't actually run the full game loop,
    # but ensures the structure is sound
    try:
        # We're not calling run() here since it would enter an infinite loop
        # Instead, we verify the structure is correct
        assert hasattr(game, 'tank')
        assert hasattr(game, 'projectile')
        assert hasattr(game, 'collision')
        assert hasattr(game, 'state')
    except Exception as e:
        assert False, f"Game initialization or structure failed: {e}"


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between projectile and tank.
    
    This test verifies the collision detection logic works correctly.
    """
    # Create a collision detector
    collision = Collision()
    
    # Create a tank at position (0, 0)
    tank = Tank()
    tank._x = 0.0
    tank._y = 0.0
    
    # Create a projectile at the same position (should collide)
    projectile = Projectile(0.0, 0.0)
    
    # Test collision detection
    result = collision.detect(projectile, tank)
    assert result is True, "Projectiles at same position should collide"
    
    # Create a projectile at a position outside the collision threshold
    projectile_far = Projectile(15.0, 0.0)  # 15 units away
    
    # Test collision detection with distant projectile
    result = collision.detect(projectile_far, tank)
    assert result is False, "Projectiles outside threshold should not collide"
    
    # Test with a projectile within the threshold
    projectile_near = Projectile(5.0, 0.0)  # 5 units away
    
    # Test collision detection with near projectile
    result = collision.detect(projectile_near, tank)
    assert result is True, "Projectiles within threshold should collide"


def test_core_rule_projectile_movement():
    """
    Test one small core rule: projectile movement and interaction.
    
    This test verifies the projectile movement logic works correctly.
    """
    # Create a projectile at position (10, 10)
    projectile = Projectile(10.0, 10.0)
    
    # Store initial position
    initial_x, initial_y = projectile.get_position()
    
    # Move the projectile
    projectile.move()
    
    # Check that position has changed
    new_x, new_y = projectile.get_position()
    assert new_x != initial_x or new_y != initial_y, "Projectile should have moved after calling move()"
    
    # Move again to check continued movement
    projectile.move()
    final_x, final_y = projectile.get_position()
    
    # Verify consistent movement pattern
    assert final_x != new_x or final_y != new_y, "Projectile should continue moving"


def test_core_rule_tank_firing():
    """
    Test one small core rule: tank firing logic.
    
    This test verifies the tank firing logic works correctly.
    """
    # Create a tank
    tank = Tank()
    
    # Initially, tank should be able to fire
    assert tank.can_fire() is True, "Tank should initially be able to fire"
    
    # Fire a projectile
    projectile = tank.fire()
    
    # Verify that a projectile was returned
    assert projectile is not None, "Firing should return a projectile"
    assert isinstance(projectile, Projectile), "Returned object should be a Projectile"
    
    # After firing, tank should not be able to fire immediately
    assert tank.can_fire() is False, "Tank should not be able to fire immediately after firing"


def test_core_rule_game_state_update():
    """
    Test one small core rule: game state updates.
    
    This test verifies the game state update logic works correctly.
    """
    # Create a game state manager
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Verify initial values
    assert initial_state["score"] == 0
    assert initial_state["health"] == 100
    assert initial_state["level"] == 1
    
    # Update state with a "hit" event
    state.update("hit")
    
    # Check that health decreased and event was recorded
    updated_state = state.get_state()
    assert updated_state["health"] == 90  # 100 - 10
    assert "hit" in updated_state["events"]
    
    # Update state with a "tick" event
    state.update("tick")
    
    # Check that score increased and event was recorded
    updated_state = state.get_state()
    assert updated_state["score"] == 1  # 0 + 1
    assert "tick" in updated_state["events"]
    
    # Reset the state
    state.reset()
    
    # Verify state was reset
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["health"] == 100
    assert reset_state["level"] == 1
    assert len(reset_state["events"]) == 0
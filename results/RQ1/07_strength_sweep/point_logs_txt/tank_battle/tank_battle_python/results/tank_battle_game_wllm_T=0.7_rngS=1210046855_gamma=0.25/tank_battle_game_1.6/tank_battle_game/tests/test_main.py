"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import sys
import os

# Add the project root to the Python path to allow imports
sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)) + "/..")

from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Create an instance of the Game class
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run without throwing exceptions
    try:
        # We don't actually call run() here since it would enter an infinite loop
        # but we verify that the method exists and is callable
        assert callable(getattr(game, 'run'))
    except Exception as e:
        assert False, f"Game failed to initialize properly: {e}"


def test_collision_detection_rule():
    """Test the basic collision detection rule between tank and projectile."""
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at the same position
    projectile = Projectile(position=(0.0, 0.0))
    
    # Create a collision detector
    collision = Collision()
    
    # Verify that collision is detected when tank and projectile are at the same position
    result = collision.detect(tank, projectile)
    assert result is True, "Collision should be detected when tank and projectile are at the same position"
    
    # Create a projectile at a different position (far away)
    projectile_far = Projectile(position=(20.0, 20.0))
    
    # Verify that no collision is detected when tank and projectile are far apart
    result = collision.detect(tank, projectile_far)
    assert result is False, "No collision should be detected when tank and projectile are far apart"
    
    # Create a projectile at a position within collision radius (10 units)
    projectile_near = Projectile(position=(5.0, 5.0))
    
    # Verify that collision is detected when tank and projectile are within collision radius
    result = collision.detect(tank, projectile_near)
    assert result is True, "Collision should be detected when tank and projectile are within collision radius"


def test_game_state_update():
    """Test that the game state can be updated correctly."""
    # Create a state object
    state = State()
    
    # Verify initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update the state
    state.update()
    
    # Verify updated state
    updated_state = state.get_state()
    assert updated_state["score"] == 10
    assert updated_state["round"] == 2
    assert updated_state["game_over"] is False
    assert updated_state["winner"] is None
    
    # Update state multiple times to trigger game over condition
    for _ in range(9):  # 9 more updates to reach round 10
        state.update()
    
    final_state = state.get_state()
    assert final_state["round"] == 10
    assert final_state["game_over"] is True
    assert final_state["winner"] == "Player" or final_state["winner"] == "Enemy"


def test_tank_movement_and_firing():
    """Test that tank can move and fire projectiles."""
    # Create a tank
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Verify initial position and direction
    assert tank._position == (10.0, 10.0)
    assert tank._direction == 45.0
    
    # Test move method (should not raise exception)
    try:
        tank.move()
    except Exception as e:
        assert False, f"Tank move method failed: {e}"
    
    # Test fire method
    try:
        projectile_position = tank.fire()
        assert projectile_position == (10.0, 10.0)
    except Exception as e:
        assert False, f"Tank fire method failed: {e}"


def test_projectile_movement():
    """Test that projectile can move correctly."""
    # Create a projectile with initial position and velocity
    projectile = Projectile(position=(0.0, 0.0), velocity=(1.0, 1.0))
    
    # Verify initial state
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Move the projectile
    projectile.move()
    
    # Verify new position
    assert projectile._position == (1.0, 1.0)
    
    # Move again
    projectile.move()
    
    # Verify new position
    assert projectile._position == (2.0, 2.0)
    
    # Test interaction method (should not raise exception)
    try:
        projectile.interact()
    except Exception as e:
        assert False, f"Projectile interact method failed: {e}"
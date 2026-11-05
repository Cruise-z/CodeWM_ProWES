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
    """Test that the game can be initialized and run without errors."""
    # Create a game instance
    game = Game()
    
    # Verify that all expected components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify that the game can be run (no exceptions)
    try:
        # We don't actually run the game loop here since it would be infinite
        # But we verify that the method exists and doesn't raise an exception
        game.run()
    except Exception as e:
        assert False, f"Game.run() raised an exception: {e}"


def test_collision_detection():
    """Test the collision detection logic with a simple case."""
    # Create instances of the components
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(5.0, 0.0))
    collision = Collision()
    
    # Test collision when tank and projectile are close
    result = collision.detect(tank, projectile)
    assert result is True, "Expected collision when tank and projectile are close"
    
    # Test no collision when tank and projectile are far apart
    projectile_far = Projectile(position=(15.0, 0.0))
    result = collision.detect(tank, projectile_far)
    assert result is False, "Expected no collision when tank and projectile are far apart"
    
    # Test collision when tank and projectile are exactly at the same position
    projectile_same = Projectile(position=(0.0, 0.0))
    result = collision.detect(tank, projectile_same)
    assert result is True, "Expected collision when tank and projectile are at the same position"


def test_game_state_update():
    """Test that the game state updates correctly."""
    state = State()
    
    # Check initial state
    initial_state = state.get_state()
    assert initial_state['score'] == 0
    assert initial_state['round'] == 1
    assert initial_state['game_over'] is False
    assert initial_state['winner'] is None
    
    # Update state
    state.update()
    
    # Check updated state
    updated_state = state.get_state()
    assert updated_state['score'] == 1
    assert updated_state['round'] == 1
    assert updated_state['game_over'] is False
    assert updated_state['winner'] is None
    
    # Update state multiple times to trigger game over
    for _ in range(9):
        state.update()
    
    final_state = state.get_state()
    assert final_state['score'] == 10
    assert final_state['game_over'] is True
    assert final_state['winner'] == 'Player'


def test_tank_movement():
    """Test tank movement functionality."""
    tank = Tank(position=(10.0, 10.0), direction=45.0)
    
    # Verify initial state
    assert tank._position == (10.0, 10.0)
    assert tank._direction == 45.0
    
    # Call move method (should not raise an exception)
    try:
        tank.move()
    except Exception as e:
        assert False, f"Tank.move() raised an exception: {e}"


def test_projectile_movement():
    """Test projectile movement functionality."""
    projectile = Projectile(position=(5.0, 5.0), velocity=(1.0, 1.0))
    
    # Verify initial state
    assert projectile._position == (5.0, 5.0)
    assert projectile._velocity == (1.0, 1.0)
    
    # Call move method (should not raise an exception)
    try:
        projectile.move()
    except Exception as e:
        assert False, f"Projectile.move() raised an exception: {e}"
    
    # Call interact method (should not raise an exception)
    try:
        projectile.interact()
    except Exception as e:
        assert False, f"Projectile.interact() raised an exception: {e}"
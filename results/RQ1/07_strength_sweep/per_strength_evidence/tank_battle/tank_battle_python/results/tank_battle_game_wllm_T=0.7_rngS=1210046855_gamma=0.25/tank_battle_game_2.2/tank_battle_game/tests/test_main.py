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
    """Test that the game components can be imported and instantiated."""
    # Test that all modules can be imported
    assert Game is not None
    assert Tank is not None
    assert Projectile is not None
    assert Collision is not None
    assert State is not None
    
    # Test that the game can be instantiated
    game = Game()
    assert game is not None
    assert isinstance(game.tank, Tank)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    assert game.projectile is None


def test_core_rule_tank_movement():
    """Test the basic tank movement functionality."""
    tank = Tank(x=10.0, y=20.0)
    
    # Verify initial position
    assert tank.x == 10.0
    assert tank.y == 20.0
    
    # Move the tank
    tank.move()
    
    # Verify position after movement
    assert tank.x == 11.0  # 10.0 + 1.0
    assert tank.y == 21.0  # 20.0 + 1.0


def test_core_rule_projectile_movement():
    """Test the basic projectile movement functionality."""
    projectile = Projectile(x=5.0, y=15.0)
    
    # Verify initial position
    assert projectile.x == 5.0
    assert projectile.y == 15.0
    
    # Move the projectile
    projectile.move()
    
    # Verify position after movement
    assert projectile.x == 10.0  # 5.0 + 5.0 (speed)
    assert projectile.y == 15.0  # No change in y


def test_core_rule_collision_detection():
    """Test the basic collision detection functionality."""
    collision = Collision()
    projectile = Projectile(x=101.0, y=50.0)  # Beyond right boundary
    
    # Verify collision is detected
    assert collision.detect(projectile) is True
    
    # Test with projectile inside boundaries
    projectile2 = Projectile(x=50.0, y=50.0)
    assert collision.detect(projectile2) is False


def test_core_rule_state_update():
    """Test the basic game state update functionality."""
    state = State()
    
    # Verify initial state
    assert state.score == 0
    assert state.lives == 3
    assert state.game_over is False
    
    # Update the state
    state.update()
    
    # Verify state after update
    assert state.score == 10  # Increased by 10
    assert state.lives == 2   # Decreased by 1
    assert state.game_over is False  # Not game over yet


def test_game_run_integration():
    """Test that the game can run through one iteration without errors."""
    game = Game()
    
    # This should not raise any exceptions
    try:
        # Call run once to exercise the game flow
        # Note: This test doesn't actually verify behavior since
        # the current implementation has limited logic
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        assert False, f"Game run failed with exception: {e}"
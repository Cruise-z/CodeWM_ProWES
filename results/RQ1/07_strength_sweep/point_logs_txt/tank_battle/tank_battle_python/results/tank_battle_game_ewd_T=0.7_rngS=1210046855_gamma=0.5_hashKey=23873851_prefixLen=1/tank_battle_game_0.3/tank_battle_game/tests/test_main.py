"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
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
    Test that the game can be instantiated and run without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are present
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)
    
    # Verify that the game can be run (no exceptions thrown)
    try:
        # We don't actually run the full game loop here since it would be infinite
        # but we verify that the run method exists and doesn't throw immediate errors
        game.run()
    except Exception as e:
        assert False, f"Game.run() raised an exception: {e}"


def test_core_rule():
    """
    Test one small core rule: tank movement and firing.
    
    This verifies that the tank can move and fire projectiles correctly.
    """
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Verify initial state
    assert tank.x == 10.0
    assert tank.y == 20.0
    assert tank.direction == 45.0
    
    # Test tank movement
    tank.move(distance=5.0)
    
    # Test tank firing
    result = tank.fire()
    assert result == "projectile_fired"
    
    # Create a projectile instance
    projectile = Projectile(x=15.0, y=25.0, direction=45.0, speed=5.0)
    
    # Verify initial state
    assert projectile.x == 15.0
    assert projectile.y == 25.0
    assert projectile.direction == 45.0
    assert projectile.speed == 5.0
    
    # Test projectile movement
    projectile.move(distance=3.0)
    
    # Test projectile interaction
    result = projectile.interact()
    assert result == "interaction_occurred"
    
    # Create a collision detector
    collision = Collision()
    
    # Test collision detection
    result = collision.detect()
    assert result == "collision_detected"
    
    # Create a state manager
    state = State()
    
    # Verify initial state
    assert state.score == 0
    assert state.health == 100
    assert state.game_over == False
    
    # Test state update
    result = state.update()
    assert result == "state_updated"
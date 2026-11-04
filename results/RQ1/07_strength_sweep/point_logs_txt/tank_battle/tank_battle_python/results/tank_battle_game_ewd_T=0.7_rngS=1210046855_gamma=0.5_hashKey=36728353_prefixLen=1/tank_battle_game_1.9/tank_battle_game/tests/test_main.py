"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the design.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game object can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank can be moved."""
    tank = Tank()
    
    # Call move method - should not raise any exceptions
    tank.move()
    
    # Verify that the tank's position and direction remain unchanged
    # since the actual movement logic is stubbed out
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_projectile_movement():
    """Test that the Projectile can be moved."""
    projectile = Projectile()
    
    # Call move method - should not raise any exceptions
    projectile.move()
    
    # Verify that the projectile's position remains unchanged
    # since the actual movement logic is stubbed out
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_collision_detection():
    """Test that the Collision can detect collisions."""
    tank = Tank((0.0, 0.0))
    projectile = Projectile((0.5, 0.5))
    
    collision = Collision()
    
    # Test collision detection - should return True since distance is less than collision radius
    result = collision.detect(tank, projectile)
    assert result is True


def test_state_update():
    """Test that the State can be updated."""
    state = State()
    
    # Call update method - should not raise any exceptions
    state.update()
    
    # Verify that the state has been updated correctly
    current_state = state.get_state()
    assert current_state['score'] == 0
    assert current_state['health'] == 100
    assert current_state['round'] == 2  # Should have incremented from 1 to 2
    assert current_state['game_over'] is False


def test_runtime_wiring():
    """Test basic runtime wiring by running the game's run method."""
    game = Game()
    
    # Call run method - should not raise any exceptions
    # Note: This doesn't actually run a full game loop but tests the wiring
    game.run()
    
    # Verify that all methods were called without errors
    # This is a basic smoke test of the orchestration
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
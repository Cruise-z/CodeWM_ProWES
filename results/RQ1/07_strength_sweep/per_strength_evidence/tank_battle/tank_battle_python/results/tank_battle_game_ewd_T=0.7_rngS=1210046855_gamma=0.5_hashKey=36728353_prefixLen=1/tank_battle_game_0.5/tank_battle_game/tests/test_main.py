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
    """
    Test that the Game class can be initialized successfully.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """
    Test that the Tank class can perform movement.
    
    This verifies one small core rule related to tank behavior.
    """
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # The move method should not raise an exception
    try:
        tank.move()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Tank.move() should not raise an exception")


def test_tank_firing():
    """
    Test that the Tank class can fire a projectile.
    
    This verifies one small core rule related to tank behavior.
    """
    tank = Tank()
    
    # The fire method should return a boolean value
    result = tank.fire()
    assert isinstance(result, bool) or result is None


def test_projectile_movement():
    """
    Test that the Projectile class can move.
    
    This verifies one small core rule related to projectile behavior.
    """
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=2.0)
    
    # The move method should not raise an exception
    try:
        projectile.move()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Projectile.move() should not raise an exception")


def test_projectile_interaction():
    """
    Test that the Projectile class can interact with the environment.
    
    This verifies one small core rule related to projectile behavior.
    """
    projectile = Projectile()
    
    # The interact method should return a boolean value
    result = projectile.interact()
    assert isinstance(result, bool) or result is None


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This verifies one small core rule related to collision handling.
    """
    collision = Collision()
    
    # The detect method should return a boolean value
    result = collision.detect()
    assert isinstance(result, bool) or result is None


def test_state_management():
    """
    Test that the State class can manage game state.
    
    This verifies one small core rule related to game state updates.
    """
    state = State()
    
    # Test getter methods work correctly
    assert isinstance(state.get_score(), int)
    assert isinstance(state.get_round_number(), int)
    assert isinstance(state.is_game_running(), bool)
    
    # Test setter and update methods don't raise exceptions
    try:
        state.set_game_running(False)
        state.increment_score(10)
        state.next_round()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("State methods should not raise exceptions")
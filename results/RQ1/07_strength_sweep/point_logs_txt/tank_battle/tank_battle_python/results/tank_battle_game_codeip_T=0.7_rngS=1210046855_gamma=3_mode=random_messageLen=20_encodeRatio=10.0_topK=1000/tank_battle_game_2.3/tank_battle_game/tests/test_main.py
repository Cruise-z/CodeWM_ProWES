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
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection returns boolean.
    
    This verifies that the collision detection logic returns the expected type.
    """
    # Create a collision detector
    collision = Collision()
    
    # Verify that detect() returns a boolean value
    result = collision.detect()
    assert isinstance(result, bool)


def test_game_run_method_exists():
    """
    Test that the Game.run() method exists and can be called.
    
    This ensures the main game orchestration method is accessible.
    """
    # Create a game instance
    game = Game()
    
    # Verify that the run method exists and doesn't raise an exception
    try:
        game.run()
        assert True  # If we reach here, the method executed without error
    except Exception:
        pytest.fail("Game.run() method raised an exception")


def test_tank_movement_and_firing():
    """
    Test that Tank class can be instantiated and has required methods.
    
    This verifies the tank entity functionality.
    """
    # Create a tank instance
    tank = Tank()
    
    # Verify that the tank has the required methods
    assert hasattr(tank, 'move')
    assert hasattr(tank, 'fire')
    
    # Verify that methods can be called without errors
    try:
        tank.move()
        tank.fire()
        assert True  # If we reach here, methods executed without error
    except Exception:
        pytest.fail("Tank methods raised exceptions")


def test_projectile_movement_and_interaction():
    """
    Test that Projectile class can be instantiated and has required methods.
    
    This verifies the projectile entity functionality.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # Verify that the projectile has the required methods
    assert hasattr(projectile, 'move')
    assert hasattr(projectile, 'interact')
    
    # Verify that methods can be called without errors
    try:
        projectile.move()
        projectile.interact()
        assert True  # If we reach here, methods executed without error
    except Exception:
        pytest.fail("Projectile methods raised exceptions")


def test_state_management():
    """
    Test that State class can be instantiated and has required methods.
    
    This verifies the game state management functionality.
    """
    # Create a state instance
    state = State()
    
    # Verify that the state has the required methods
    assert hasattr(state, 'update')
    
    # Verify that methods can be called without errors
    try:
        state.update()
        assert True  # If we reach here, method executed without error
    except Exception:
        pytest.fail("State.update() method raised an exception")
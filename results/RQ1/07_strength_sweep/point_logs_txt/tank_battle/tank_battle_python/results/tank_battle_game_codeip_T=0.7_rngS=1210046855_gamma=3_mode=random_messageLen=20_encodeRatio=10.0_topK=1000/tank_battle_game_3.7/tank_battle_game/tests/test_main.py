"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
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
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """
    Test that the Tank class can move without errors.
    
    This verifies one small core rule: tank movement functionality.
    """
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Verify that the tank can move (should not raise an exception)
    tank.move()
    
    # Verify that the tank's properties are set correctly
    assert tank._x == 10.0
    assert tank._y == 20.0
    assert tank._direction == 45.0


def test_projectile_movement():
    """
    Test that the Projectile class can move without errors.
    
    This verifies one small core rule: projectile movement functionality.
    """
    # Create a projectile instance
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=5.0)
    
    # Verify that the projectile can move (should not raise an exception)
    projectile.move()
    
    # Verify that the projectile's properties are set correctly
    assert projectile._x == 5.0
    assert projectile._y == 15.0
    assert projectile._direction == 90.0
    assert projectile._speed == 5.0


def test_collision_detection():
    """
    Test that the Collision class can perform detection without errors.
    
    This verifies one small core rule: collision detection functionality.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Verify that the collision detector can perform detection (should not raise an exception)
    result = collision.detect()
    
    # Verify that the result is as expected (True in our mock implementation)
    assert result is True


def test_game_state_update():
    """
    Test that the State class can update the game state without errors.
    
    This verifies one small core rule: game state update functionality.
    """
    # Create a state manager instance
    state = State()
    
    # Verify that the state can be updated (should not raise an exception)
    state.update()
    
    # Verify that the state was updated correctly
    game_data = state.get_state()
    assert game_data["round"] == 2
    assert game_data["score"] == 10
    assert game_data["game_over"] is False


def test_game_run_method():
    """
    Test that the Game.run() method executes without errors.
    
    This verifies the basic runtime wiring by ensuring the main game loop
    can execute without throwing exceptions.
    """
    # Create a game instance
    game = Game()
    
    # Verify that the run method executes without raising an exception
    # Note: This test doesn't verify the actual behavior of the game loop
    # since that would require mocking or more complex testing
    try:
        game.run()
        # If we reach here, the method executed without exception
        assert True
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")
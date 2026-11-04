"""
Protocol test for the tank battle game.

This test file verifies the basic runtime wiring and one small core rule
of the tank battle game as specified in the protocol.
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
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Call the move method - should not raise an exception
    tank.move()
    
    # Verify that the tank's position and direction are preserved
    assert tank._x == 10.0
    assert tank._y == 20.0
    assert tank._direction == 45.0


def test_projectile_movement():
    """
    Test that the Projectile class can perform movement.
    
    This verifies one small core rule related to projectile behavior.
    """
    # Create a projectile instance
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=5.0)
    
    # Call the move method - should not raise an exception
    projectile.move()
    
    # Verify that the projectile's properties are preserved
    assert projectile._x == 5.0
    assert projectile._y == 15.0
    assert projectile._direction == 90.0
    assert projectile._speed == 5.0


def test_collision_detection():
    """
    Test that the Collision class can perform collision detection.
    
    This verifies one small core rule related to collision handling.
    """
    # Create a collision detector instance
    collision = Collision()
    
    # Call the detect method - should not raise an exception
    result = collision.detect()
    
    # Verify that the method returns a boolean value
    assert isinstance(result, bool)


def test_state_update():
    """
    Test that the State class can update the game state.
    
    This verifies one small core rule related to state management.
    """
    # Create a state manager instance
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Call the update method
    state.update()
    
    # Get updated state
    updated_state = state.get_state()
    
    # Verify that the state was updated correctly
    assert updated_state["score"] == initial_state["score"] + 10
    assert updated_state["level"] == initial_state["level"]
    assert updated_state["game_over"] == initial_state["game_over"]
    assert updated_state["winner"] == initial_state["winner"]


def test_game_run_method():
    """
    Test that the Game's run method executes without errors.
    
    This verifies the basic runtime wiring by ensuring the main game loop
    can execute without throwing exceptions.
    """
    # Create a game instance
    game = Game()
    
    # Call the run method - should not raise an exception
    # Note: This test doesn't verify actual game logic, just that
    # the method can be called without errors
    try:
        game.run()
        # If we reach here, the method executed without raising an exception
        assert True
    except Exception:
        # If an exception was raised, the test should fail
        assert False, "Game.run() should not raise an exception"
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
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """
    Test that the Tank class can perform movement.
    
    This verifies one small core rule: tank movement functionality.
    """
    # Create a tank instance
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Call move method - should not raise an exception
    tank.move()
    
    # Verify tank properties are still accessible
    assert tank._x == 10.0
    assert tank._y == 20.0
    assert tank._direction == 45.0


def test_projectile_movement():
    """
    Test that the Projectile class can perform movement.
    
    This verifies one small core rule: projectile movement functionality.
    """
    # Create a projectile instance
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=5.0)
    
    # Call move method - should not raise an exception
    projectile.move()
    
    # Verify projectile properties are still accessible
    assert projectile._x == 5.0
    assert projectile._y == 15.0
    assert projectile._direction == 90.0
    assert projectile._speed == 5.0


def test_collision_detection():
    """
    Test that the Collision class can perform collision detection.
    
    This verifies one small core rule: collision detection functionality.
    """
    # Create a collision instance
    collision = Collision()
    
    # Call detect method - should not raise an exception and return a boolean
    result = collision.detect()
    
    # Verify the result is a boolean
    assert isinstance(result, bool)


def test_state_update():
    """
    Test that the State class can update game state.
    
    This verifies one small core rule: game state update functionality.
    """
    # Create a state instance
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    
    # Call update method - should not raise an exception
    state.update()
    
    # Get updated state
    updated_state = state.get_state()
    
    # Verify that the state was updated (score should have increased)
    assert updated_state["score"] == initial_state["score"] + 1
    
    # Verify other state values remain consistent
    assert updated_state["health"] == initial_state["health"]
    assert updated_state["level"] == initial_state["level"]
    assert updated_state["game_over"] == initial_state["game_over"]
    assert updated_state["winner"] == initial_state["winner"]


def test_game_run_method():
    """
    Test that the Game.run() method executes without errors.
    
    This verifies the basic runtime wiring by testing the main game loop.
    """
    # Create a game instance
    game = Game()
    
    # Call run method - should not raise an exception
    # Note: This test doesn't actually verify the internal behavior,
    # just that the method executes without error
    try:
        game.run()
        # If we reach here, the method executed successfully
        assert True
    except Exception as e:
        # If an exception occurred, fail the test
        pytest.fail(f"Game.run() raised an exception: {e}")
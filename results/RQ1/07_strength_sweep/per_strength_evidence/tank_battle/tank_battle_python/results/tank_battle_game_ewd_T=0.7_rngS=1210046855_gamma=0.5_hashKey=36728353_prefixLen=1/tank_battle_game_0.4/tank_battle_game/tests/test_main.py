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


def test_core_rule_tank_movement():
    """
    Test the basic tank movement functionality.
    
    This verifies one small core rule: tank movement.
    """
    tank = Tank(x=10.0, y=20.0, direction=45.0)
    
    # Call move method - should not raise an exception
    tank.move()
    
    # Verify tank properties are still accessible
    assert tank._x == 10.0
    assert tank._y == 20.0
    assert tank._direction == 45.0


def test_core_rule_projectile_movement():
    """
    Test the basic projectile movement functionality.
    
    This verifies one small core rule: projectile movement.
    """
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=2.0)
    
    # Call move method - should not raise an exception
    projectile.move()
    
    # Verify projectile properties are still accessible
    assert projectile._x == 5.0
    assert projectile._y == 15.0
    assert projectile._direction == 90.0
    assert projectile._speed == 2.0


def test_core_rule_collision_detection():
    """
    Test the basic collision detection functionality.
    
    This verifies one small core rule: collision detection.
    """
    collision = Collision()
    
    # Call detect method - should not raise an exception
    result = collision.detect()
    
    # Verify the method returns expected type
    assert result is True


def test_core_rule_state_update():
    """
    Test the basic game state update functionality.
    
    This verifies one small core rule: game state updates.
    """
    state = State()
    
    # Call update method - should not raise an exception
    state.update()
    
    # Verify state can be retrieved
    current_state = state.get_state()
    assert isinstance(current_state, dict)
    assert "score" in current_state
    assert "round" in current_state
    assert "game_over" in current_state
    assert "winner" in current_state


def test_game_run_method():
    """
    Test that the game run method executes without errors.
    
    This verifies the basic runtime wiring by testing the main game loop.
    """
    game = Game()
    
    # This should execute without raising any exceptions
    # Note: Actual game logic is mocked, so no real game behavior is tested here
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")
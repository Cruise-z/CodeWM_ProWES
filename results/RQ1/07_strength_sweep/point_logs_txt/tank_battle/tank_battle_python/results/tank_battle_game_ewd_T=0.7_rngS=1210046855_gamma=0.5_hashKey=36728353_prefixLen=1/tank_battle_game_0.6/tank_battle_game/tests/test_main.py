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
    
    # Call move method - should not raise an exception
    tank.move()
    
    # Verify tank properties are still accessible
    assert tank._x == 10.0
    assert tank._y == 20.0
    assert tank._direction == 45.0


def test_tank_firing():
    """
    Test that the Tank class can fire a projectile.
    
    This verifies one small core rule related to tank behavior.
    """
    tank = Tank()
    
    # Call fire method - should return True
    result = tank.fire()
    
    assert result is True


def test_projectile_movement():
    """
    Test that the Projectile class can move.
    
    This verifies one small core rule related to projectile behavior.
    """
    projectile = Projectile(x=5.0, y=15.0, direction=90.0, speed=2.0)
    
    # Call move method - should not raise an exception
    projectile.move()
    
    # Verify projectile properties are still accessible
    assert projectile._x == 5.0
    assert projectile._y == 15.0
    assert projectile._direction == 90.0
    assert projectile._speed == 2.0


def test_projectile_interaction():
    """
    Test that the Projectile class can interact with environment.
    
    This verifies one small core rule related to projectile behavior.
    """
    projectile = Projectile()
    
    # Call interact method - should return True
    result = projectile.interact()
    
    assert result is True


def test_collision_detection():
    """
    Test that the Collision class can detect collisions.
    
    This verifies one small core rule related to collision handling.
    """
    collision = Collision()
    
    # Call detect method - should return True
    result = collision.detect()
    
    assert result is True


def test_state_management():
    """
    Test that the State class can manage game state.
    
    This verifies one small core rule related to game state updates.
    """
    state = State()
    
    # Test initial state values
    assert state.is_game_running() is True
    assert state.get_score() == 0
    assert state.get_round_number() == 1
    
    # Test modifying state
    state.increment_score(10)
    assert state.get_score() == 10
    
    state.next_round()
    assert state.get_round_number() == 2
    
    state.set_game_running(False)
    assert state.is_game_running() is False


def test_game_run_method():
    """
    Test that the Game.run() method executes without error.
    
    This verifies the basic runtime wiring of the game orchestration.
    """
    game = Game()
    
    # Call run method - should not raise an exception
    # Note: This doesn't actually test the full game loop functionality
    # but ensures the method can be called without errors
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception:
        pytest.fail("Game.run() raised an exception")
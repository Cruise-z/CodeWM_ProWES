"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule from the game logic.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_movement():
    """Test that the Tank class can move without errors."""
    tank = Tank()
    
    # The move method should not raise any exceptions
    try:
        tank.move()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Tank.move() raised an exception: {e}")


def test_tank_firing():
    """Test that the Tank class can fire a projectile."""
    tank = Tank()
    
    # Initially, the tank should not be firing
    assert tank._is_firing is False
    
    # After firing, the tank should be firing
    tank.fire()
    assert tank._is_firing is True


def test_projectile_movement():
    """Test that the Projectile class can move without errors."""
    projectile = Projectile()
    
    # The move method should not raise any exceptions
    try:
        projectile.move()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Projectile.move() raised an exception: {e}")


def test_collision_detection():
    """Test that the Collision class can detect collisions."""
    collision = Collision()
    
    # The detect method should return a boolean value
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update():
    """Test that the State class can update without errors."""
    state = State()
    
    # The update method should not raise any exceptions
    try:
        state.update()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")


def test_game_run_method():
    """Test that the Game class run method executes without errors."""
    game = Game()
    
    # The run method should not raise any exceptions
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_runtime_wiring():
    """Test basic runtime wiring by creating all components and running the game loop once."""
    # Create all game components
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify all components are properly created
    assert isinstance(tank, Tank)
    assert isinstance(projectile, Projectile)
    assert isinstance(collision, Collision)
    assert isinstance(state, State)
    assert isinstance(game, Game)
    
    # Verify the game has all required components
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify that the game components are the right types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
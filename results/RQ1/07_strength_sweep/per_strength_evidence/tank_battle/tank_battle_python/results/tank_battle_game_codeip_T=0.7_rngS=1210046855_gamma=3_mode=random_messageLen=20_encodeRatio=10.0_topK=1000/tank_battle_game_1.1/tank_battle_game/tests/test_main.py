"""
Protocol-level test for the tank battle game.

This test verifies the basic runtime wiring and one small core rule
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
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    game = Game()
    assert game is not None
    assert isinstance(game, Game)


def test_game_components_exist():
    """
    Test that all required components are properly instantiated in the Game class.
    
    This ensures that the game orchestration layer correctly initializes
    all its dependencies.
    """
    game = Game()
    
    # Check that all components are properly instantiated
    assert hasattr(game, '_tank')
    assert isinstance(game._tank, Tank)
    
    assert hasattr(game, '_projectile')
    assert isinstance(game._projectile, Projectile)
    
    assert hasattr(game, '_collision')
    assert isinstance(game._collision, Collision)
    
    assert hasattr(game, '_state')
    assert isinstance(game._state, State)


def test_collision_detection_returns_boolean():
    """
    Test that the collision detection method returns a boolean value.
    
    This validates one small core rule: collision detection should return
    a boolean indicating whether a collision was detected.
    """
    collision = Collision()
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_does_not_raise_exception():
    """
    Test that the state update method does not raise an exception.
    
    This validates that the core rule for game state management works
    without throwing errors during execution.
    """
    state = State()
    try:
        state.update()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"State.update() raised an exception: {e}")


def test_tank_movement_and_firing():
    """
    Test that the tank can perform movement and firing actions.
    
    This validates that the tank domain entity works as expected
    with its core behaviors.
    """
    tank = Tank()
    
    # Test initial state
    assert tank._position == (0.0, 0.0)
    assert tank._is_firing is False
    
    # Test movement (should not raise exception)
    tank.move()
    
    # Test firing (should set firing state)
    tank.fire()
    assert tank._is_firing is True


def test_projectile_movement_and_interaction():
    """
    Test that the projectile can perform movement and interaction actions.
    
    This validates that the projectile domain entity works as expected
    with its core behaviors.
    """
    projectile = Projectile()
    
    # Test initial state
    assert projectile._position == (0.0, 0.0)
    assert projectile._is_active is False
    
    # Test movement (should not raise exception)
    projectile.move()
    
    # Test interaction (should not raise exception)
    projectile.interact()


def test_game_run_method_executes_without_error():
    """
    Test that the main game run method executes without raising exceptions.
    
    This verifies the basic runtime wiring by ensuring the game loop
    can execute its core operations without error.
    """
    game = Game()
    try:
        game.run()
        assert True  # If we reach here, no exception was raised
    except Exception as e:
        pytest.fail(f"Game.run() raised an exception: {e}")
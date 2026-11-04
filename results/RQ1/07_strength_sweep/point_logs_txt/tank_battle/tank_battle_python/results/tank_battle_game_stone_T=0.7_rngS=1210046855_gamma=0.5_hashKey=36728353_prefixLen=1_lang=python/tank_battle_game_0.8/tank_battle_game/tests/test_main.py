"""
Protocol-level test for the tank battle game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It verifies that the game components can be imported and instantiated properly,
and that the core game loop executes without errors.
"""

import pytest
from tank_battle_game.game import Game
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision
from tank_battle_game.state import State


def test_game_components_can_be_imported_and_instantiated():
    """
    Test that all game components can be imported and instantiated successfully.
    
    This test verifies the basic import and instantiation functionality
    required for the game to run.
    """
    # Test that each component can be imported and instantiated
    tank = Tank()
    projectile = Projectile()
    collision = Collision()
    state = State()
    game = Game()
    
    # Verify that instances were created
    assert tank is not None
    assert projectile is not None
    assert collision is not None
    assert state is not None
    assert game is not None


def test_game_run_method_executes_without_error():
    """
    Test that the game's run method executes without throwing an exception.
    
    This is a basic smoke test to ensure the core game loop can execute
    without crashing due to missing dependencies or incorrect wiring.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    try:
        game.run()
        # If we get here, the run method executed successfully
        assert True
    except Exception as e:
        # If an exception was raised, fail the test
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_collision_detection_returns_boolean():
    """
    Test that the collision detection returns a boolean value.
    
    This tests one small core rule: collision detection should return
    a boolean indicating whether a collision occurred.
    """
    collision = Collision()
    
    # The detect method should return a boolean
    result = collision.detect()
    assert isinstance(result, bool)


def test_state_update_method_executes_without_error():
    """
    Test that the state update method executes without throwing an exception.
    
    This ensures that the game state can be updated without issues.
    """
    state = State()
    
    # This should not raise any exceptions
    try:
        state.update()
        # If we get here, the update method executed successfully
        assert True
    except Exception as e:
        # If an exception was raised, fail the test
        pytest.fail(f"State.update() raised an exception: {e}")


def test_tank_movement_and_firing_methods_exist():
    """
    Test that tank movement and firing methods exist and are callable.
    
    This ensures that the tank entity has the expected interface.
    """
    tank = Tank()
    
    # These methods should exist and be callable
    assert callable(getattr(tank, 'move', None))
    assert callable(getattr(tank, 'fire', None))


def test_projectile_movement_and_interaction_methods_exist():
    """
    Test that projectile movement and interaction methods exist and are callable.
    
    This ensures that the projectile entity has the expected interface.
    """
    projectile = Projectile()
    
    # These methods should exist and be callable
    assert callable(getattr(projectile, 'move', None))
    assert callable(getattr(projectile, 'interact', None))
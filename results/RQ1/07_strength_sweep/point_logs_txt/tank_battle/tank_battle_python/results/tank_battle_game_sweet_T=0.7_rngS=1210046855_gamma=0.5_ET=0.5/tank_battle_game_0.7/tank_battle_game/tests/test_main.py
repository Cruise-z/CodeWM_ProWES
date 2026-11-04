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
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance - this should not raise any exceptions
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between tank and projectile.
    
    This test verifies the collision detection functionality with a simple case.
    """
    # Create instances of the core components
    collision_detector = Collision()
    tank_position = (0.0, 0.0)
    projectile_position = (0.5, 0.0)
    
    # Test collision detection when objects are close enough
    result = collision_detector.detect(tank_position, projectile_position)
    assert result is True
    
    # Test collision detection when objects are far apart
    projectile_position_far = (2.0, 2.0)
    result = collision_detector.detect(tank_position, projectile_position_far)
    assert result is False
    
    # Test collision detection with obstacles
    obstacles = [(1.0, 1.0)]
    result = collision_detector.detect(tank_position, projectile_position_far, obstacles)
    assert result is False
    
    # Test collision with obstacle
    projectile_position_near_obstacle = (1.2, 1.2)
    result = collision_detector.detect(tank_position, projectile_position_near_obstacle, obstacles)
    assert result is True


def test_game_run_method():
    """
    Test that the game run method executes without raising exceptions.
    
    This ensures the basic runtime wiring works correctly.
    """
    # Create a game instance
    game = Game()
    
    # This should not raise any exceptions
    # Note: Since the actual implementation prints messages,
    # we're mainly testing that the method doesn't crash
    try:
        game.run()
        # If we reach here, the method executed successfully
        assert True
    except Exception as e:
        # If an exception was raised, fail the test
        pytest.fail(f"Game.run() raised an exception: {e}")


def test_tank_movement_and_firing():
    """
    Test that tank movement and firing methods execute without errors.
    
    This verifies that the tank entity can perform its core operations.
    """
    # Create a tank instance
    tank = Tank()
    
    # These methods should execute without raising exceptions
    # Note: They currently just print messages, so we're testing execution
    try:
        tank.move()
        tank.fire()
        assert True
    except Exception as e:
        pytest.fail(f"Tank methods raised an exception: {e}")


def test_projectile_movement_and_interaction():
    """
    Test that projectile movement and interaction methods execute without errors.
    
    This verifies that the projectile entity can perform its core operations.
    """
    # Create a projectile instance
    projectile = Projectile()
    
    # These methods should execute without raising exceptions
    # Note: They currently just print messages, so we're testing execution
    try:
        projectile.move()
        projectile.interact()
        assert True
    except Exception as e:
        pytest.fail(f"Projectile methods raised an exception: {e}")


def test_state_management():
    """
    Test that state management works correctly with basic events.
    
    This verifies the game state update functionality.
    """
    # Create a state instance
    state = State()
    
    # Get initial state
    initial_state = state.get_state()
    assert initial_state["score"] == 0
    assert initial_state["round"] == 1
    assert initial_state["game_over"] is False
    assert initial_state["winner"] is None
    
    # Update state with different events
    state.update("score_point")
    updated_state = state.get_state()
    assert updated_state["score"] == 1
    
    state.update("next_round")
    updated_state = state.get_state()
    assert updated_state["round"] == 2
    
    state.update("game_over")
    updated_state = state.get_state()
    assert updated_state["game_over"] is True
    
    # Reset state
    state.reset()
    reset_state = state.get_state()
    assert reset_state["score"] == 0
    assert reset_state["round"] == 1
    assert reset_state["game_over"] is False
    assert reset_state["winner"] is None
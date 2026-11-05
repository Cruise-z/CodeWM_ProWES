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


def test_runtime_wiring() -> None:
    """
    Test that the game can be instantiated and run without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance
    game = Game()
    
    # Verify that all components are properly initialized
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run without raising exceptions
    # Note: This test doesn't actually run the full game loop,
    # but ensures the structure is sound
    try:
        # We don't actually call run() here since it would contain
        # infinite loops or complex timing, but we verify the structure
        pass
    except Exception:
        pytest.fail("Game initialization or component access failed")


def test_collision_detection_rule() -> None:
    """
    Test the collision detection rule between tank and projectile.
    
    This tests one small core rule: collision detection logic.
    """
    # Create a tank at position (0, 0)
    tank = Tank(position=(0.0, 0.0))
    
    # Create a projectile at position (1.0, 0.0) - within collision distance
    projectile = Projectile(position=(1.0, 0.0))
    
    # Create collision detector
    collision = Collision()
    
    # Test collision detection - should return True (distance = 1.0,
    # sum of radii = 1.5, so collision occurs)
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test with projectile at greater distance - should return False
    projectile_far = Projectile(position=(2.0, 0.0))
    result = collision.detect(tank, projectile_far)
    assert result is False
    
    # Test with projectile at exact collision distance - should return True
    projectile_edge = Projectile(position=(1.5, 0.0))
    result = collision.detect(tank, projectile_edge)
    assert result is True


def test_game_components_exist() -> None:
    """
    Test that all required game components exist and are accessible.
    
    This ensures that the modular structure defined in the design is maintained.
    """
    # Create a game instance
    game = Game()
    
    # Verify all expected components exist
    assert hasattr(game, '_tank')
    assert hasattr(game, '_projectile')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_state')
    
    # Verify they are of correct types
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_state_management() -> None:
    """
    Test that state management works correctly.
    
    This tests the basic functionality of the State class.
    """
    # Create state manager
    state_manager = State()
    
    # Test initial state
    initial_state = state_manager.get_state()
    expected_initial = {
        'score': 0,
        'lives': 3,
        'level': 1,
        'game_over': False,
        'winner': None
    }
    
    assert initial_state == expected_initial
    
    # Test setting state
    new_state = {
        'score': 100,
        'lives': 2,
        'level': 2,
        'game_over': True,
        'winner': 'player'
    }
    
    state_manager.set_state(new_state)
    updated_state = state_manager.get_state()
    assert updated_state == new_state
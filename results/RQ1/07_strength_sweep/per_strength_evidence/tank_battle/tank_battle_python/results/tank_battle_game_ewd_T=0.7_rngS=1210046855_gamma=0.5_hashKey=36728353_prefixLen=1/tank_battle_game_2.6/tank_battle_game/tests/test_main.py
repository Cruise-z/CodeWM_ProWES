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
    """Test that the Game class can be initialized without errors."""
    game = Game()
    assert game is not None
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)


def test_tank_initialization():
    """Test that the Tank class can be initialized with default values."""
    tank = Tank()
    assert tank is not None
    assert tank._position == (0.0, 0.0)
    assert tank._direction == 0.0


def test_tank_initialization_with_parameters():
    """Test that the Tank class can be initialized with custom values."""
    tank = Tank(position=(10.0, 20.0), direction=45.0)
    assert tank._position == (10.0, 20.0)
    assert tank._direction == 45.0


def test_projectile_initialization():
    """Test that the Projectile class can be initialized with default values."""
    projectile = Projectile()
    assert projectile is not None
    assert projectile._position == (0.0, 0.0)
    assert projectile._velocity == (0.0, 0.0)


def test_projectile_initialization_with_parameters():
    """Test that the Projectile class can be initialized with custom values."""
    projectile = Projectile(position=(15.0, 25.0), velocity=(5.0, 10.0))
    assert projectile._position == (15.0, 25.0)
    assert projectile._velocity == (5.0, 10.0)


def test_collision_detection():
    """Test the collision detection logic with simple cases."""
    collision = Collision()
    
    # Create tanks and projectiles at known positions
    tank1 = Tank(position=(0.0, 0.0))
    projectile1 = Projectile(position=(1.0, 0.0))
    
    # These should collide (distance = 1.0, threshold = sqrt(2) ≈ 1.41)
    result = collision.detect(tank1, projectile1)
    assert result is True
    
    # Create non-colliding case
    tank2 = Tank(position=(0.0, 0.0))
    projectile2 = Projectile(position=(2.0, 0.0))
    
    # These should not collide (distance = 2.0, threshold = sqrt(2) ≈ 1.41)
    result = collision.detect(tank2, projectile2)
    assert result is False


def test_state_initialization():
    """Test that the State class can be initialized with default values."""
    state = State()
    assert state is not None
    expected_data = {
        'score': 0,
        'health': 100,
        'level': 1,
        'game_over': False,
        'winner': None
    }
    assert state._game_data == expected_data


def test_state_update_game_over():
    """Test that the state updates correctly when health reaches zero."""
    state = State()
    # Manually set health to zero to trigger game over condition
    state._game_data['health'] = 0
    state.update()
    assert state._game_data['game_over'] is True
    assert state._game_data['winner'] == 'Enemy'


def test_runtime_wiring():
    """Test that all components can be imported and instantiated together."""
    # Import and instantiate all components
    game = Game()
    
    # Verify all components are properly instantiated
    assert isinstance(game._tank, Tank)
    assert isinstance(game._projectile, Projectile)
    assert isinstance(game._collision, Collision)
    assert isinstance(game._state, State)
    
    # Verify that the game can be run without errors
    # Note: This doesn't actually run the full game loop,
    # just verifies the method exists and can be called
    try:
        # We're not actually calling run() here since it would enter an infinite loop
        # But we verify the method exists and is callable
        assert hasattr(game, 'run')
        assert callable(getattr(game, 'run'))
    except Exception:
        pytest.fail("Game.run() method should exist and be callable")


def test_core_rule_collision_detection():
    """Test one small core rule: collision detection between tank and projectile."""
    collision = Collision()
    
    # Test case 1: Collision should occur when objects are close enough
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(0.5, 0.5))
    result = collision.detect(tank, projectile)
    assert result is True
    
    # Test case 2: No collision when objects are far apart
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(2.0, 2.0))
    result = collision.detect(tank, projectile)
    assert result is False
    
    # Test case 3: Collision on boundary
    tank = Tank(position=(0.0, 0.0))
    projectile = Projectile(position=(1.0, 1.0))
    result = collision.detect(tank, projectile)
    assert result is True  # Distance = sqrt(2) ≈ 1.41, threshold = sqrt(2)
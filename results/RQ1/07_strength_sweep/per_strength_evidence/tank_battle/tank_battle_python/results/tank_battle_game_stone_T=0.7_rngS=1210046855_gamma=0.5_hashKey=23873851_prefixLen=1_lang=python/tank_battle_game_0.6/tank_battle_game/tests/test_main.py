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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Verify that all required components are properly instantiated
    assert isinstance(game.tank, Tank)
    assert isinstance(game.projectile, Projectile)
    assert isinstance(game.collision, Collision)
    assert isinstance(game.state, State)


def test_game_run_method_exists():
    """Test that the Game class has a run method."""
    game = Game()
    
    # Verify that the run method exists and is callable
    assert hasattr(game, 'run')
    assert callable(getattr(game, 'run'))


def test_tank_movement_and_firing():
    """Test basic tank movement and firing functionality."""
    tank = Tank(position=(10.0, 20.0))
    
    # Verify initial state
    assert tank.position == (10.0, 20.0)
    assert tank.health == 100
    
    # Test movement (should not raise exceptions)
    tank.move()
    
    # Test firing (should not raise exceptions)
    tank.fire()


def test_projectile_movement():
    """Test basic projectile movement functionality."""
    projectile = Projectile(
        position=(5.0, 15.0),
        velocity=(2.0, 3.0)
    )
    
    # Verify initial state
    assert projectile.position == (5.0, 15.0)
    assert projectile.velocity == (2.0, 3.0)
    assert projectile.active is True
    
    # Test movement
    projectile.move()
    
    # Verify position updated
    expected_x = 5.0 + 2.0
    expected_y = 15.0 + 3.0
    assert projectile.position == (expected_x, expected_y)


def test_collision_detection_basic():
    """Test basic collision detection functionality."""
    collision = Collision()
    
    # Create two tanks and projectiles that are far apart
    tank1 = Tank(position=(0.0, 0.0))
    tank2 = Tank(position=(100.0, 100.0))
    projectile1 = Projectile(position=(50.0, 50.0))
    projectile2 = Projectile(position=(150.0, 150.0))
    
    # Test collision detection with no actual collisions
    tanks = [tank1, tank2]
    projectiles = [projectile1, projectile2]
    result = collision.detect(tanks, projectiles)
    
    # Should find no collisions
    assert result == []


def test_state_management():
    """Test basic game state management functionality."""
    state = State()
    
    # Verify initial state
    assert state.game_over is False
    assert state.score == 0
    assert state.round_number == 1
    
    # Create some test data
    tank1 = Tank(position=(0.0, 0.0))
    tank2 = Tank(position=(100.0, 100.0))
    projectile1 = Projectile(position=(50.0, 50.0))
    projectile2 = Projectile(position=(150.0, 150.0))
    
    # Test updating state with empty collisions
    tanks = [tank1, tank2]
    projectiles = [projectile1, projectile2]
    collisions = []
    
    state.update(tanks, projectiles, collisions)
    
    # Score should remain unchanged
    assert state.score == 0
    
    # Round should increment when all projectiles are inactive
    projectile1.active = False
    projectile2.active = False
    state.update(tanks, projectiles, collisions)
    assert state.round_number == 2


def test_runtime_wiring():
    """Test that the runtime wiring works correctly."""
    # This test ensures that all modules can be imported and used together
    # as specified in the protocol
    
    # Import and instantiate all components
    game = Game()
    
    # Verify we can call the run method without errors
    # Note: This doesn't actually execute the full game loop,
    # just verifies the method exists and can be called
    try:
        game.run()
        assert True  # If we get here without exception, it's successful
    except Exception:
        pytest.fail("Game.run() raised an exception")